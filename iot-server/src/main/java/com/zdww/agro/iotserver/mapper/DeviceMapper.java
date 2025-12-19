package com.zdww.agro.iotserver.mapper;

import com.zdww.agro.iotserver.dto.DeviceCityDTO;
import com.zdww.agro.iotserver.entity.Device;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zdww.agro.iotserver.vo.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 设备信息 Mapper 接口
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@Mapper
public interface DeviceMapper extends BaseMapper<Device> {

    List<DevicePageVO> getList(@Param("start") Long start,@Param("pageSize") Long pageSize,@Param("deviceName") String deviceName,
                               @Param("deviceCode") String deviceCode,
                         @Param("deviceState") String deviceState,@Param("areaCode") String areaCode,@Param("deviceType") String deviceType,
                         @Param("orgName") String orgName);

    Integer getCount(@Param("deviceName") String deviceName,@Param("deviceCode") String deviceCode,
                     @Param("deviceState") String deviceState,@Param("areaCode") String areaCode,@Param("deviceType") String deviceType,
                     @Param("orgName") String orgName);

    List<DeviceTypeDistributeVO> typeDistribute();

    List<DeviceDetailVO> detailList();

    DeviceStateVO stateCount();

    List<DeciveCityVO> deviceCityCount();

    List<DeviceLastData> lastDataList();

    List<DeviceCityDTO> listDeviceCityDTO();

    List<DeviceVO> deviceList(String deviceType);

    String getDeviceTitle(@Param("id") Long id);

    List<DeviceTypeDistributeVO> getIotCatalog(@Param("name")String name);

    List<DeviceCatalogVO> deviceCatalogNumCount();

    Integer gardenCount(@Param("gardenName")String gardenName);

    Integer gardenDeviceList(@Param("gardenName")String gardenName);
}
