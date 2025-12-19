package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysAreaRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import com.zdww.agro.manager.dto.*;
import java.util.List;
import java.util.Map;

/**
 * @author shiwh
 * @date 2021/6/29 11:32
 * 地区行政区划管理
 **/
@FeignClient(name = "manager-server", fallback = SysAreaRemoteHystrix.class)
public interface SysAreaClient {

    /**
     * 获取多个地区行政区划信息
     * @param parentAreaCode 父级区划编码
     * @param areaCode 区划编码
     * @param state 状态
     * @return
     */
    @GetMapping("/area/getAreaList")
    List<Map<String, Object>> getAreaList(@RequestParam(value = "parentAreaCode") String parentAreaCode, @RequestParam(value = "areaCode") String areaCode, @RequestParam(value = "state") String state);


    /**
     * 获取单个地区行政区划信息
     * @param areaId 区划主键
     * @param areaCode 区划编码
     * @return
     */
    @GetMapping("/area/getAreaOne")
    Map<String, Object> getAreaInfoByAreaId(@RequestParam("areaId") String areaId,@RequestParam("areaCode") String areaCode);

    /**
     * 保存地区行政区划信息
     * @param areaEntity 区划实体
     * @return
     */
    @PostMapping("/area/insertArea")
    SysAreaEntity insertArea(@RequestBody SysAreaEntity areaEntity);

    /**
     * 更新地区行政区划信息
     * @param areaEntity 区划实体
     * @return
     */
    @PostMapping("/area/updateArea")
    Map<String, Object> updateArea(@RequestBody SysAreaEntity areaEntity);

    /**
     * 删除行政区划信息
     * @param areaId
     * @return
     */
    @GetMapping("/area/deleteArea")
    Map<String, Object> deleteArea(@RequestParam("areaId") String areaId);

    /**
     * 根据父级code获取下级区划信息
     * @param areaCode
     * @return
     */
    @GetMapping("/area/getAreaInfoByParentCode")
    List<SysAreaEntity> getAreaInfoByParentCode(@RequestParam("areaCode") String areaCode);


}
