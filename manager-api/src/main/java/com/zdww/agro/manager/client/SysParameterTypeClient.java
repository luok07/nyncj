package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysParameterRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.zdww.agro.manager.dto.*;
import java.util.List;
import java.util.Map;

/**
 * @author swh
 * @date 2021/6/29 15:29
 * 参数类型组件管理
 **/
@FeignClient(name = "manager-server", fallback = SysParameterRemoteHystrix.class)
public interface SysParameterTypeClient {

    /**
     * 获取多个参数类型列表
     * @param applicationCode 应用编码
     * @param paraTypeState 参数类型状态
     * @param updateTime updateTime
     * @return 返回参数类型实体List<SysParameterType>
     */
    @GetMapping("/paraType/paraTypeList")
    List<SysParameterType> paraTypeList(@RequestParam("applicationCode") String applicationCode,@RequestParam("paraTypeState") String paraTypeState,@RequestParam("updateTime") String updateTime);

    /**
     * 获取单个参数类型信息
     * @param paraTypeId
     * @param paraTypeName
     * @author lixr 修改
     * @return
     * @throws Exception
     */
    @GetMapping("/paraType/getParaTypeOne")
    public List<SysParameterType> getParaTypeOne(@RequestParam("paraTypeId") String paraTypeId,@RequestParam("paraTypeName") String paraTypeName);
    /**
     * 获取参数类型分页列表
     * @param pageSize 页面大小
     * @param page 页数
     * @param paraTypeName 参数类型名称
     * @return 返回分页参数类型List
     */
    @GetMapping("/paraType")
    PageResult paraTypes(@RequestParam(value = "pageSize") Integer pageSize, @RequestParam(value = "page") Integer page, @RequestParam(value = "paraTypeName") String paraTypeName);

    /**
     * 新增参数类型
     * @param SysParameterTypeEntity 参数类型实体
     * @return 返回参数类型实体SysParameterType
     */
    @PostMapping("/paraType/insertParaType")
    SysParameterType insertParaType(@RequestBody SysParameterType SysParameterTypeEntity);

    /**
     * 更新参数类型
     * @param sysParameterType 新的参数类型实体
     * @param paraTypeId 旧的参数类型主键
     * @return 返回新的参数实体SysParameterType
     */
    @PostMapping("/paraType/{paraTypeId}")
    SysParameterType updateParameterType(@RequestBody SysParameterType sysParameterType,@PathVariable String paraTypeId);

    /**
     * 删除参数类型校验
     * @param groupId 参数类型主键List
     * @return 返回校验结果Map<String,Object>
     */
    @PostMapping("/paraType/deleteParaTypesCheck")
    Map<String,Object> deleteParaTypesCheck(@RequestBody List<String> groupId);

    /**
     * 批量删除参数类型
     * @param groupId 参数类型主键List
     * @return 返回是否删除Map<String,Object>
     */
    @PostMapping("/paraType/deleteParaTypes")
    Map<String,Object> deleteParaTypes(@RequestBody List<String> groupId);

    /**
     * 参数类型名称重复验证
     * @param paraTypeId 参数类型主键
     * @param paraTypeName 参数类型名称
     * @return 返回参数名称是否重复信息String
     */
    @GetMapping("/paraType/checkParaTypeName")
    String checkParaTypeName(@RequestParam(value = "paraTypeId") String paraTypeId,@RequestParam(value = "paraTypeName") String paraTypeName);

    /**
     * 获取参数类型树
     * @return 返回List<Map<String, Object>>
     */
    @GetMapping("/paraType/getTree")
    List<Map<String, Object>> getTree();
}
