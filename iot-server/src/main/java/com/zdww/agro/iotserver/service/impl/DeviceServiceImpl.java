package com.zdww.agro.iotserver.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gsww.iot.model.DataItem;
import com.zdww.agro.iotserver.common.CataKeysConstant;
import com.zdww.agro.iotserver.common.DataKeyEnum;
import com.zdww.agro.iotserver.dto.DeviceCityDTO;
import com.zdww.agro.iotserver.dto.DeviceExportDTO;
import com.zdww.agro.iotserver.entity.Catalog;
import com.zdww.agro.iotserver.entity.Department;
import com.zdww.agro.iotserver.entity.Device;
import com.zdww.agro.iotserver.entity.MongoDeviceData;
import com.zdww.agro.iotserver.mapper.DeviceMapper;
import com.zdww.agro.iotserver.service.CatalogService;
import com.zdww.agro.iotserver.service.DepartmentService;
import com.zdww.agro.iotserver.service.DeviceService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.iotserver.vo.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 设备信息 服务实现类
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@Service
public class DeviceServiceImpl extends ServiceImpl<DeviceMapper, Device> implements DeviceService {

    @Autowired
    private DeviceMapper deviceMapper;
    @Autowired
    private MongoTemplate mongoTemplate;
    @Autowired
    private CatalogService catalogService;
    @Autowired
    private DepartmentService departmentService;


    @Override
    public Page<Device> pageList(Long pageNo, Long pageSize, String deviceName, String deviceCode, String deviceState, String unitUuid, String deviceType) {
        Page<Device> page = this.lambdaQuery()
                .eq(ObjectUtil.isNotEmpty(unitUuid), Device::getUnitUuid, unitUuid)
                .eq(ObjectUtil.isNotEmpty(deviceState), Device::getOnlinestate, deviceState)
                .eq(ObjectUtil.isNotEmpty(deviceType), Device::getCatalogChild, deviceType)
                .like(ObjectUtil.isNotEmpty(deviceName), Device::getSbmc, deviceName)
                .like(ObjectUtil.isNotEmpty(deviceCode), Device::getSbbh, deviceCode)
                .orderByAsc(Device::getCreatetime).orderByDesc(Device::getOnlinestate)
                .page(new Page<>(pageNo, pageSize));
        List<Device> records = page.getRecords();
        List<Catalog> list = catalogService.list();
        Map<String, String> map = list.stream().collect(Collectors.toMap(Catalog::getCatalogNumber, Catalog::getCatalogName, (v1, v2) -> v1));
        List<Department> list2 = departmentService.list();
        Map<String, String> umap = list2.stream().collect(Collectors.toMap(Department::getUnitUuid, Department::getUnitName, (v1, v2) -> v1));
        for (Device record : records) {
            record.setDeviceTypeName(map.get(record.getCatalogChild()));
            record.setBelongUnit(umap.get(record.getUnitUuid()));
        }
        return page;
    }

    @Override
    public List<DevicePageVO> getList(Long pageNo, Long pageSize, String deviceName, String deviceCode,String deviceState, String areaCode, String deviceType, String orgName) {
        return deviceMapper.getList((pageNo-1)*pageSize,pageSize,deviceName,deviceCode,deviceState,areaCode,deviceType,orgName);
    }

    @Override
    public Integer getCount(String deviceName, String deviceCode,String deviceState, String unitUuid, String deviceType, String orgName) {
        return deviceMapper.getCount(deviceName,deviceCode,deviceState,unitUuid,deviceType,orgName);
    }

    @Override
    public DeviceInfoVO getDetail(String sbbh) {
        Device device = this.lambdaQuery().eq(Device::getSbbh, sbbh).one();
        DeviceInfoVO deviceInfoVO = BeanUtil.toBean(device, DeviceInfoVO.class);
        String lastdata = device.getLastdata();
        if (ObjectUtil.isNotEmpty(lastdata)) {
            if(!"05".equals(device.getCatalogChild())){
                List<DataItem> dataItems = JSON.parseArray(lastdata, DataItem.class);
                // 过滤掉所有的空值
                List<DataItem> items = dataItems.stream().filter(dataItem -> ObjectUtil.isNotEmpty(dataItem.getValue()) && ObjectUtil.notEqual("deviceid", dataItem.getKey())).collect(Collectors.toList());
                deviceInfoVO.setDataItems(items);
            }else{
                List<DataItem> dataItems = new ArrayList<>();
                DataItem dataItem = new DataItem();
                dataItem.setLabel("播放地址");
                dataItem.setKey("url");
                dataItem.setValue(lastdata);
                dataItem.setUnit("");
                dataItems.add(dataItem);
                deviceInfoVO.setDataItems(dataItems);
            }

        }

        List<Department> list = departmentService.list();
        Optional<Department> optional = list.stream().filter(department -> ObjectUtil.equal(department.getUnitUuid(), deviceInfoVO.getUnitUuid())).findFirst();
        if (optional.isPresent()) {
            deviceInfoVO.setUnitName(optional.get().getUnitName());
        }
        List<Catalog> list2 = catalogService.list();
        Optional<Catalog> optional2 = list2.stream().filter(catalog -> ObjectUtil.equal(catalog.getCatalogNumber(), deviceInfoVO.getCatalogChild())).findFirst();
        if (optional2.isPresent()) {
            deviceInfoVO.setDeviceTypeName(optional2.get().getCatalogName());
        }
        return deviceInfoVO;
    }

