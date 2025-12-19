package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysOperatorRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.zdww.agro.manager.dto.*;
import java.util.List;
import java.util.Map;

/**
 *
 * @author swh
 * @date 2021/6/29 15:19
 * 操作组件管理
 **/
@FeignClient(name = "manager-server", fallback = SysOperatorRemoteHystrix.class)
public interface SysOperatorClient {

    /**
     * 获取操作管理列表
     * @param operatorName 操作名称
     * @param pageSize 分页每页个数
     * @param page 分页页数
     * @param menuId 菜单主键
     * @param platId 平台主键
     * @return 返回分页支持分页查询的操作List
     */
    @GetMapping(value = "/operatorList")
    PageResult operatorList(@RequestParam(value = "operatorName") String operatorName, @RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "page") int page, @RequestParam(value = "menuId") String menuId, @RequestParam(value = "platId") String platId);

    /**
     * 新增操作
     * @param sysOperator 操作实体
     * @return 返回操作实体SysOperator
     */
    @PostMapping(value = "/operator/insertOperator")
    SysOperator insertOperator(@RequestBody SysOperator sysOperator);

    /**
     * 更新操作
     * @param sysOperator 新的操作实体
     * @param operatorId 旧的主键
     * @return 返回新的操作实体SysOperator
     */
    @PostMapping(value = "/operator/{operatorId}")
    SysOperator updateOperator(@RequestBody SysOperator sysOperator, @PathVariable("operatorId") String operatorId);

    /**
     * 批量启用操作
     * @param groupId 需要启用的操作主键List
     * @return 返回启用成功或失败信息String
     */
    @PostMapping(value = "/operator/operatorStart", produces = "text/plain;charset=UTF-8")
    String operatorStart(@RequestBody List<String> groupId);

    /**
     * 批量停用操作
     * @param groupId 需要停用的操作主键List
     * @return 返回停用成功或失败信息String
     */
    @PostMapping(value = "/operator/operatorStop", produces = "text/plain;charset=UTF-8")
    String operatorStop(@RequestBody List<String> groupId);

    /**
     * 删除操作信息
     * @param groupId 需要删除的操作主键List
     * @return 返回删除成功或失败信息String
     */
    @PostMapping(value = "/operator/operatorDelete", produces = "text/plain;charset=UTF-8")
    String operatorDelete(@RequestBody List<String> groupId);

    /**
     * 根据菜单主键、操作状态、操作类型及用户查询操作信息
     * @param menuId 菜单主键
     * @param operatorState 操作状态
     * @param operatorType 操作类型（顶部按钮 / 单行按钮）
     * @param userId 用户主键
     * @return 返回操作信息List<Map<String,Object>>
     */
    @GetMapping(value = "/operator/queryByIdAndState")
    List<Map<String,Object>> queryByIdAndState(@RequestParam(value = "menuId") String menuId, @RequestParam(value = "operatorState") String operatorState, @RequestParam(value = "operatorType") String operatorType, @RequestParam(value = "userId") String userId);

    /**
     * 操作名称重复校验
     * @param operatorId 操作主键
     * @param menuId 菜单主键
     * @param operatorName 操作名称
     * @param operatorType 操作类型（顶部按钮 / 单行按钮）
     * @return 返回操作名称是否重复信息String
     */
    @GetMapping(value = "/operator/checkOperatorName", produces = "text/plain;charset=utf-8")
    String checkOperatorName(@RequestParam(value = "operatorId") String operatorId, @RequestParam(value = "menuId") String menuId, @RequestParam(value = "operatorName") String operatorName, @RequestParam(value = "operatorType") String operatorType);

    /**
     * 根据用户主键获取应用
     * @param userId 用户主键
     * @return 返回平台应用List<Map<String,Object>>
     */
    @GetMapping(value = "/operator/getPlatform")
    List<Map<String,Object>> getPlatform(@RequestParam(value = "userId") String userId);
}
