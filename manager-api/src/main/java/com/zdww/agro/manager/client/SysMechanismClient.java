package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysMechanismRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import com.zdww.agro.manager.dto.*;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/7/1 16:45
 * 机构组件管理
 **/
@FeignClient(name = "manager-server", fallback = SysMechanismRemoteHystrix.class)
public interface SysMechanismClient {
    /**
     *通过父级机构Code获取机构树
     * @param parentMechanismCode 父级机构Code
     * @return 通过父级机构Code获取机构树List
     */
    @GetMapping("/mechanism/getChildrenList")
    List<SysMechanismEntity> getChildrenList(@RequestParam("parentMechanismCode") String parentMechanismCode);

    /**
     *新增机构信息
     * @param mechanismEntity 机构实体
     * @return 返回机构实体SysMechanismEntity
     */
    @PostMapping("/mechanism/insertMechanism")
    SysMechanismEntity insertMechanism(@RequestBody SysMechanismEntity mechanismEntity);

    /**
     *通过机构id查询机构信息
     * @param mechanismId 机构id
     * @return 通过机构id查询机构信息Map
     */
    @GetMapping("/mechanism/getMechanismById")
    Map<String, Object> getMechanismById(@RequestParam("mechanismId") String mechanismId);

    /**
     *删除机构信息
     * @param mechanismId 机构id
     * @return 返回被删除机构信息Map
     */
    @GetMapping("/mechanism/deleteMechanism")
    Map<String, Object> deleteMechanism(@RequestParam("mechanismId") String mechanismId);

    /**
     *更新机构信息
     * @param mechanismEntity 机构实体
     * @return 返回更改信息Map
     */
    @PostMapping("/mechanism/updateMechanism")
    Map<String, Object> updateMechanism(@RequestBody SysMechanismEntity mechanismEntity);

    /**
     *获取机构树数据
     * @param userName 用户名
     * @return 获取机构树数据Map
     */
    @GetMapping("/mechanism/getTreeByType")
    Map<String, Object> getTreeByType(@RequestParam("userName") String userName);

    /**
     *获取用户所属部门及下属部门机构树数据
     * @param userName 用户名
     * @return 返回用户所属部门及下属部门机构树数据Map
     */
    @GetMapping("/mechanism/getTree")
    Map<String, Object> getTree(@RequestParam("userName") String userName);

    /**
     *获取该部门下的所有部门主键
     * @param mechanismId 机构id
     * @return 获取该部门下的所有部门主键List
     */
    @GetMapping("/mechanism/getMechanismChild")
    List<String> getMechanismChild(@RequestParam("mechanismId") String mechanismId);

    /**
     *获取该部门下的所有部门名称
     * @param mechanismId 机构id
     * @return 获取该部门下的所有部门名称List
     */
    @GetMapping("/mechanism/getMechanismNameChild")
    List<String> getMechanismNameChild(@RequestParam("mechanismId") String mechanismId);

    /**
     *根据传入的机构编码查找其父级机构
     * @param mechanismCode 机构code
     * @return 根据传入的机构编码查找其父级机构List
     */
    @GetMapping("/mechanism/getParentMechanism")
    List<Map<String,Object>> getParentMechanism(@RequestParam("mechanismCode") String mechanismCode);

    /**
     *第三方系统获取机构数据接口
     * @return 第三方系统获取机构数据接口String
     */
    @PostMapping("/mechanism/mechanismObtain")
    String mechanismObtain();

    /**
     *数据同步操作，并插入sys_mechanism表中
     * @return 返回数据同步信息Map
     */
    @PostMapping(value = "/mechanism/mechanismSync")
    Map<String,Object> mechanismSync();

    /**
     *数据推送操作，将sys_mechanism中的数据插入sys_mechanism_middle表，并将sys_mechanism中的标识改为1
     * @return 返回数据推送信息Map
     */
    @PostMapping(value = "/mechanism/mechanismPush")
    Map<String,Object> mechanismPush();

    /**
     * 通过appCode查询该应用下的所有机构
     * @param appCode
     * @return
     */
    @GetMapping(value ="/mechanism/getMechanismList")
    List<Map<String, Object>> getMechanismList(@RequestParam("appCode") String appCode);
}