    @Override
    public void updateDeviceOnlineState(List<Device> devices) {
        for (Device device : devices) {
            this.lambdaUpdate().eq(Device::getId, device.getId())
                    .set(Device::getOnlinestate, device.getOnlinestate())
                    .update();
        }
    }

    @Override
    public List<DeviceTypeDistributeVO> typeDistribute() {
        return deviceMapper.typeDistribute();
    }

    @Override
    public List<DeviceDetailVO> detailList() {
        return deviceMapper.detailList();
    }

    @Override
    public DeviceStateVO stateCount() {
        return deviceMapper.stateCount();
    }

    @Override
    public List<DeciveCityVO> deviceCityCount() {
        List<DeviceCityDTO> deviceCityDTOS = deviceMapper.listDeviceCityDTO();
        Map<String, List<DeviceCityDTO>> groups = deviceCityDTOS.stream().collect(Collectors.groupingBy(DeviceCityDTO::getCity));
        List<Catalog> catalogs = catalogService.list();
        List<DeciveCityVO> deciveCityVOS = deviceMapper.deviceCityCount();

        // 总设备数为0，补全默认的各分类数
        List<DeviceTypeDistributeVO> defaultList = new ArrayList<>();
        for (Catalog catalog : catalogs) {
            DeviceTypeDistributeVO vo = new DeviceTypeDistributeVO();
            vo.setDeviceNum(0L);
            vo.setCatalogName(catalog.getCatalogName());
            defaultList.add(vo);
        }


        for (DeciveCityVO deciveCityVO : deciveCityVOS) {
            List<DeviceCityDTO> cityDTOS = groups.get(deciveCityVO.getCity());
            if (cityDTOS == null) {
                deciveCityVO.setDeviceTypeDistributeList(defaultList);
                continue;
            }
            // 处理数据，补全所有类型的值
            List<DeviceTypeDistributeVO> list = new ArrayList<>();
            for (Catalog catalog : catalogs) {
                DeviceTypeDistributeVO vo = new DeviceTypeDistributeVO();
                Optional<DeviceCityDTO> optional = cityDTOS.stream().filter(cityDTO -> ObjectUtil.equal(cityDTO.getDeviceType(), catalog.getCatalogName())).findFirst();
                if (optional.isPresent()) {
                    vo.setDeviceNum(optional.get().getDeviceNum());
                } else {
                    vo.setDeviceNum(0L);
                }
                vo.setCatalogName(catalog.getCatalogName());
                list.add(vo);
            }
            deciveCityVO.setDeviceTypeDistributeList(list);
        }
        return deciveCityVOS;
    }

    @Override
    public List<DeviceLastData> lastDataList() {
        List<DeviceLastData> deviceLastDataList = deviceMapper.lastDataList();
        for (DeviceLastData deviceLastData : deviceLastDataList) {
            String lastData = deviceLastData.getLastData();
            List<DataItem> dataItems = JSON.parseArray(lastData, DataItem.class);
            List<DataItem> itemList = dataItems.stream().filter(dataItem -> ObjectUtil.isNotEmpty(dataItem.getValue()) && ObjectUtil.notEqual("deviceid", dataItem.getKey())).collect(Collectors.toList());
            String newLastData = deviceLastData.getDeviceName() + "监测到 ";
            List<String> vList = new ArrayList<>();
            for (DataItem dataItem : itemList) {
                vList.add(dataItem.getLabel() + dataItem.getValue() + dataItem.getUnit());
            }
            newLastData += String.join(",", vList);
            deviceLastData.setLastData(newLastData);
        }
        return deviceLastDataList;
    }

    @Override
    public List<DeviceVO> deviceList(String deviceType) {
        // 改为 查询所有lastData不为空的设备，包含离线
        return deviceMapper.deviceList(deviceType);
    }

