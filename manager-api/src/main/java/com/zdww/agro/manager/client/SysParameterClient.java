package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysParameterRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.zdww.agro.manager.dto.*;
import java.util.List;
import java.util.Map;

/**
 * @author swh
 * @date 2021/6/29 15:25
 * 参数组件管理
 **/

@FeignClient(name = "manager-server", fallback = SysParameterRemoteHystrix.class)
public interface SysParameterClient {

    /**
     * 通过参数类型主键获取所有参数
     * @param paraTypeId 参数类型主键
     * @return 返回参数List
     */
    @GetMapping("/paras/parasList")
    List<SysParameter> parasList(@RequestParam(value = "paraTypeId") String paraTypeId);

    /**
     * 分页查询参数列表
     * @param pageSize 页面大小
     * @param page 页数
     * @param paraName 参数名称
     * @param paraTypeId 参数类型主键
     * @return 返回分页参数List
     */
    @GetMapping("/paras")
    PageResult paras(@RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "page") int page, @RequestParam(value = "paraName") String paraName, @RequestParam(value = "paraTypeId") String paraTypeId);

    /**
     * 新增参数
     * @param sysParameter 参数实体
     * @return 返回参数实体SysParameter
     */
    @PostMapping("/paras/insertPara")
    SysParameter insertPara(@RequestBody SysParameter sysParameter);

    /**
     * 更新参数
     * @param sysParameter 新的参数实体
     * @param paraId 旧的参数主键
     * @return 返回新的参数实体SysParameter
     */
    @PostMapping("/paras/{paraId}")
    SysParameter updateParameter(@RequestBody SysParameter sysParameter,@PathVariable("paraId") String paraId);

    /**
     * 删除参数校验
     * @param groupId 参数主键List
     * @return 返回是否可以删除Map<String,Object>
     */
    @PostMapping("/paras/deleteParasCheck")
    Map<String,Object> deleteParasCheck(@RequestBody List<String> groupId);

    /**
     * 批量删除参数
     * @param groupId 参数主键List
     * @return 返回删除结果Map<String,Object>
     */
    @PostMapping("/paras/deleteParas")
    Map<String,Object> deleteParas(@RequestBody List<String> groupId);

    /**
     * 检查参数名称是否重复
     * @param paraTypeId 参数类型主键
     * @param paraId 参数主键
     * @param paraName 参数名称
     * @return 返回参数名称是否重复信息String
     */
    @GetMapping(value = "/paras/paraNameRepeatCheck", produces = "text/plain;charset=utf-8")
    String paraNameRepeatCheck(@RequestParam(value = "paraTypeId") String paraTypeId, @RequestParam(value = "paraId") String paraId, @RequestParam(value = "paraName") String paraName);

    /**
     * 根据参数类型主键和参数编码,获取参数信息
     * @param paraTypeId 参数类型主键
     * @param paraCode 参数编码
     * @return 返回参数实体SysParameter
     */
    @GetMapping("/paras/getParaByTypeAndCode")
    SysParameter getParaByTypeAndCode(@RequestParam(value = "paraTypeId") String paraTypeId, @RequestParam(value = "paraCode") String paraCode);
}
