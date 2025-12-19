package com.zdww.agro.iotserver.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.iotserver.entity.Device;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.iotserver.vo.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * <p>
 * 设备信息 服务类
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
public interface DeviceService extends IService<Device> {

    Page<Device> pageList(Long pageNo, Long pageSize, String deviceName, String deviceCode, String deviceState, String unitUuid, String deviceType);


    List<DevicePageVO> getList(Long pageNo, Long pageSize, String deviceName, String deviceCode,String deviceState, String areaCode, String deviceType, String orgName);

    Integer getCount(String deviceName, String deviceCode,String deviceState, String areaCode, String deviceType, String orgName);

    DeviceInfoVO getDetail(String sbbh);


    void updateDeviceOnlineState(List<Device> devices);

    /**
     * 设备类型分类情况
     * @return
     */
    List<DeviceTypeDistributeVO> typeDistribute();

    /**
     * 设备明细情况
     * @return
     */
    List<DeviceDetailVO> detailList();

    /**
     * 设备在线离线数
     * @return
     */
    DeviceStateVO stateCount();

    /**
     * 设备分布
     * @return
     */
    List<DeciveCityVO> deviceCityCount();

    /**
     * 设备实时数据列表（在线）
     * @return
     */
    List<DeviceLastData> lastDataList();

    /**
     * 设备列表
     * @param deviceType
     * @return
     */
    List<DeviceVO> deviceList(String deviceType);

    /**
     * 实时数据
     * @param id
     * @return
     */
    LastDataVO lastdata(Long id);

    /**
     * 水质设备监测数据
     * @param id
     * @return
     */
    WaterMonitorDataVO waterMonitorData(Long id);


    /**
     * 设备数据分析
     * @param id
     * @return
     */
    DeviceStatictisVO dataList(Long id);

    void exportExcel(HttpServletResponse response, String deviceName, String deviceCode, String deviceState, String unitUuid, String deviceType);


    List<DeviceTypeDistributeVO> getIotCatalog(String name);

    List<DeviceLastDataVO> getDeviceData(String name);

    List<VideoUrlVO> getVideoUrl(String name);


    List<DeviceHistoryDataVO> getHistoryData(String name);


    List<DeviceCatalogVO> deviceCatalogNumCount();


    Integer gardenCount(String gardenName);


    DeviceLastDataVO gardenDeviceData(String gardenName);

}