    @Override
    public LastDataVO lastdata(Long id) {
        Device device = this.getById(id);
        String lastdata = device.getLastdata();
        List<DataItem> dataItems = JSON.parseArray(lastdata, DataItem.class);
        List<DataItem> itemList = dataItems.stream().filter(dataItem -> ObjectUtil.isNotEmpty(dataItem.getValue())).collect(Collectors.toList());
        Map<String, String> data = new HashMap<>();
        for (DataItem dataItem : itemList) {
            data.put(dataItem.getKey(), dataItem.getValue() + dataItem.getUnit());
        }
        LastDataVO lastDataVO = new LastDataVO();
        lastDataVO.setData(data);
        lastDataVO.setDataItemList(itemList);
        return lastDataVO;
    }

    @Override
    public WaterMonitorDataVO waterMonitorData(Long id) {
        Device device = this.getById(id);
        String sbbh = device.getSbbh();
        Query query = new Query(Criteria.where("deviceId").is(sbbh)).with(Sort.by(Sort.Direction.DESC, "dataTime")).limit(20);
        List<MongoDeviceData> deviceDataList = mongoTemplate.find(query, MongoDeviceData.class, "device_data");
        List<MongoDeviceData> reverseData = CollectionUtil.reverse(deviceDataList);


        List<String> collectTimeList = new ArrayList<>();
        List<Double> v1List = new ArrayList<>();
        List<Double> v2List = new ArrayList<>();
        // WTemp dissolveO
        for (MongoDeviceData mongoDeviceData : reverseData) {
            collectTimeList.add(DateUtil.format(mongoDeviceData.getDataTime(), "yyyy-MM-dd hh:mm:ss"));
            Optional<DataItem> optional1 = mongoDeviceData.getDataItems().stream().filter(dataItem -> "WTemp".equals(dataItem.getKey())).findFirst();
            Optional<DataItem> optional2 = mongoDeviceData.getDataItems().stream().filter(dataItem -> "dissolveO".equals(dataItem.getKey())).findFirst();
            if (optional1.isPresent() && ObjectUtil.isNotEmpty(optional1.get().getValue())) {
                v1List.add(Double.valueOf(optional1.get().getValue()));
            } else {
                v1List.add(0.0);
            }
            if (optional2.isPresent() && ObjectUtil.isNotEmpty(optional2.get().getValue())) {
                v2List.add(Double.valueOf(optional2.get().getValue()));
            } else {
                v2List.add(0.0);
            }
        }
        DeviceHisDataVO wTemp = new DeviceHisDataVO();
        wTemp.setCollectTimeList(collectTimeList);
        wTemp.setValueList(v1List);
        DeviceHisDataVO dissolveO = new DeviceHisDataVO();
        dissolveO.setCollectTimeList(collectTimeList);
        dissolveO.setValueList(v2List);
        return new WaterMonitorDataVO().setWTemp(wTemp).setDissolveO(dissolveO);
    }

    @Override
    public DeviceStatictisVO dataList(Long id) {
        Device device = this.getById(id);
        //String title = deviceMapper.getDeviceTitle(id);
        String sbbh = device.getSbbh();
        String catalog = device.getCatalogChild();
        Query query = new Query(Criteria.where("deviceId").is(sbbh)).with(Sort.by(Sort.Direction.DESC, "dataTime")).limit(100);
        List<MongoDeviceData> deviceDataList = mongoTemplate.find(query, MongoDeviceData.class, "device_data");
        List<MongoDeviceData> reverseData = CollectionUtil.reverse(deviceDataList);

        DeviceStatictisVO vo = new DeviceStatictisVO();
        List<String> collectTimeList = new ArrayList<>();
        List<DataKeyEnum> dataKeyEnums = null;
        if ("01".equals(catalog)) {
            dataKeyEnums = CataKeysConstant.turang;
        } else if ("02".equals(catalog)) {
            dataKeyEnums = CataKeysConstant.dapeng;
        } else if ("03".equals(catalog)) {
            dataKeyEnums = CataKeysConstant.qixiang;
        } else if ("04".equals(catalog)) {
            dataKeyEnums = CataKeysConstant.shuizhi;
        } else {
            return vo;
        }
        Map<String,Object> dataList = new HashMap<>();
        for (DataKeyEnum dataKeyEnum : dataKeyEnums) {
            String code = dataKeyEnum.getCode();
            List<Object> list = new ArrayList<>();
            // WTemp dissolveO
            for (MongoDeviceData mongoDeviceData : reverseData) {
                Optional<DataItem> optional1 = mongoDeviceData.getDataItems().stream().filter(dataItem -> code.equals(dataItem.getKey())).findFirst();
                if (optional1.isPresent() && ObjectUtil.isNotEmpty(optional1.get().getValue())) {
                    list.add(Double.valueOf(optional1.get().getValue()));
                } else {
                    list.add("-");
                }
            }
            dataList.put(code, list);
        }

        for (MongoDeviceData mongoDeviceData : reverseData) {
            collectTimeList.add(DateUtil.format(mongoDeviceData.getDataTime(), "yyyy-MM-dd hh:mm:ss"));
        }
        vo.setSbbh(sbbh);
        vo.setDataList(dataList);
        vo.setCollectTimeList(collectTimeList);
        vo.setTitle(device.getCustomName());
        return vo;
    }

