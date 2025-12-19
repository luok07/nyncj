package com.zdww.agro.manager.sync;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.service.SysAreaManageService;
import com.zdww.agro.manager.utils.UUIDTool;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**  系统管理-区划管理
 * @author fqc
 * @date 2021/8/4 17:03
 */
@RestController
@RequestMapping("/area")
public class SysAreaManageSyncController {

    private Logger logger = LoggerFactory.getLogger(SysAreaManageSyncController.class);

    @Autowired
    private SysAreaManageService sysAreaManageService;


    /*****************************************************外部接口-start***************************************************************/
    /**
     * 批量增加或更改区划信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/batchInsertOrUpdateArea")
    @ApiOperation("批量增加或更改区划信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map"),
    })
    public Map<String,Object> batchInsertOrUpdateArea(@RequestBody JSONObject paramsMap) throws Exception {
        Map<String,Object> sysMap = new HashMap<>();
        try {
            String appCode = paramsMap.getString("appCode");
            String createTime = paramsMap.getString("createDate");
            List<Map<String,Object>> areaManageList = (List<Map<String, Object>>) paramsMap.get("dataList");
            for (int i = 0;i < areaManageList.size();i++){
                Map<String,Object> map = areaManageList.get(i);
                String area_id = map.get("areaId") == null ? "" : map.get("areaId").toString() ;
                String area_code = map.get("areaCode") == null ? "" : map.get("areaCode").toString();
                String areaCode = map.get("areaCode") == null ? "" : map.get("areaCode").toString();
                String parent_area_code = map.get("parentAreaCode") == null ? "" : map.get("parentAreaCode").toString();
                String area_name = map.get("areaName") == null ? "" : map.get("areaName").toString();
                String grade = map.get("grade") == null ? "" : map.get("grade").toString();
                if(StringUtils.isEmpty(area_id)){
                    sysMap.put("code","0");
                    sysMap.put("msg","地区区划id不能为空");
                    return sysMap;
                }
                if(StringUtils.isEmpty(area_code)){
                    sysMap.put("code","0");
                    sysMap.put("msg","地区区划编码不能为空");
                    return sysMap;
                }
                if(StringUtils.isEmpty(area_name)){
                    sysMap.put("code","0");
                    sysMap.put("msg","地区区划名称不能为空");
                    return sysMap;
                }
                Map<String,Object> paraMap = new HashMap<>();
                paraMap.put("area_id", UUIDTool.getUUID());
                paraMap.put("init_area_id",area_id);
                paraMap.put("area_code",area_code);
                paraMap.put("parent_area_code",parent_area_code);
                paraMap.put("area_name",area_name);
                paraMap.put("area_level",grade);
                paraMap.put("app_code",appCode);
                paraMap.put("create_time",createTime);
                Map<String,Object> temp = sysAreaManageService.getSyncAreaOne(appCode,areaCode);
                if(!CollectionUtils.isEmpty(temp)){
                    sysAreaManageService.updateSyncArea(paraMap);
                    sysMap.put("code","1");
                    sysMap.put("msg","编辑地区成功");
                }else{
                    sysAreaManageService.insertData(paraMap);
                    sysMap.put("code","1");
                    sysMap.put("msg","新增地区成功");
                }
            }
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增或编辑地区失败");
            logger.error("新增地区信息异常：" + e.getMessage());
        }
        return sysMap;
    }


    @GetMapping("/getSyncAreaList")
    @ApiOperation("外部应用通过应用编码获取该应用所有地区信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "createDate", value = "createDate", required = true, paramType = "string")
    })
    public List<Map<String,Object>> getSyncAreaList(String appCode,String createDate) {
        List<Map<String, Object>> retList = null;
        try {
            retList = sysAreaManageService.getSyncAreaList(appCode,createDate);
        } catch (Exception e) {
            logger.error("外部应用通过应用编码获取该应用所有地区信息：" + e.getMessage());
        }
        return retList;

    }

    @GetMapping("/getSyncAreaOne")
    @ApiOperation("外部应用通过应用编码与地区编码获取地区信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "areaCode", value = "areaCode", required = true, paramType = "string")
    })
    public Map<String,Object> getSyncAreaOne(String appCode,String areaCode) {
        Map<String, Object> retMap = null;
        try {
            retMap = sysAreaManageService.getSyncAreaOne(appCode,areaCode);
        } catch (Exception e) {
            logger.error("外部应用通过应用编码与地区编码获取地区信息异常：" + e.getMessage());
        }
        return retMap;

    }

    @PostMapping("/insertSyncArea")
    @ApiOperation("外部应用插入地区信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "JSONObject"),
    })
    public Map<String,Object> insertSyncArea(@RequestBody JSONObject paramsMap) {
        Map<String, Object> retMap = new HashMap<>();
        try {
            String area_id = paramsMap.getString("areaId");
            String app_code = paramsMap.getString("appCode");
            String area_code = paramsMap.getString("areaCode");
            String parent_area_code = paramsMap.getString("parentAreaCode");
            String area_name = paramsMap.getString("areaName");
            String grade = paramsMap.getString("grade");
            String province_code = null;
            String province_name = null;
            String city_code = null;
            String city_name = null;
            String county_code = null;
            String county_name = null;
            String town_code = null;
            String town_name = null;
            if(grade.equals("2")){
                province_code = parent_area_code;
                province_name = "江苏省";
            }else if(grade.equals("3")){
                province_code = "320000000000";
                province_name = "江苏省";
                city_code = parent_area_code;
                Map<String, Object> dataMap = sysAreaManageService.getByCode(parent_area_code);
                if(!CollectionUtils.isEmpty(dataMap)){
                    city_name = dataMap.get("name").toString();
                }
                county_code = area_code;
                county_name = area_name;
            }else if(grade.equals("4")){
                province_code = "320000000000";
                province_name = "江苏省";
                city_code = area_code.substring(0,4) + "00000000";
                Map<String, Object> dataMap = sysAreaManageService.getByCode(city_code);
                if(!CollectionUtils.isEmpty(dataMap)){
                    city_name = dataMap.get("name").toString();
                }
                county_code = area_code.substring(0,6) + "000000";
                Map<String, Object> dataMap1 = sysAreaManageService.getByCode(county_code);
                if(!CollectionUtils.isEmpty(dataMap1)){
                    county_name = dataMap1.get("name").toString();
                }

                town_code = area_code;
                town_name = area_name;
            }else{
                province_code = "320000000000";
                province_name = "江苏省";
                city_code = area_code.substring(0,4) + "00000000";
                Map<String, Object> dataMap = sysAreaManageService.getByCode(city_code);
                if(!CollectionUtils.isEmpty(dataMap)){
                    city_name = dataMap.get("name").toString();
                }

                county_code = area_code.substring(0,6) + "000000";
                Map<String, Object> dataMap1 = sysAreaManageService.getByCode(county_code);
                if(!CollectionUtils.isEmpty(dataMap1)){
                    county_name = dataMap1.get("name").toString();
                }

                town_code = area_code.substring(0,9) + "000";
                Map<String, Object> dataMap2 = sysAreaManageService.getByCode(town_code);
                if(!CollectionUtils.isEmpty(dataMap2)){
                    town_name = dataMap2.get("name").toString();
                }
            }
            Map<String,Object> map = new HashMap<>();
            map.put("area_id",area_id);
            map.put("area_code",area_code);
            map.put("parent_area_code",parent_area_code);
            map.put("area_name",area_name);
            map.put("province_code",province_code);
            map.put("province_name",province_name);
            map.put("city_code",city_code);
            map.put("city_name",city_name);
            map.put("county_code",county_code);
            map.put("county_name",county_name);
            map.put("town_code",town_code);
            map.put("town_name",town_name);
            map.put("app_code",app_code);
            sysAreaManageService.insertData(map);
            retMap.put("code",1);
            retMap.put("msg","保存成功");
        } catch (Exception e) {
            retMap.put("code",0);
            retMap.put("msg","保存失败");
            logger.error("外部应用插入地区信息异常：" + e.getMessage());
        }
        return retMap;
    }

    @PostMapping("/updateSyncArea")
    @ApiOperation("外部应用更新地区信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "JSONObject"),
    })
    public Map<String,Object> updateSyncArea(@RequestBody JSONObject paramsMap) {
        Map<String, Object> retMap = new HashMap<>();
        try{
            String area_id = paramsMap.getString("areaId");
            String app_code = paramsMap.getString("appCode");
            String area_code = paramsMap.getString("areaCode");
            String parent_area_code = paramsMap.getString("parentAreaCode");
            String area_name = paramsMap.getString("areaName");
            Map<String,Object> map = new HashMap<>();
            map.put("area_id",area_id);
            map.put("area_code",area_code);
            map.put("parent_area_code",parent_area_code);
            map.put("area_name",area_name);
            map.put("app_code",app_code);
            sysAreaManageService.updateSyncArea(map);
            retMap.put("code",1);
            retMap.put("msg","更新成功");
        }catch (Exception e){
            retMap.put("code",0);
            retMap.put("msg","更新失败");
            logger.error("外部应用更新地区信息异常：" + e.getMessage());
        }
        return retMap;
    }

    @PostMapping("/deleteSyncArea")
    @ApiOperation("外部应用删除地区信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "String"),
    })
    public Map<String,Object> deleteSyncArea(@RequestParam("areaId") String areaId) {
        Map<String, Object> resMap = new HashMap<>(16);
        Integer count =null;
        try {
            String areaCode = sysAreaManageService.findByAreaId(areaId);
            if(areaCode != null){
                count = sysAreaManageService.findByAreaCode(areaCode);
                if(count == 0){
                    sysAreaManageService.deleteArea(areaId);
                    resMap.put("code" , 1);
                    resMap.put("msg" , "删除成功");
                }else{
                    resMap.put("code" , 0);
                    resMap.put("msg" , "请先删除子地区！");
                }
            }else{
                sysAreaManageService.deleteArea(areaId);
                resMap.put("code" , 1);
                resMap.put("msg" , "删除成功");
            }
        } catch (Exception e) {
            logger.error("外部应用删除地区信息异常：" + e.getMessage());
        }
        return resMap;
    }
}
