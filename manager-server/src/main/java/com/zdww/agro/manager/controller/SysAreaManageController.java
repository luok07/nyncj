package com.zdww.agro.manager.controller;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysAreaEntity;
import com.zdww.agro.manager.model.SysAreaHistoryEntity;
import com.zdww.agro.manager.model.SysMechanismEntity;
import com.zdww.agro.manager.service.NoticeService;
import com.zdww.agro.manager.service.SysAreaManageService;
import com.zdww.agro.manager.utils.UUIDTool;
import com.zdww.agro.utils.TimeHelper;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.sql.Time;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**  系统管理-区划管理
 * @author mashengxuan
 */
@RestController
@RequestMapping("/area")
public class SysAreaManageController {

    private Logger logger = LoggerFactory.getLogger(SysAreaManageController.class);

    @Autowired
    private SysAreaManageService sysAreaManageService;
    @Autowired
    private NoticeService noticeService;

    @GetMapping("/insertAreaData")
    @ApiOperation("insertAreaData")
    public void insertAreaData() throws Exception {
        try {
            int count = sysAreaManageService.countTotal();
            for(int i=1;i<=count;i++){
                Map<String, Object> sysAreaEntity = sysAreaManageService.getOneArea(i);
                logger.info("+++++++++++++++sysAreaEntity+++++++++++++++"+sysAreaEntity.toString());
                String area_id = UUIDTool.getUUID();
                String area_code = sysAreaEntity.get("code").toString();
                String parent_area_code = sysAreaEntity.get("pcode").toString();
                String area_name = sysAreaEntity.get("name").toString();
                String grade = sysAreaEntity.get("grade").toString();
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
                sysAreaManageService.insertData(map);
                logger.info("++++++++++++++++++++++++++++++"+i);
            }
        } catch (Exception e) {
            logger.error("获取行政区异常：" + e.getMessage());
        }

    }