    @Override
    public void exportExcel(HttpServletResponse response, String deviceName, String deviceCode, String deviceState, String unitUuid, String deviceType) {
        List<Device> records = this.lambdaQuery()
                .eq(ObjectUtil.isNotEmpty(unitUuid), Device::getUnitUuid, unitUuid)
                .eq(ObjectUtil.isNotEmpty(deviceState), Device::getOnlinestate, deviceState)
                .eq(ObjectUtil.isNotEmpty(deviceType), Device::getCatalogChild, deviceType)
                .like(ObjectUtil.isNotEmpty(deviceName), Device::getSbmc, deviceName)
                .like(ObjectUtil.isNotEmpty(deviceCode), Device::getSbbh, deviceCode)
                .orderByDesc(Device::getOnlinestate)
                .list();
        List<Catalog> list = catalogService.list();
        Map<String, String> map = list.stream().collect(Collectors.toMap(Catalog::getCatalogNumber, Catalog::getCatalogName, (v1, v2) -> v1));
        List<Department> list2 = departmentService.list();
        Map<String, String> umap = list2.stream().collect(Collectors.toMap(Department::getUnitUuid, Department::getUnitName, (v1, v2) -> v1));
        for (Device record : records) {
            record.setDeviceTypeName(map.get(record.getCatalogChild()));
            record.setBelongUnit(umap.get(record.getUnitUuid()));
        }

        List<DeviceExportDTO> dtos = BeanUtil.copyToList(records, DeviceExportDTO.class, null);
        for (DeviceExportDTO dto : dtos) {
            if ("1".equals(dto.getSbzt())){
                dto.setSbzt("在线");
            } else {
                dto.setSbzt("离线");
            }
        }
        try {
            //HttpServletResponse消息头参数设置
            response.setCharacterEncoding("UTF-8");
            response.setHeader("Content-Transfer-Encoding", "binary");
            response.setHeader("Cache-Control", "must-revalidate, post-check=0, pre-check=0");
            response.setHeader("Pragma", "public");
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8");
            String fileName = "导出设备列表"+ ".xlsx";
            fileName = new String(fileName.getBytes(), "ISO-8859-1");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName );
            EasyExcel.write(response.getOutputStream(), DeviceExportDTO.class)
                    .autoCloseStream(Boolean.FALSE)
                    .sheet("导出列表")
                    .doWrite(dtos);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public List<DeviceTypeDistributeVO> getIotCatalog(String name) {
        return deviceMapper.getIotCatalog(name);
    }

    @Override
    public List<DeviceLastDataVO> getDeviceData(String name) {
        List<Device> deviceList = this.lambdaQuery()
                .eq(ObjectUtil.isNotEmpty(name), Device::getAzwz, name)
                .isNotNull(Device::getLastdata)
                .ne(Device::getCatalogChild,"05")
                .list();
        List<DeviceLastDataVO> dataVOList = new ArrayList<>();
        if(CollectionUtil.isNotEmpty(deviceList)){
            for(Device device : deviceList){
                String lastdata = device.getLastdata();
                List<DataItem> dataItems = JSON.parseArray(lastdata, DataItem.class);
                List<DataItem> itemList = dataItems.stream().filter(dataItem -> ObjectUtil.isNotEmpty(dataItem.getValue()) && !"0".equals(dataItem.getUnit())).collect(Collectors.toList());
                Map<String, String> data = new HashMap<>();
                for (DataItem dataItem : itemList) {
                    data.put(dataItem.getKey(), dataItem.getValue() + dataItem.getUnit());
                }
                DeviceLastDataVO deviceLastDataVO = new DeviceLastDataVO();
                deviceLastDataVO.setSbmc(device.getSbmc());
                //deviceLastDataVO.setData(data);
                deviceLastDataVO.setDataItemList(itemList);
                dataVOList.add(deviceLastDataVO);
            }
        }
        return dataVOList;
    }

    @Override
    public List<VideoUrlVO> getVideoUrl(String name) {
        List<Device> deviceList = this.lambdaQuery()
                .eq(Device::getAzwz, name)
                .eq(Device::getCatalogChild,"05")
                .list();
        List<VideoUrlVO> videoUrlVOList = new ArrayList<>();
        if(CollectionUtil.isNotEmpty(deviceList)){
            for(Device device : deviceList){
                VideoUrlVO videoUrlVO = new VideoUrlVO();
                videoUrlVO.setUrl(device.getLastdata());
                videoUrlVO.setSbmc(device.getSbmc());
                videoUrlVOList.add(videoUrlVO);
            }
        }
        return videoUrlVOList;
    }

    @Override
    public List<DeviceHistoryDataVO> getHistoryData(String name) {
        List<Device> deviceList = this.lambdaQuery()
                .eq(Device::getAzwz, name)
                .list();
        List<DeviceHistoryDataVO> dataVOList = new ArrayList<>();
        if(CollectionUtil.isNotEmpty(deviceList)){
            for(Device device : deviceList){
                String sbbh = device.getSbbh();
                String catalog = device.getCatalogChild();
                Query query = new Query(Criteria.where("deviceId").is(sbbh)).with(Sort.by(Sort.Direction.DESC, "dataTime")).limit(100);
                List<MongoDeviceData> deviceDataList = mongoTemplate.find(query, MongoDeviceData.class, "device_data");
                List<MongoDeviceData> reverseData = CollectionUtil.reverse(deviceDataList);

                DeviceHistoryDataVO vo = new DeviceHistoryDataVO();
                List<String> collectTimeList = new ArrayList<>();
                List<DataKeyEnum> dataKeyEnums = null;
                if ("01".equals(catalog)) {
                    dataKeyEnums = CataKeysConstant.turang;
                } else if ("02".equals(catalog)) {
                    dataKeyEnums = CataKeysConstant.dapeng;
                } else if ("03".equals(catalog)) {
                    dataKeyEnums = CataKeysConstant.qixiang;
                } else if ("04".equals(catalog)) {
                    dataKeyEnums = CataKeysConstant.shuizhi;
                } else {
                    return new ArrayList<>();
                }
                Map<String,Object> dataList = new HashMap<>();
                for (DataKeyEnum dataKeyEnum : dataKeyEnums) {
                    String code = dataKeyEnum.getCode();
                    List<Object> list = new ArrayList<>();
                    // WTemp dissolveO
                    for (MongoDeviceData mongoDeviceData : reverseData) {
                        Optional<DataItem> optional1 = mongoDeviceData.getDataItems().stream().filter(dataItem -> code.equals(dataItem.getKey())).findFirst();
                        if (optional1.isPresent() && ObjectUtil.isNotEmpty(optional1.get().getValue())) {
                            list.add(Double.valueOf(optional1.get().getValue()));
                        } else {
                            list.add("-");
                        }
                    }
                    dataList.put(code, list);
                }

                for (MongoDeviceData mongoDeviceData : reverseData) {
                    collectTimeList.add(DateUtil.format(mongoDeviceData.getDataTime(), "yyyy-MM-dd hh:mm:ss"));
                }
                vo.setSbmc(device.getSbmc());
                vo.setDataList(dataList);
                vo.setCollectTimeList(collectTimeList);
                dataVOList.add(vo);
            }
        }
        return dataVOList;
    }

    @Override
    public List<DeviceCatalogVO> deviceCatalogNumCount() {
        return deviceMapper.deviceCatalogNumCount();
    }

    @Override
    public Integer gardenCount(String gardenName) {
        return deviceMapper.gardenCount(gardenName);
    }

    @Override
    public DeviceLastDataVO gardenDeviceData(String gardenName) {
        Integer deviceId = deviceMapper.gardenDeviceList(gardenName);
        if(deviceId > 0){
            Device device = this.getById(deviceId);
            String lastdata = device.getLastdata();
            List<DataItem> newDataItems = new ArrayList<>();
            List<DataItem> dataItems = JSON.parseArray(lastdata, DataItem.class);
            for(DataItem dataItem : dataItems){
                if(!dataItem.getKey().contains("deviceid")){
                    newDataItems.add(dataItem);
                }
            }
            DeviceLastDataVO deviceLastDataVO = new DeviceLastDataVO();
            deviceLastDataVO.setSbmc(device.getSbmc());
            deviceLastDataVO.setDataItemList(newDataItems);
            return deviceLastDataVO;
        }
        return null;
    }
}
