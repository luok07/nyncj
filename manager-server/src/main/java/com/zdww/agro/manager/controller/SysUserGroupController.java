package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.*;
import com.zdww.agro.manager.service.DataSyncService;
import com.zdww.agro.manager.service.SysUserGroupService;
import com.zdww.agro.manager.utils.TimeHelper;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@RestController
@RequestMapping("/user")
public class SysUserGroupController {
    private Logger logger = LoggerFactory.getLogger(SysUserGroupController.class);
    @Resource(name = "sysUserGroupServiceImpl")
    private SysUserGroupService sysUserGroupService;
    @Autowired
    private DataSyncService dataSyncService;

    @PostMapping(value = "/userGroup/userGroupList")
    @ApiOperation("获取用户组列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "map", value = "map", required = true, paramType = "Map<String, Object>")
    })
   public PageResult userGroupList(@RequestBody Map<String, Object> map){
        int page = 0;
        int pageSize = 0;
        String userGroupName = "";
        if(map.containsKey("page")){
            page = Integer.parseInt(map.get("page").toString());
        }
        if(map.containsKey("pageSize")){
            pageSize = Integer.parseInt(map.get("pageSize").toString());
        }
        if(map.containsKey("userGroupName")){
            userGroupName = map.get("userGroupName").toString();
        }
       PageResult pageResult = new PageResult();
       try {
           pageResult.setData(sysUserGroupService.userGroupList(userGroupName,pageSize, page * pageSize));
           List<SysUserGroupEntity> totalCount = sysUserGroupService.userGroupList(userGroupName,0, 0);
           pageResult.setTotalCount(totalCount.size());
       } catch (Exception e) {
           logger.error("分页查询用户组表数据异常" + e.getMessage());
       }
       return pageResult;
   }
    @PostMapping(value = "/userGroup/delsUserGroup",produces = "text/plain;charset=UTF-8")
    @ApiOperation("删除用户组列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "id", required = true, paramType = "String")
    })
    public String dels(@RequestParam(value = "id") String id) {
        Map<String, Object> result = new HashMap<>(16);
        StringBuilder msg = new StringBuilder();
        try {
            SysUserGroupEntity sysUserGroupEntity = sysUserGroupService.getUserGroupById(id);
            if (sysUserGroupEntity != null) {
                List<Map<String, Object>> userGroupList = sysUserGroupService.getUserGroupByCode(sysUserGroupEntity.getUserGroupCode());
                if (CollectionUtils.isEmpty(userGroupList)) {
                    sysUserGroupService.updateState(id);
                    msg.append("删除用户组成功！");
                    //同步删除
                    dataSyncService.deleteUserGroupByCode(sysUserGroupEntity.getUserGroupCode());
                } else {
                    msg.append("删除用户组失败！");
                }
            }
        }catch (Exception e) {
            logger.error("删除用户组信息异常：" + e.getMessage());
        }
        return msg.toString();
    }

    /**
     * 新增角色信息
     *
     * @param sysUserGroupEntity
     * @return
     */
    @PostMapping(value = "/userGroup/insertUserGroup")
    @ApiOperation("新增用户组信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysUserGroupEntity", value = "SysUserGroupEntity", required = true, paramType = "SysUserGroupEntity")
    })
    public SysUserGroupEntity insertUserGroup(@RequestBody SysUserGroupEntity sysUserGroupEntity) {
        Map<String,Object> paramsMap = new HashMap<>();
        try {
            sysUserGroupEntity.setId(getUUID());
            sysUserGroupEntity.setCreateTime(TimeHelper.getCurrentTime());
            sysUserGroupEntity.setUpdateTime(TimeHelper.getCurrentTime());
            sysUserGroupEntity.setDelFlag("0");
            paramsMap.put("sysUserGroupEntity",sysUserGroupEntity);
            //向管控系统同步数据
            dataSyncService.addOrUpdateUserGroup(paramsMap);
            sysUserGroupService.addUserGroup(sysUserGroupEntity);
        } catch (Exception e) {
            logger.error("新增用户组信息异常：" + e.getMessage());
        }
        return sysUserGroupEntity;
    }
    /**
     * 编辑用户组信息
     *
     * @param sysUserGroupEntity
     * @return
     */
    @PostMapping(value = "/userGroup/updateUserGroup")
    @ApiOperation("编辑用户组信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysUserGroupEntity", value = "SysUserGroupEntity", required = true, paramType = "SysUserGroupEntity")
    })
    public SysUserGroupEntity updateUserGroup(@RequestBody SysUserGroupEntity sysUserGroupEntity) {
        Map<String,Object> paramsMap = new HashMap<>();
        try {
            sysUserGroupEntity.setUpdateTime(TimeHelper.getCurrentTime());
            sysUserGroupEntity.setDelFlag("0");
            paramsMap.put("sysUserGroupEntity",sysUserGroupEntity);
            //向管控系统同步数据
            dataSyncService.addOrUpdateUserGroup(paramsMap);
            sysUserGroupService.editUserGroup(sysUserGroupEntity);

        } catch (Exception e) {
            logger.error("编辑用户组信息异常：" + e.getMessage());
        }
        return sysUserGroupEntity;
    }

    /**
     * 给用户分配用户组时查询所有用户组
     * @return
     */
    @GetMapping("/userGroup/getUserGroup")
    @ApiOperation("给用户分配用户组时查询所有用户组")
    public List<SysUserGroupEntity> getUserGroup(){
        List<SysUserGroupEntity>  userGroupEntityList = null;
        try{
            userGroupEntityList = sysUserGroupService.getUserGroup();
        }catch (Exception e){
            logger.error("查询用户组异常：" + e.getMessage());
        }
        return userGroupEntityList;
    }

    /**
     * 给用户分配用户组时查询已分配的用户组
     * @param userAcctId
     * @return
     */
    @GetMapping("/userGroup/getDistributionUserGroup")
    @ApiOperation("给用户分配用户组时查询已分配的用户组")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String")
    })
    public List<String> getDistributionUserGroup(String userAcctId){
        List<String>  userGroupCodeList = null;
        try{
            userGroupCodeList = sysUserGroupService.getDistributionUserGroup(userAcctId);
        }catch (Exception e){
            logger.error("查询已分配用户组编码异常：" + e.getMessage());
        }
        return userGroupCodeList;
    }
    /**
     * 启用用户组信息
     *
     * @param id
     * @return
     */
    @PostMapping(value = "/userGroup/startUserGroup", produces = "text/plain;charset=UTF-8")
    @ApiOperation("启用用户组信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "id", required = true, paramType = "String")
    })
    public String startUserGroup(@RequestParam(value = "id") String id) {
        StringBuilder msg = new StringBuilder();
        try {
            SysUserGroupEntity byUserGroup = sysUserGroupService.getUserGroupById(id);
            if ("0".equals(byUserGroup.getStatus())) {
                msg.append("名称为“").append(byUserGroup.getUserGroupName()).append("”的用户组已经启用！");
            } else if ("1".equals(byUserGroup.getStatus())) {
                sysUserGroupService.startUserGroup(id);
                msg.append("名称为“").append(byUserGroup.getUserGroupName()).append("”的用户组启用成功！");
            }
        } catch (Exception e) {
            logger.error("启用用户组信息异常：" + e.getMessage());
        }
        return msg.toString();
    }
    /**
     * 停用账户信息
     *
     * @param id
     * @return
     */
    @PostMapping(value = "/userGroup/stopUserGroup", produces = "text/plain;charset=UTF-8")
    @ApiOperation("停用用户组信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "id", required = true, paramType = "String")
    })
    public String stopUserGroup(@RequestParam(value = "id") String id) {
        StringBuilder msg = new StringBuilder();
        try {
            SysUserGroupEntity byUserGroup = sysUserGroupService.getUserGroupById(id);
            if ("1".equals(byUserGroup.getStatus())) {
                msg.append("名称为“").append(byUserGroup.getUserGroupName()).append("”的用户组已经停用！");
            } else if ("0".equals(byUserGroup.getStatus())) {
                sysUserGroupService.stopUserGroup(id);
                msg.append("名称为“").append(byUserGroup.getUserGroupName()).append("”的用户组停用成功！");
            }
        } catch (Exception e) {
            logger.error("停用用户组信息异常：" + e.getMessage());
        }
        return msg.toString();
    }
    /**
     * 根据用户组名称查询用户组
     * @return
     * @throws Exception
     */
    @GetMapping("/userGroup/findUserGroup")
    @ApiOperation("根据用户组名称查询用户组")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userGroupName", value = "userGroupName", required = true, paramType = "string"),
    })
    public List<SysUserGroupEntity> findUserGroup(String userGroupName) throws Exception {
        List<SysUserGroupEntity> list = null;
        try {
            list = sysUserGroupService.findUserGroup(userGroupName);
        } catch (Exception e) {
            logger.error("获取用户组异常：" + e.getMessage());
        }
        return list;
    }
}
