package com.zdww.agro.manager.sync;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysParameterType;
import com.zdww.agro.manager.model.SysRole;
import com.zdww.agro.manager.service.DataSyncService;
import com.zdww.agro.manager.service.SysRoleAcctRelService;
import com.zdww.agro.manager.service.SysRoleService;
import com.zdww.agro.manager.utils.TimeHelper;
import com.zdww.agro.manager.utils.UUIDTool;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据资源管理 - 系统管理 - 角色管理
 *
 * @author fqc
 * @date 2021/8/4 17:03
 */

@RestController
@RequestMapping("/role")
public class SysRoleSyncController {
    private Logger logger = LoggerFactory.getLogger(SysRoleSyncController.class);

    @Resource(name = "sysRoleServiceImpl")
    private SysRoleService sysRoleService;

    @Resource(name = "sysRoleAcctRelServiceImpl")
    private SysRoleAcctRelService sysRoleAcctRelService;

    @Resource(name = "dataSyncService")
    private DataSyncService dataSyncService;


    /**********************************************第三方接口*******************************************/
    /**
     * 批量增加或更改角色信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/batchInsertOrUpdateRole")
    @ApiOperation("批量增加或更改角色信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map"),
    })
    public Map<String,Object> batchInsertOrUpdateRole(@RequestBody JSONObject paramsMap){
        Map<String,Object> sysMap = new HashMap<>();
        try {
            String appCode = paramsMap.getString("appCode");
            String createDate = paramsMap.getString("createDate");
            List<Map<String,Object>> parameterTypeList = (List<Map<String, Object>>) paramsMap.get("dataList");
            for (int i = 0;i < parameterTypeList.size();i++){
                Map<String,Object> map = parameterTypeList.get(i);
                String roleId = map.get("roleId") == null ? "":map.get("roleId").toString();
                String roleName = map.get("roleName") == null ? "":map.get("roleName").toString();
                String roleDesc = map.get("roleDesc") == null ? "":map.get("roleDesc").toString();
                if(StringUtils.isEmpty(roleId)){
                    sysMap.put("code","0");
                    sysMap.put("msg","角色id不能为空");
                    return sysMap;
                }
                if(StringUtils.isEmpty(roleName)){
                    sysMap.put("code","0");
                    sysMap.put("msg","角色名称不能为空");
                    return sysMap;
                }

                Map<String, Object> paraMap = new HashMap<>();
                paraMap.put("appCode",appCode);
                paraMap.put("createTime",createDate);
                paraMap.put("roleId", UUIDTool.getUUID());
                paraMap.put("initRoleId",roleId);
                paraMap.put("roleName",roleName);
                paraMap.put("roleDesc",roleDesc);
                paraMap.put("roleState","1");
                paraMap.put("role","ADMIN");

                Map<String,Object> temp = sysRoleService.getRoleOneSyncList(appCode, roleId);
                if(temp != null){
                    sysRoleService.syncEditRole(paraMap);
                    sysMap.put("code","1");
                    sysMap.put("msg","编辑角色成功");
                }else{
                    sysRoleService.syncAddRole(paraMap);
                    sysMap.put("code","1");
                    sysMap.put("msg","新增角色成功");
                }
            }
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增或编辑角色失败");
            logger.error("新增角色异常：" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 查询角色表数据
     * @param appCode 应用编码
     * @param createDate 创建日期
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getRoleSyncList")
    @ApiOperation("查询角色表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "createDate", value = "createDate", required = true, paramType = "String")
    })
    public List<Map<String,Object>> getRoleSyncList(String appCode,String createDate) throws Exception {
        List<Map<String,Object>> RoleSyncList = null;
        try {
            RoleSyncList = sysRoleService.getRoleSyncList(appCode,createDate);
        } catch (Exception e) {
            logger.error("查询角色表数据异常" + e.getMessage());
        }
        return RoleSyncList;
    }

    /**
     * 查询单个角色数据
     * @param appCode 应用编码
     * @param roleName 角色名称
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getRoleOneSyncList")
    @ApiOperation("查询单个角色数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "roleName", value = "roleName", required = true, paramType = "string")
    })
    public Map<String,Object> getRoleOneSyncList(String appCode,String roleName) throws Exception {
        Map<String,Object> RoleOneSyncMap = null;
        try {
            RoleOneSyncMap = sysRoleService.getRoleOneSyncList(appCode,roleName);
        } catch (Exception e) {
            logger.error("查询角色表数据异常" + e.getMessage());
        }
        return RoleOneSyncMap;
    }

    /**
     * 角色授权
     * @param appCode
     * @param createDate
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/getAuthorization")
    @ApiOperation("查询角色授权")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "createDate", value = "createDate", required = true, paramType = "string")
    })
    public List<Map<String,Object>> getAuthorization(String appCode,String createDate) throws Exception {
        List<Map<String,Object>> authorizationList = null;
        try {
            authorizationList = sysRoleService.getAuthorization(appCode,createDate);
        } catch (Exception e) {
            logger.error("查询角色授权异常" + e.getMessage());
        }
        return authorizationList;
    }

    /**
     * 新增角色信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/insertSyncRole")
    @ApiOperation("新增角色信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map")
    })
    public Map<String,Object> insertSyncRole(@RequestBody JSONObject paramsMap) throws Exception {
        Map<String,Object> sysMap = new HashMap<>();
        try {
            String roleId = paramsMap.getString("roleId");
            String roleName = paramsMap.getString("roleName");
            String roleDescription = paramsMap.getString("roleDesc");
            String appCode = paramsMap.getString("appCode");
            SysRole SysRoleEntity = new SysRole();
            SysRoleEntity.setRoleId(roleId);
            SysRoleEntity.setRoleName(roleName);
            SysRoleEntity.setRoleDescription(roleDescription);
            SysRoleEntity.setRoleState("1");
            int totalCount = sysRoleService.roleCount();
            totalCount = totalCount + 1;
            if(totalCount < 10){
                SysRoleEntity.setRoleCode("ROLE"+"00"+totalCount);
            }else if(totalCount > 9 && totalCount < 100){
                SysRoleEntity.setRoleCode("ROLE"+"0"+totalCount);
            }else if(totalCount > 99){
                SysRoleEntity.setRoleCode("ROLE"+totalCount);
            }
            SysRoleEntity.setAppCode(appCode);
            SysRoleEntity.setCreateTime(TimeHelper.getCurrentTime());
            sysRoleService.addRole(SysRoleEntity);
            sysMap.put("code","1");
            sysMap.put("msg","新增角色成功");
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增角色失败");
            logger.error("新增角色异常：" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 编辑角色信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/updateSyncRole")
    @ApiOperation("编辑角色信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map")
    })
    public Map<String,Object> updateSyncRole(@RequestBody JSONObject paramsMap) throws Exception {
        Map<String,Object> sysMap = new HashMap<>();
        try {
            String roleId = paramsMap.getString("roleId");
            String roleName = paramsMap.getString("roleName");
            String roleDescription = paramsMap.getString("roleDesc");
            String appCode = paramsMap.getString("appCode");
            String roleCode = paramsMap.getString("roleCode");
            SysRole SysRoleEntity = new SysRole();
            SysRoleEntity.setRoleId(roleId);
            SysRoleEntity.setRoleName(roleName);
            SysRoleEntity.setRoleDescription(roleDescription);
            SysRoleEntity.setRoleCode(roleCode);
            SysRoleEntity.setAppCode(appCode);
            SysRoleEntity.setCreateTime(TimeHelper.getCurrentTime());
            sysRoleService.editRole(SysRoleEntity);
            sysMap.put("code","1");
            sysMap.put("msg","编辑角色成功");
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","编辑角色失败");
            logger.error("编辑角色异常：" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 删除角色信息
     *
     * @param roleId
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/deleteSyncRole")
    @ApiOperation("删除角色信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "roleId", value = "roleId", required = true, paramType = "List<String>")
    })
    public Map<String,Object> deleteSyncRole(@RequestParam(value = "roleId") String roleId)  {
        Map<String, Object> result = new HashMap<>(16);
        try {
                    int flag = sysRoleService.findRole(roleId);
                    if(flag > 0){
                        result.put("code","0");
                        result.put("msg",  "该角色已授权应用无法删除！");
                    }else{
                        sysRoleService.deleteRole(roleId);
                        result.put("code","1");
                        result.put("msg",  "删除角色成功！");
                    }
        } catch (Exception e) {
            logger.error("删除角色异常：" + e.getMessage());
        }
        return result;
    }

    @GetMapping("/saves")
    public Map<String,Object> saves(){
        List<Map<String,Object>> dataList = new ArrayList<>();
        Map<String,Object> dataMap = new HashMap<>();
        String appCode = "AM1424667320286056449";
        String createDate = "2022-10-27";
        dataMap.put("appCode",appCode);
        dataMap.put("createDate",createDate);
        for(int i=0;i<6;i++){
            Map<String,Object> map = new HashMap<>();
            map.put("roleId", "01"+i);
            map.put("roleName","角色"+i);
            map.put("roleDesc","miaoshu");
            map.put("createDate",TimeHelper.getCurrentTime());
            dataList.add(map);
        }

        dataMap.put("dataList",dataList);
        JSONObject jsonObject = new JSONObject(dataMap);

        return batchInsertOrUpdateRole(jsonObject);
    }
}
