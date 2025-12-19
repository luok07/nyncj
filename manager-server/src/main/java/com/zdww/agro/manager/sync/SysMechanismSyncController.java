package com.zdww.agro.manager.sync;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysRole;
import com.zdww.agro.manager.service.DataSyncService;
import com.zdww.agro.manager.service.SysAccountService;
import com.zdww.agro.manager.service.SysMechanismService;
import com.zdww.agro.manager.utils.UUIDTool;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.util.*;

/**
 * 据资源管理-系统管理-机构管理
 *
 * @author fqc
 * @date 2021/8/4 17:03
 */
@RestController
@RequestMapping("/mechanism")
public class SysMechanismSyncController {
    private Logger logger = LoggerFactory.getLogger(SysMechanismSyncController.class);
    @Resource(name = "mechanismServiceImpl")
    private SysMechanismService mechanismService;

    @Resource(name = "sysAccountServiceImpl")
    private SysAccountService sysAccountService;
    @Resource(name = "dataSyncService")
    private DataSyncService dataSyncService;

    @Autowired
    static RestTemplate restTemplate = new RestTemplate();

    private HttpHeaders hs = new HttpHeaders();

    {
        hs.add("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        hs.add("X-Requested-With", "XMLHttpRequest");
        hs.add("Accept", "text/plain;charset=utf-8");
    }


    /***************************************************外部接口-start*****************************************************************/

    /**
     * 批量增加或更改机构信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/batchInsertOrUpdateMechanism")
    @ApiOperation("批量增加或更改机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map"),
    })
    public Map<String,Object> batchInsertOrUpdateMechanism(@RequestBody JSONObject paramsMap) {
        Map<String,Object> sysMap = new HashMap<>();
        try {
            String appCode = paramsMap.getString("appCode");
            String createTime = paramsMap.getString("createDate");
            List<Map<String,Object>> MechanismList = (List<Map<String, Object>>) paramsMap.get("dataList");
            for (int i = 0;i < MechanismList.size();i++){
                Map<String,Object> map = MechanismList.get(i);
                String deptId = map.get("mechanismId") == null ? null : map.get("mechanismId").toString();
                String mechanismName = map.get("mechanismName") == null ? "" : map.get("mechanismName").toString();
                String mechanismCode = map.get("mechanismCode") == null ? "" : map.get("mechanismCode").toString();
                String mechanismType = map.get("mechanismType") == null ? "" : map.get("mechanismType").toString();
                String areaCode = map.get("areaCode") == null ? "" : map.get("areaCode").toString();
                String parentMechanismCode = map.get("parentMechanismCode") == null ? "" : map.get("parentMechanismCode").toString();
                if(StringUtils.isEmpty(deptId)){
                    sysMap.put("code","0");
                    sysMap.put("msg","机构id不能为空");
                    return sysMap;
                }
                if(StringUtils.isEmpty(mechanismName)){
                    sysMap.put("code","0");
                    sysMap.put("msg","机构名称不能为空");
                    return sysMap;
                }
                if(StringUtils.isEmpty(mechanismCode)){
                    sysMap.put("code","0");
                    sysMap.put("msg","机构编码不能为空");
                    return sysMap;
                }
                Map<String, Object> paraMap = new HashMap<>();
                paraMap.put("appCode",appCode);
                paraMap.put("deptId",deptId);
                paraMap.put("mechanismId", UUIDTool.getUUID());
                paraMap.put("mechanismName",mechanismName);
                paraMap.put("mechanismCode",mechanismCode);
                paraMap.put("mechanismType",mechanismType);
                paraMap.put("areaCode",areaCode);
                paraMap.put("parentMechanismCode",parentMechanismCode);
                paraMap.put("createTime",createTime);
                Map<String,Object> temp = mechanismService.getSyncMechanismOne(appCode,mechanismCode);
                if(temp != null){
                    mechanismService.updateSyncMechanism(paraMap);
                    sysMap.put("code","1");
                    sysMap.put("msg","编辑机构成功");
                }else{
                    mechanismService.insertSyncMechanism(paraMap);
                    sysMap.put("code","1");
                    sysMap.put("msg","新增机构成功");
                }
            }
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增或编辑机构失败");
            logger.error("新增机构信息异常：" + e.getMessage());
        }
        return sysMap;
    }


    @GetMapping("/getSyncMechanismList")
    @ApiOperation("外部应用通过应用编码获取多个机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "createDate", value = "createDate", required = true, paramType = "string")

    })
    public List<Map<String, Object>> getSyncMechanismList(String appCode,String createDate) {
        List<Map<String, Object>> list = new ArrayList<>();
        try {
            list = mechanismService.getSyncMechanismList(appCode,createDate);
        } catch (Exception e) {
            logger.info("外部应用通过应用编码获取机构信息异常" + e.getMessage());
        }
        return list;
    }

    @GetMapping("/getSyncMechanismOne")
    @ApiOperation("外部应用通过应用编码获取单个机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "mechanismCode", value = "mechanismCode", required = true, paramType = "string")
    })
    public Map<String, Object> getSyncMechanismOne(String appCode,String mechanismCode) {
        Map<String, Object> retMap = new HashMap<>();
        try {
            retMap = mechanismService.getSyncMechanismOne(appCode,mechanismCode);
        } catch (Exception e) {
            logger.info("外部应用通过应用编码获取单个机构信息异常" + e.getMessage());
        }
        return retMap;
    }

    @PostMapping("/insertSyncMechanism")
    @ApiOperation("外部应用插入机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "JSONObject"),
    })
    public Map<String,Object> insertSyncMechanism(@RequestBody JSONObject paramsMap) {
        Map<String, Object> retMap = new HashMap<>();
        try {
            String appCode = paramsMap.getString("appCode");
            String mechanismId = paramsMap.getString("mechanismId");
            String mechanismName = paramsMap.getString("mechanismName");
            String mechanismCode = paramsMap.getString("mechanismCode");
            String mechanismType = paramsMap.getString("mechanismType");
            String areaCode = paramsMap.getString("areaCode");
            String parentMechanismCode = paramsMap.getString("parentMechanismCode");
            String createTime = paramsMap.getString("createTime");
            Map<String, Object> paraMap = new HashMap<>();
            paraMap.put("appCode",appCode);
            paraMap.put("mechanismId",mechanismId);
            paraMap.put("mechanismName",mechanismName);
            paraMap.put("mechanismCode",mechanismCode);
            paraMap.put("mechanismType",mechanismType);
            paraMap.put("areaCode",areaCode);
            paraMap.put("parentMechanismCode",parentMechanismCode);
            paraMap.put("createTime",createTime);
            mechanismService.insertSyncMechanism(paraMap);
            retMap.put("code",1);
            retMap.put("msg","保存成功");
        } catch (Exception e) {
            retMap.put("code",0);
            retMap.put("msg","保存失败");
            logger.error("外部应用插入机构信息异常：" + e.getMessage());
        }
        return retMap;
    }

    @PostMapping("/updateSyncMechanism")
    @ApiOperation("外部应用更新机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "JSONObject"),
    })
    public Map<String,Object> updateSyncMechanism(@RequestBody JSONObject paramsMap) {
        Map<String, Object> retMap = new HashMap<>();
        try {
            String appCode = paramsMap.getString("appCode");
            String mechanismId = paramsMap.getString("mechanismId");
            String mechanismName = paramsMap.getString("mechanismName");
            String mechanismCode = paramsMap.getString("mechanismCode");
            String mechanismType = paramsMap.getString("mechanismType");
            String areaCode = paramsMap.getString("areaCode");
            String parentMechanismCode = paramsMap.getString("parentMechanismCode");
            String createTime = paramsMap.getString("createTime");
            Map<String, Object> paraMap = new HashMap<>();
            paraMap.put("appCode",appCode);
            paraMap.put("mechanismId",mechanismId);
            paraMap.put("mechanismName",mechanismName);
            paraMap.put("mechanismCode",mechanismCode);
            paraMap.put("mechanismType",mechanismType);
            paraMap.put("areaCode",areaCode);
            paraMap.put("parentMechanismCode",parentMechanismCode);
            paraMap.put("createTime",createTime);
            mechanismService.updateSyncMechanism(paraMap);
            retMap.put("code",1);
            retMap.put("msg","更新成功");
        } catch (Exception e) {
            retMap.put("code",0);
            retMap.put("msg","更新失败");
            logger.error("外部应用更新机构信息异常：" + e.getMessage());
        }
        return retMap;
    }

    @PostMapping("/deleteSyncMechanism")
    @ApiOperation("外部应用删除机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "mechanismId", value = "mechanismId", required = true, paramType = "String"),
    })
    public Map<String,Object> deleteSyncMechanism(String mechanismId) {
        Map<String, Object> retMap = new HashMap<>();
        try {
            mechanismService.deleteMechanism(mechanismId);
            retMap.put("code",1);
            retMap.put("msg","删除成功");
        } catch (Exception e) {
            retMap.put("code",0);
            retMap.put("msg","删除失败");
            logger.error("外部应用删除机构信息异常：" + e.getMessage());
        }
        return retMap;
    }

    @GetMapping("/mechanism/saves")
    public Map<String,Object> saves(){
        Map<String,Object> dataMap = new HashMap<>();
        List<Map<String,Object>> dataList = new ArrayList<>();
        String appCode = "AM1424667320286056449";
        String createDate = "2022-11-18";
        dataMap.put("appCode",appCode);
        dataMap.put("createDate",createDate);

        Map<String,Object> map1 = new HashMap<>();
        map1.put("mechanismId", "1");
        map1.put("mechanismName","机构1");
        map1.put("mechanismCode","code1");
        dataList.add(map1);


        dataMap.put("dataList",dataList);
        JSONObject jsonObject = new JSONObject(dataMap);

        return batchInsertOrUpdateMechanism(jsonObject);
    }
}