    /**
     * 获取多个行政区划信息
     * @return
     * @throws Exception
     */
    @GetMapping("/getAreaList")
    @ApiOperation("获取多个行政区划信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "parentAreaCode", value = "parentAreaCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "areaCode", value = "areaCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "state", value = "state", required = true, paramType = "string"),
    })
    public List<Map<String, Object>> getAreaList(@RequestParam(value = "parentAreaCode") String parentAreaCode,@RequestParam(value = "areaCode") String areaCode,@RequestParam(value = "state") String state) throws Exception {
        List<Map<String, Object>> areaList = new ArrayList<>();
        try {
            areaList = sysAreaManageService.getAreaList(parentAreaCode,areaCode,state);
        } catch (Exception e) {
            logger.error("获取行政区异常：" + e.getMessage());
        }
        return areaList;
    }
    /**
     * 加载地区树信息,获取下级
     * @return
     * @throws Exception
     */
    @GetMapping("/getAreaTree")
    @ApiOperation("加载地区树信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "parentAreaCode", value = "parentAreaCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string")
    })
    public List<Map<String, Object>> getAreaTree(@RequestParam(value = "parentAreaCode") String parentAreaCode,@RequestParam(value = "appCode") String appCode) throws Exception {
        List<Map<String, Object>> areaTree = new ArrayList<>();
        try {
            areaTree = sysAreaManageService.getAreaTree(parentAreaCode,appCode);
            for (Map<String, Object> map: areaTree) {
                if(map.containsKey("areaLevel")){
                    map.put("regionLevel",map.get("areaLevel"));
                }
                if(!"5".equals(map.get("regionLevel"))){
                    map.put("children", new ArrayList<>());
                    map.put("loading", false);
                } else {
                    map.put("isLeaf", true);
                }
            }
        } catch (Exception e) {
            logger.error("获取行政区划树异常：" + e.getMessage());
        }
        return areaTree;
    }

    @GetMapping("/getAppOfArea")
    @ApiOperation("获取地区中所有应用")
    public List<Map<String,Object>> getAppOfArea(){
        List<Map<String,Object>> retList = null;
        try{
            retList = sysAreaManageService.getAppOfArea();
            for(Map map : retList){
                Map<String,Object> area = sysAreaManageService.getRootNode(map.get("areaCode").toString(),"00010");
                Map<String,Object> dataMap = new HashMap<>();
                dataMap.put("areaId",area.get("area_id"));
                dataMap.put("areaCode",area.get("area_code"));
                dataMap.put("parentAreaCode",area.get("parent_area_code"));
                dataMap.put("areaName",area.get("area_name"));
                dataMap.put("appCode",map.get("areaCode"));
                dataMap.put("appName",map.get("areaName"));
                dataMap.put("children",new ArrayList<>());
                dataMap.put("loading",false);

                List<Map<String,Object>> newList = new ArrayList<>();
                newList.add(dataMap);
                map.put("children",newList);
                map.put("parentAreaCode","");
                map.put("loading",false);

            }
        }catch (Exception e){
            logger.error("获取地区中所有应用异常" + e.getMessage());
        }
        return retList;
    }
    @GetMapping("/syncLoadArea")
    @ApiOperation("异步加载地区信息")
    public List<Map<String,Object>> loadRootArea(String appCode,String parentAreaCode,String isRoot){
        List<Map<String,Object>> retList = new ArrayList<>();
        try{
            if("true".equals(isRoot)){
                parentAreaCode = "00010";
            }
            List<Map<String,Object>> areaTree = sysAreaManageService.getAreaTree(parentAreaCode,appCode);
            for(Map area:areaTree){
                List<Map<String,Object>> childList = sysAreaManageService.getAreaTree(area.get("areaCode").toString(),appCode);
                Map<String,Object> dataMap = new HashMap<>();
                dataMap.put("areaId",area.get("areaId"));
                dataMap.put("id",area.get("areaCode"));
                dataMap.put("parentId",area.get("parentAreaCode"));
                dataMap.put("value",area.get("areaId"));
                dataMap.put("title",area.get("areaName"));
                dataMap.put("appCode",appCode);
                if(!CollectionUtils.isEmpty(childList)){
                    dataMap.put("isLeaf",false);
                    dataMap.put("children",new ArrayList<>());
                }else{
                    dataMap.put("isLeaf",true);
                }

                retList.add(dataMap);
            }

        }catch (Exception e){
            logger.error("异步加载地区信息异常" + e.getMessage());
        }
        return retList;
    }

    @GetMapping("/loadRootArea")
    @ApiOperation("获取某应用的地区根节点")
    public List<Map<String,Object>> syncLoadArea(String appCode){
        List<Map<String,Object>> retList = null;
        try{
            retList = sysAreaManageService.getRootArea(appCode);
            for(Map map : retList){
                map.put("isLeaf",false);
                map.put("children",new ArrayList<>());
            }
        }catch (Exception e){
            logger.error("获取某应用的地区根节点异常" + e.getMessage());
        }
        return retList;
    }

    @PostMapping("/getPartAreaTree")
    @ApiOperation("getPartAreaTree")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "reqMap", value = "reqMap", required = true, paramType = "string")
    })
    public Map<String, Object> getPartAreaTree(@RequestBody Map<String,Object> reqMap) throws Exception {
        Map<String, Object> retMap = new HashMap<>();
        String areaCode = reqMap.get("areaCode").toString();
        String areaId = reqMap.get("areaId").toString();
        String regionLevel = reqMap.get("regionLevel").toString();
        boolean isHistory = (boolean)reqMap.get("isHistory");
        String appCode = reqMap.get("appCode").toString();
        String version = reqMap.get("version").toString();
        String recordYear = reqMap.get("recordYear").toString();
        try {
            Map<String, Object> parentArea = null;
            Map<String, Object> nowArea = null;
            if(isHistory){
                nowArea = sysAreaManageService.getOneHistoryArea(areaId,appCode,version,recordYear);
            }else{
                nowArea = sysAreaManageService.getAreaInfoByAreaId(areaId,"");
            }
            if("5".equals(regionLevel)){
                //通过它的父级编码查询父级下的所有地区
                List<Map<String, Object>> childrenList = sysAreaManageService.getAreaTree(areaCode.substring(0,9)+"000","");
                List<Map<String, Object>> newChildrenList = new ArrayList<>();
                for(Map map : childrenList){
                    if(nowArea.get("areaId").equals(map.get("areaId"))){
                        newChildrenList.add(nowArea);
                    }else{
                        newChildrenList.add(map);
                    }
                }
                //查询父级地区信息，并展开
                Map<String, Object> presentArea = sysAreaManageService.getAreaByAreaCode(areaCode.substring(0,9)+"000");
                presentArea.put("expand",true);
                presentArea.put("children",newChildrenList);
                //查询父级的父级下的所有地区，并展开
                List<Map<String, Object>> newParentList = new ArrayList<>();
                List<Map<String, Object>> parentList = sysAreaManageService.getAreaTree(areaCode.substring(0,6)+"000000","");
                for(Map map : parentList){
                    map.put("children",new ArrayList<>());
                    map.put("loading", false);
                    if(presentArea.get("areaCode").equals(map.get("areaCode"))){
                        newParentList.add(presentArea);
                    }else{
                        newParentList.add(map);
                    }
                }
                parentArea = sysAreaManageService.getAreaByAreaCode(areaCode.substring(0,6)+"000000");
                parentArea.put("expand",true);
                parentArea.put("children",newParentList);
            }else if("4".equals(regionLevel)){
                //通过它的父级编码查询父级下的所有地区
                List<Map<String, Object>> childrenList = sysAreaManageService.getAreaTree(areaCode.substring(0,6)+"000000","");
                List<Map<String, Object>> newChildrenList = new ArrayList<>();
                for(Map map : childrenList){
                    map.put("children",new ArrayList<>());
                    map.put("loading", false);
                    if(nowArea.get("areaId").equals(map.get("areaId"))){
                        newChildrenList.add(nowArea);
                    }else{
                        newChildrenList.add(map);
                    }
                }
                //查询父级地区信息，并展开
                parentArea = sysAreaManageService.getAreaByAreaCode(areaCode.substring(0,6)+"000000");
                parentArea.put("expand",true);
                parentArea.put("children",newChildrenList);
            }else if("3".equals(regionLevel)){
                //通过它的父级编码查询父级下的所有地区
                List<Map<String, Object>> childrenList = sysAreaManageService.getAreaTree(areaCode.substring(0,4)+"00","");
                List<Map<String, Object>> newChildrenList = new ArrayList<>();
                for(Map map : childrenList){
                    map.put("children",new ArrayList<>());
                    map.put("loading", false);
                    if(nowArea.get("areaId").equals(map.get("areaId"))){
                        newChildrenList.add(nowArea);
                    }else{
                        newChildrenList.add(map);
                    }
                }
                //查询父级地区信息，并展开
                parentArea = sysAreaManageService.getAreaByAreaCode(areaCode.substring(0,4)+"00");
                parentArea.put("expand",true);
                parentArea.put("children",newChildrenList);
            }
            retMap = getHistoryVersion(areaId);
            retMap.put("data",parentArea);

            if(isHistory){
                retMap.put("areaId",nowArea.get("historyId"));
                retMap.put("defaultValue",nowArea.get("name").toString() + "-" + nowArea.get("recordYear").toString() + "-" + nowArea.get("version").toString());
            }else{
                retMap.put("areaId",nowArea.get("areaId"));
                retMap.put("defaultValue",1);
            }

        } catch (Exception e) {
            logger.error("获取行政区划树异常：" + e.getMessage());
        }
        return retMap;
    }
    /**  通过areaId或areaCode查询地区信息
     * @param areaId
     * @return
     * @throws Exception
     */
    @GetMapping("/getAreaOne")
    @ApiOperation("通过areaId或areaCode查询地区信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "areaId", value = "areaId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "areaCode", value = "areaCode", required = true, paramType = "string")
    })
    public Map<String, Object> getAreaInfoByAreaId(@RequestParam("areaId") String areaId,@RequestParam("areaCode") String areaCode) throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        try {
            Map<String, Object> AreaEntity = sysAreaManageService.getAreaInfoByAreaId(areaId,areaCode);
            if (AreaEntity != null) {
                resMap.put("data", AreaEntity);
                resMap.put("msg", "获取成功");
            } else {
                resMap.put("msg", "获取失败");
            }
        } catch (Exception e) {
            logger.error("查询单个地区信息异常：" + e.getMessage());
        }
        return resMap;
    }

    @GetMapping("/getHistoryArea")
    @ApiOperation("getHistoryArea")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "historyId", value = "historyId", required = true, paramType = "string")
    })
    public Map<String, Object> getHistoryArea(@RequestParam("historyId") String historyId) throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        try {
            Map<String, Object> AreaEntity = sysAreaManageService.getHistoryArea(historyId);
            if (AreaEntity != null) {
                resMap.put("data", AreaEntity);
                resMap.put("msg", "获取成功");
            } else {
                resMap.put("msg", "获取失败");
            }
        } catch (Exception e) {
            logger.error("查询历史版本信息异常：" + e.getMessage());
        }
        return resMap;
    }
    @GetMapping("/getHistoryVersion")
    @ApiOperation("getHistoryVersion")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "areaId", value = "areaId", required = true, paramType = "string")
    })
    public Map<String, Object> getHistoryVersion(@RequestParam("areaId") String areaId) throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        try {
            List<Map<String, Object>> historyList = sysAreaManageService.getHistoryById(areaId);
            List<Map<String, Object>> rowList = new ArrayList<>();
            Map<String, Object> map = new HashMap<>();
            map.put("label","最新标准版");
            map.put("value",1);
            rowList.add(map);
            for(Map historyMap : historyList){
                Map<String, Object> colMap = new HashMap<>();
                colMap.put("label",historyMap.get("name").toString() + "-" + historyMap.get("record_year").toString() + "-" + historyMap.get("version").toString());
                colMap.put("value",historyMap.get("app_code").toString() + "-" + historyMap.get("record_year").toString() + "-" + historyMap.get("version").toString());
                rowList.add(colMap);
            }
            resMap.put("row",rowList);
        } catch (Exception e) {
            logger.error("查询该地区历史版本异常：" + e.getMessage());
        }
        return resMap;
    }
    /**  添加新地区
     * @param areaEntity
     * @return
     * @throws Exception
     */
    @PostMapping("/insertArea")
    @ApiOperation("添加新地区")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "areaEntity", value = "areaEntity", required = true, paramType = "areaEntity")
    })
    public SysAreaEntity insertArea(@RequestBody SysAreaEntity areaEntity) throws Exception {
        try {
            if (areaEntity != null) {
                areaEntity.setAreaId(UUIDTool.getUUID());
                //areaEntity.setInitAreaId(areaEntity.getAreaId());
                areaEntity.setState("1");
                areaEntity.setOperateState("1");
                //areaEntity.setCreateTime(TimeHelper.getCurrentTime());
                sysAreaManageService.insertArea(areaEntity);
            }
        } catch (Exception e) {
            logger.error("新增地区信息异常：" + e.getMessage());
        }
        return areaEntity;
    }

    /** 更新地区信息
     * @param areaEntity
     * @return
     * @throws Exception
     */
    @PostMapping("/updateArea")
    @ApiOperation("更新地区信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "areaEntity", value = "areaEntity", required = true, paramType = "areaEntity")
    })
    public String updateArea(@RequestBody SysAreaEntity areaEntity) throws Exception {
        Map<String, Object> result = new HashMap<>(16);
        String msg = "";
        try {
            if (areaEntity != null) {
                //2021-11-21之前版本
//                if("1".equals(areaEntity.getOperateState())){
//                    sysAreaManageService.updateArea(areaEntity);
//                    result.put("code", 1);
//                    result.put("msg", "修改成功");
//                }else if("2".equals(areaEntity.getOperateState())){
//                    //1、如果是直接进去编辑，先修改原来地区的更新时间及操作状态
//                    Map<String, Object> AreaEntity = sysAreaManageService.getAreaInfoByAreaId(areaEntity.getAreaId(),"");
//                    areaEntity.setUpdateTime(TimeHelper.getCurrentTime());
//                    areaEntity.setOperateState("2");
//                    sysAreaManageService.updateAreaOfTimeAndState(areaEntity);
//                    //2、新插入一条编辑过的地区
//                    SysAreaEntity newAreaEntity = new SysAreaEntity();
//                    newAreaEntity.setAreaId(UUIDTool.getUUID());
//                    newAreaEntity.setAreaCode(areaEntity.getAreaCode());
//                    newAreaEntity.setParentAreaCode(areaEntity.getParentAreaCode());
//                    newAreaEntity.setAppCode(areaEntity.getAppCode());
//                    newAreaEntity.setAreaName(areaEntity.getAreaName());
//                    newAreaEntity.setAreaCancel(areaEntity.getAreaCancel());
//                    newAreaEntity.setOperateState("1");
//                    newAreaEntity.setState("1");
//                    newAreaEntity.setCreateTime(TimeHelper.getCurrentTime());
//                    sysAreaManageService.insertArea(newAreaEntity);
//                    result.put("code", 1);
//                    result.put("msg", "修改成功");
//                }
            //2021-11-21后的版本
                areaEntity.setCreateTime(TimeHelper.getCurrentTime());
                sysAreaManageService.updateArea(areaEntity);
                msg = "修改成功";

                //通知消息
                List<String> appCodeList = new ArrayList<>();
                appCodeList.add(areaEntity.getAppCode());
                List<String> paraList = new ArrayList<>();
                paraList.add("areaInfo");
                noticeService.noticeUser(appCodeList,paraList);
            }
        } catch (Exception e) {
            msg = "修改失败";
            logger.error("更新区划信息异常：" + e.getMessage());
        }
        return msg;
    }


    /**  删除地区
     * @param areaId
     * @return
     * @throws Exception
     */
    @GetMapping("/deleteArea")
    @ApiOperation("删除地区")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "areaId", value = "areaId", required = true, paramType = "string")
    })
    public Map<String, Object> deleteArea(@RequestParam("areaId") String areaId) throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        Integer count =null;
        StringBuffer msg = new StringBuffer();
        try {
            String areaCode = sysAreaManageService.findByAreaId(areaId);
            if(areaCode != null){
                count = sysAreaManageService.findByAreaCode(areaCode);
                if(count == 0){
                    sysAreaManageService.deleteArea(areaId);
                    resMap.put("msg" , "1");
                }else{
                    resMap.put("msg" , "请先删除子地区！");
                }
            }else{
                sysAreaManageService.deleteArea(areaId);
                resMap.put("msg" , "1");
            }
        } catch (Exception e) {
            logger.error("删除地区信息异常：" + e.getMessage());
        }
        return resMap;
    }

    /**
     * @author liushubo
     * @date 2022/10/17
     * @param areaCode
     * @return
     * @desc  随手拍
     */
    @GetMapping("/getAreaInfoByParentCode")
    @ApiOperation("根据父级code获取下级区划信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "areaCode", value = "areaCode", required = true, paramType = "string")
    })
    public List<SysAreaEntity> getAreaInfoByParentCode(@RequestParam String areaCode){
        return sysAreaManageService.getAreaInfoByParentCode(areaCode);
    }

}
