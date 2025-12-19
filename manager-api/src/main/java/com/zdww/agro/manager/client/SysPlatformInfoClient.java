package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysPlatformInfoRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import com.zdww.agro.manager.dto.*;
import java.util.List;
import java.util.Map;

/**
 * @author swh
 * @date 2021/6/29 15:33
 * 业务系统组件管理
 **/
@FeignClient(name = "manager-server", fallback = SysPlatformInfoRemoteHystrix.class)
public interface SysPlatformInfoClient {

    /**
     * 分页获取平台信息
     * @param pageSize 分页大小
     * @param page 页数
     * @return 返回分页List
     */
    @GetMapping(value = "/platform/list")
    PageResult platformInfoList(@RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "page") int page);

    /**
     * 通过平台Id获取平台树
     * @param parentId 父级平台主键
     * @return 返回平台实体集合List<SysPlatformInfo>
     */
    @GetMapping("/platform/getChildren")
    List<SysPlatformInfo> getChildren(@RequestParam(value = "parentId") String parentId);

    /**
     * 更新平台信息
     * @param sysPlatformInfo 新的平台实体
     * @return 返回更新成功或失败int值
     */
    @PostMapping("/platform/update")
    int update(@RequestBody SysPlatformInfo sysPlatformInfo);

    /**
     * 新增平台信息
     * @param sysPlatformInfo 平台信息实体
     * @return 返回平台信息实体
     */
    @PostMapping("/platform/insert")
    SysPlatformInfo insert(@RequestBody SysPlatformInfo sysPlatformInfo);

    /**
     * 删除平台信息
     * @param id 平台主键
     * @return 返回删除成功或失败Int值
     */
    @GetMapping("/platform/delete")
    int delete(@RequestParam(value = "id") String id);

    /**
     * 获取平台树
     * @return 返回平台信息List<Map<String, Object>>
     */
    @GetMapping(value = "/platform/getTree")
    List<Map<String, Object>> getTree();

    /**
     * 判断平台是否与其他功能有关联
     * @param platId 平台主键
     * @return 返回boolean
     */
    @GetMapping(value = "/platform/hasRelate")
    boolean hasRelate(@RequestParam(value = "platId") String platId);

    /**
     * 平台重复性校验
     * @param sysPlatformInfo 平台实体
     * @return 返回校验结果Map<String, Object>
     */
    @PostMapping("/platform/isUnique")
    Map<String, Object> isUnique(@RequestBody SysPlatformInfo sysPlatformInfo);
}
