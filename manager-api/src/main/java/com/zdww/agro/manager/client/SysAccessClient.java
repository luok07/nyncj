package com.zdww.agro.manager.client;

import com.zdww.agro.manager.dto.PageResult;
import com.zdww.agro.manager.dto.SysAccess;
import com.zdww.agro.manager.remoteHystrix.SysAccessRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/6/29 11:11
 * 统一接入组件管理
 **/

@FeignClient(name = "manager-server", fallback = SysAccessRemoteHystrix.class)
// TODO Client side validation can be enabled as needed
public interface SysAccessClient {



    /**
     * 获取SysAccess列表信息
     * @param platformId
     * @param pageSize
     * @param page
     * @return 返回sysAccess表pageResult
     * @throws Exception
     */
    @GetMapping("/access/accessList")
    PageResult accessList(@RequestParam(value = "platformId") String platformId, @RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "page") int page);

    /**
     * 新建客户端信息
     * @param sysAccess
     * @return 返回客户端信息SysAccess
     * @throws Exception
     */
    @PostMapping("/access/accessAdd")
    SysAccess accessAdd(@RequestBody SysAccess sysAccess);

    /**
     * 删除客户端信息
     * @param groupId
     * @return 返回删除结果Map
     */
    @PostMapping("/access/deleteSysAccess")
    Map<String,Object> deleteSysAccess(@RequestBody List<String> groupId);

    /**
     * 编辑客户端信息
     * @param sysAccess
     * @param clientId
     * @return 返回编辑后状态与时间SysAccess
     */
    @PostMapping("/access/updateSysAccess/{clientId}")
    SysAccess updateSysAccess(@RequestBody SysAccess sysAccess, @PathVariable String clientId);

    /**
     * 生成客户端id和密码
     * @return 返回生成客户端结果与状态Map
     */
    @PostMapping("/access/generationCoding")
    Map<String,Object> generationCoding();

    /**
     * 检查接入的平台是否重复
     * @param platformName
     * @return 返回检查结果状态boolean
     */
    @GetMapping("/access/checkPlatformId")
    boolean checkPlatformId(@RequestParam(value = "platformName") String platformName,@RequestParam(value = "clientId") String clientId);

    /**
     * 第三方系统接入
     * @param clientId 客户端id
     * @return 返回第三方系统接入结果SysAccess
     */
    @GetMapping("/access/getClientInfo")
    SysAccess getClientInfo(@RequestParam(value = "clientId") String clientId);

}
