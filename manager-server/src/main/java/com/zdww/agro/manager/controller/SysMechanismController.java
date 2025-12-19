package com.zdww.agro.manager.controller;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysMechanismEntity;
import com.zdww.agro.manager.model.SysMechanismMiddleEntity;
import com.zdww.agro.manager.service.DataSyncService;
import com.zdww.agro.manager.service.NoticeService;
import com.zdww.agro.manager.service.SysMechanismService;
import com.zdww.agro.manager.service.SysAccountService;
import com.zdww.agro.utils.JsonUtil;
import com.zdww.agro.utils.StringHelper;
import com.zdww.agro.utils.TimeHelper;
import com.zdww.agro.utils.UUIDTool;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.util.CollectionUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 据资源管理-系统管理-机构管理
 *
 * @author lixr
 */
@RestController
@RequestMapping("/mechanism")
public class SysMechanismController {
    private Logger logger = LoggerFactory.getLogger(SysMechanismController.class);
    @Resource(name = "mechanismServiceImpl")
    private SysMechanismService mechanismService;

    @Resource(name = "sysAccountServiceImpl")
    private SysAccountService sysAccountService;
    @Resource(name = "dataSyncService")
    private DataSyncService dataSyncService;
    @Autowired
    private NoticeService noticeService;
    @Autowired
    static RestTemplate restTemplate = new RestTemplate();

    private HttpHeaders hs = new HttpHeaders();

    {
        hs.add("Content-Type", "application/x-www-form-urlencoded; charset=utf-8");
        hs.add("X-Requested-With", "XMLHttpRequest");
        hs.add("Accept", "text/plain;charset=utf-8");
    }


    /**
     * 查询多个机构信息异常
     *
     * @return
     */
    @GetMapping("/getMechanismList")
    @ApiOperation("查询多个机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "应用编码", required = true, paramType = "string"),
    })
    public List<Map<String, Object>> getMechanismList(@RequestParam("appCode") String appCode) {
        List<Map<String, Object>> mechanismList = null;
        try {
            mechanismList = mechanismService.getMechanismList(appCode);
        } catch (Exception e) {
            logger.error("查询多个机构信息异常：" + e.getMessage());
        }
        return mechanismList;
    }

    /**
     * 查询单个机构信息
     *
     * @param mechanismCode
     * @return
     */
    @GetMapping("/getMechanismOne")
    @ApiOperation("查询单个机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userName", value = "userName", required = true, paramType = "string"),
            @ApiImplicitParam(name = "mechanismCode", value = "mechanismCode", required = true, paramType = "string")
    })
    public Map<String, Object> getMechanismOne(@RequestParam("userName") String userName, @RequestParam("mechanismCode") String mechanismCode) {
        Map<String, Object> mechanismMap = null;
        try {
            mechanismMap = mechanismService.getMechanismOne(mechanismCode);
        } catch (Exception e) {
            logger.error("查询单个机构信息异常：" + e.getMessage());
        }
        return mechanismMap;
    }

    /**
     * 通过父级机构Code获取机构树
     *
     * @param parentMechanismCode
     * @return
     * @throws Exception
     */
    @GetMapping("/getChildrenList")
    @ApiOperation("通过父级机构Code获取机构树")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "parentMechanismCode", value = "parentMechanismCode", required = true, paramType = "string")
    })
    public List<SysMechanismEntity> getChildrenList(@RequestParam("parentMechanismCode") String parentMechanismCode) throws Exception {
        List<SysMechanismEntity> mechanismTree = null;
        try {
            mechanismTree = mechanismService.getMechanismTree(parentMechanismCode);
        } catch (Exception e) {
            logger.error("通过父级机构id获取机构树异常：" + e.getMessage());
        }
        return mechanismTree;
    }

    /**
     * 新增机构信息
     *
     * @param mechanismEntity
     * @return
     * @throws Exception
     */
    @PostMapping("/insertMechanism")
    @ApiOperation("新增机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysMechanismEntity", value = "SysMechanismEntity", required = true, paramType = "SysMechanismEntity")
    })
    public SysMechanismEntity insertMechanism(@RequestBody SysMechanismEntity mechanismEntity) throws Exception {
        try {
            if (mechanismEntity != null) {
//                String code = "";
//                String maxCode = mechanismService.getMaxCode(mechanismEntity.getParentMechanismCode());
//                if (StringHelper.isNotBlack(maxCode)) {
//                    String unitCode = maxCode.substring(maxCode.length() - 2, maxCode.length());
//                    Integer i = Integer.valueOf(unitCode) + 1;
//                    String num = "0";
//                    if (String.valueOf(i).length() == 1) {
//                        num = "00" + i;
//                    } else if (String.valueOf(i).length() == 2) {
//                        num = "0" + i;
//                    }
//                    code = maxCode.substring(0, maxCode.length() - 2) + num;
//                } else {
//                    code = mechanismEntity.getParentMechanismCode() + "001";
//                }
//                mechanismEntity.setMechanismCode(code);
                mechanismEntity.setMechanismId(UUIDTool.getUUID());
                //mechanismEntity.setDeptId(mechanismEntity.getMechanismId());
                mechanismEntity.setMechanismState("1");
                mechanismEntity.setSyncSign("0");
                //mechanismEntity.setCreateTime(TimeHelper.getCurrentTime());
                mechanismService.insertMechanism(mechanismEntity);

            }
        } catch (Exception e) {
            logger.error("新增机构信息异常：" + e.getMessage());
        }
        return mechanismEntity;
    }

    /**
     * 通过机构id查询机构信息
     *
     * @param mechanismId
     * @return
     * @throws Exception
     */
    @GetMapping("/getMechanismById")
    @ApiOperation("通过机构id查询机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "mechanismId", value = "mechanismId", required = true, paramType = "string")
    })
    public Map<String, Object> getMechanismById(@RequestParam("mechanismId") String mechanismId) throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        try {
            SysMechanismEntity mechanismEntity = mechanismService.getMechanismById(mechanismId);
            if (mechanismEntity != null) {
                resMap.put("data", mechanismEntity);
                resMap.put("msg", "获取成功");
            } else {
                resMap.put("msg", "获取失败");
            }
        } catch (Exception e) {
            logger.error("通过机构id查询机构信息异常：" + e.getMessage());
        }
        return resMap;
    }

    /**
     * 通过机构id查询机构信息
     *
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public String getMechanismByCode(String mechanismCode) throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        String mechanismId = null;
        try {
            mechanismId = mechanismService.getMechanismByCode(mechanismCode);
        } catch (Exception e) {
            logger.error("通过机构CODE查询机构信息异常：" + e.getMessage());
        }
        return mechanismId;
    }

    /**
     * 删除机构信息
     *
     * @param mechanismId
     * @return
     * @throws Exception
     */
    @GetMapping("/deleteMechanism")
    @ApiOperation("删除机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "mechanismId", value = "mechanismId", required = true, paramType = "string")
    })
    public Map<String, Object> deleteMechanism(@RequestParam("mechanismId") String mechanismId) throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        StringBuffer msg = new StringBuffer();
        try {
            /**
             * 机构----》用户表中使用
             * 机构----》系统信息表中使用
             * 机构----》元数据表中使用
             *
             */
            List<Map<String, Object>> accountList = sysAccountService.findByMechanismId(mechanismId);
            if (accountList != null && !accountList.isEmpty()) {
                msg.append("该机构下存在用户信息_");
            }
            if (msg.length() == 0) {
                resMap.put("msg", "1");
                SysMechanismEntity mechanismById = mechanismService.getMechanismById(mechanismId);
                mechanismById.setSyncSign("0");
                mechanismById.setMechanismState("0");
                mechanismService.updateMechanism(mechanismById);
                //同步删除
                dataSyncService.deleteDeptByCode(mechanismById.getMechanismCode());
            } else {
                String message = msg.toString();
                String[] msgArray = message.split("_");
                String returnMsg = "";
                for (int m = 0; m < msgArray.length; m++) {
                    returnMsg += "<br/>" + msgArray[m];
                }
                resMap.put("msg", returnMsg);
            }
        } catch (Exception e) {
            logger.error("删除机构信息异常：" + e.getMessage());
        }
        return resMap;
    }

    /**
     * 更新机构信息
     *
     * @param mechanismEntity
     * @return
     * @throws Exception
     */
    @PostMapping("/updateMechanism")
    @ApiOperation("更新机构信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysMechanismEntity", value = "SysMechanismEntity", required = true, paramType = "SysMechanismEntity")
    })
    public Map<String, Object> updateMechanism(@RequestBody SysMechanismEntity mechanismEntity) throws Exception {
        Map<String, Object> result = new HashMap<>(16);
        try {
            if (mechanismEntity != null) {
                //boolean isUnique = mechanismService.isUnique(mechanismEntity.getMechanismCode(), mechanismEntity.getMechanismName());
                mechanismEntity.setSyncSign("0");
                mechanismEntity.setCreateTime(TimeHelper.getCurrentTime());
                if (true) {
                    System.out.println("mechanismEntity====="+mechanismEntity.toString());
                    mechanismService.updateMechanism(mechanismEntity);
                    result.put("msg", "修改成功");
                    //同步机构
                    Map<String, Object> paraMap = new HashMap<>();
                    paraMap.put("mechanismEntity", mechanismEntity);
                    dataSyncService.addOrUpdateDepartmentBatch(paraMap);

                    //通知消息
                    List<String> appCodeList = new ArrayList<>();
                    appCodeList.add(mechanismEntity.getAppCode());
                    List<String> paraList = new ArrayList<>();
                    paraList.add("mechanismInfo");
                    noticeService.noticeUser(appCodeList,paraList);
                } else {
                    result.put("msg", "机构名称已存在");
                }

            }
        } catch (Exception e) {
            result.put("msg", "系统错误");
            logger.error("更新机构信息异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 获取机构树数据
     *
     * @return
     * @throws Exception
     */
    @GetMapping("/getTreeByType")
    @ApiOperation("获取机构树数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userName", value = "userName", required = true, paramType = "string")
    })
    public Map<String, Object> getTreeByType(@RequestParam("userName") String userName) throws Exception {
        List<Map<String, Object>> treeList = null;
        Map<String, Object> result = new HashMap<>(16);
        try {
            Map<String, Object> accountMap = sysAccountService.getSysAccountByLoginName(userName);
            if (accountMap != null) {
                SysMechanismEntity mechanism = mechanismService.getMechanismById(accountMap.get("mechanismId").toString());
                String mechanismCode = mechanism != null ? mechanism.getMechanismCode() : "";
                result.put("rootCode", mechanismCode);
                result.put("rootCodeParent", mechanism != null ? mechanism.getParentMechanismCode() : "");
                result.put("areaCode", mechanism != null ? mechanism.getAreaCode() : "");
                String mechanismType = mechanism != null ? mechanism.getMechanismType() : "";
                String areaCode = mechanism != null ? mechanism.getAreaCode() : "";
                treeList = mechanismService.getTreeByType(mechanismCode, mechanismType, areaCode);
                result.put("result", treeList.isEmpty() ? "" : treeList);
            }
        } catch (Exception e) {
            logger.error("获取机构树数据异常" + e.getMessage());
        }
        return result;
    }

    /**
     * 获取机构树
     *
     * @return
     * @throws Exception
     */
    @GetMapping("/getTree")
    @ApiOperation("获取机构树")
    public Map<String, Object> getTree(String appCode) throws Exception {
        List<Map<String, Object>> treeList = null;
        Map<String, Object> result = new HashMap<>(16);
        try {
            SysMechanismEntity mechanism = mechanismService.getRootNode(appCode);
            String mechanismCode = mechanism != null ? mechanism.getMechanismCode() : "";
            result.put("rootCode", mechanismCode);
            treeList = mechanismService.getTree(mechanismCode,appCode);
            result.put("result", treeList.isEmpty() ? "" : treeList);
        } catch (Exception e) {
            logger.error("获取机构树数据异常" + e.getMessage());
        }
        return result;
    }

    @GetMapping("/getAppOfMechanism")
    @ApiOperation("获取机构中所有应用")
    public List<Map<String,Object>> getAppOfMechanism(){
        List<Map<String,Object>> retList = null;
        try{
            retList = mechanismService.getAppOfMechanism();
            for(Map map : retList){
                SysMechanismEntity mechanism = mechanismService.getRootNode(map.get("id").toString());
                Map<String,Object> dataMap = new HashMap<>();
                //dataMap.put("mechanismId",mechanism.getMechanismId());
                //dataMap.put("mechanismCode",mechanism.getMechanismCode());
                //dataMap.put("parentMechanismCode",mechanism.getParentMechanismCode());
                //dataMap.put("mechanismName",mechanism.getMechanismName());
                dataMap.put("mechanismId",mechanism.getMechanismId());
                dataMap.put("id",mechanism.getMechanismCode());
                dataMap.put("parentId",mechanism.getParentMechanismCode());
                dataMap.put("title",mechanism.getMechanismName());
                dataMap.put("appCode",map.get("id"));
                dataMap.put("appName",map.get("title"));
                dataMap.put("children",new ArrayList<>());
                dataMap.put("isApp",false);
                dataMap.put("loading",false);

                List<Map<String,Object>> newList = new ArrayList<>();
                newList.add(dataMap);
                map.put("children",newList);
                map.put("parentId","");
                map.put("isApp",true);
                map.put("loading",false);

            }
        }catch (Exception e){
            logger.error("获取机构中所有应用异常" + e.getMessage());
        }
        return retList;
    }

    @GetMapping("/loadMechanismTreeData")
    @ApiOperation("异步加载机构树数据")
    public List<Map<String,Object>> loadMechanismTreeData(String parentMechanismCode,String appCode){
        List<Map<String,Object>> retList = null;
        try{
            retList = mechanismService.getChildrenMechanism(parentMechanismCode,appCode);
            for(Map map : retList){
                map.put("isApp",false);
                List<Map<String,Object>> childList = mechanismService.getChildrenMechanism(map.get("id").toString(),appCode);
                if(CollectionUtils.isEmpty(childList)){
                    map.put("isLeaf", true);
                }else{
                    map.put("children", new ArrayList<>());
                    map.put("loading", false);
                }

            }
        }catch (Exception e){
            logger.error("异步加载机构树数据异常" + e.getMessage());
        }
        return retList;
    }

    @GetMapping("/getAppMechanismTree")
    @ApiOperation("getAppMechanismTree")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string")
    })
    public Map<String, Object> getAppMechanismTree(@RequestParam("appCode") String appCode) throws Exception {
        List<Map<String, Object>> treeList = null;
        Map<String, Object> result = new HashMap<>(16);
        try {
            Map<String, Object> rootMap = mechanismService.getRootMap(appCode);
            treeList = mechanismService.getAppMechanismTree(appCode);
            result.put("rootCode", rootMap.get("mechanismCode") == null ? "" : rootMap.get("mechanismCode").toString());
            result.put("result", treeList);
        } catch (Exception e) {
            logger.error("获取应用对应的机构树数据异常" + e.getMessage());
        }
        return result;
    }

    /**
     * 获取该部门下的所有部门主键
     *
     * @param mechanismId
     * @return
     */
    @GetMapping("/getMechanismChild")
    @ApiOperation("获取该部门下的所有部门主键")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "mechanismId", value = "mechanismId", required = true, paramType = "string")
    })
    public List<String> getMechanismChild(String mechanismId) {
        List<String> list = new ArrayList<>();
        try {
            SysMechanismEntity mechanism = mechanismService.getMechanismById(mechanismId);
            String mechanismCode = mechanism.getMechanismCode();
            List<Map<String, Object>> mapList = mechanismService.getTree(mechanismCode,"");
            for (Map<String, Object> map : mapList) {
                list.add(map.get("mechanismId").toString());
            }
        } catch (Exception e) {
            logger.info("获取该部门下的所有部门主键异常" + e.getMessage());
        }
        return list;
    }

    /**
     * 获取该部门下的所有部门名称
     *
     * @param mechanismId
     * @return
     */
    @GetMapping("/getMechanismNameChild")
    @ApiOperation("获取该部门下的所有部门名称")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "mechanismId", value = "mechanismId", required = true, paramType = "string")
    })
    public List<String> getMechanismNameChild(String mechanismId) {
        List<String> list = new ArrayList<>();
        try {
            SysMechanismEntity mechanism = mechanismService.getMechanismById(mechanismId);
            String mechanismCode = mechanism.getMechanismCode();
            List<Map<String, Object>> mapList = mechanismService.getTree(mechanismCode,"");
            for (Map<String, Object> map : mapList) {
                list.add(map.get("title").toString());
            }
        } catch (Exception e) {
            logger.info("获取该部门下的所有部门名称异常" + e.getMessage());
        }
        return list;
    }

    /**
     * 采集平台根据传入的机构编码查找其父级机构
     *
     * @param mechanismCode
     * @return
     */
    @GetMapping("/getParentMechanism")
    @ApiOperation("采集平台根据传入的机构编码查找其父级机构")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "mechanismCode", value = "mechanismCode", required = true, paramType = "string")
    })
    public List<Map<String, Object>> getParentMechanism(String mechanismCode) {
        List<Map<String, Object>> list = new ArrayList<>();
        try {
            list = mechanismService.getParentByCode(mechanismCode);
        } catch (Exception e) {
            logger.info("获取该部门的父级部门异常" + e.getMessage());
        }
        return list;
    }

    @GetMapping("/getRootMechanism")
    @ApiOperation("查询有机构信息的应用编码")
    public List<Map<String, Object>> getRootMechanism(String appCode) {
        List<Map<String, Object>> list = new ArrayList<>();
        try {
            list = mechanismService.getRootMechanism(appCode);
            for(Map map : list){
                map.put("children",new ArrayList<>());
            }
        } catch (Exception e) {
            logger.info("查询有机构信息的应用编码异常" + e.getMessage());
        }
        return list;
    }

    @GetMapping("/onLoadMechanism")
    @ApiOperation("异步加载查询机构")
    public List<Map<String, Object>> onLoadMechanism(String appCode,String parentCode,String isRoot) {
        List<Map<String, Object>> list = new ArrayList<>();
        try {
            if("true".equals(isRoot)){
                parentCode = "";
            }
            list = mechanismService.getChildrenMechanism(parentCode,appCode);
            for(Map map : list){
                List<Map<String, Object>> childrenList = mechanismService.getChildrenMechanism(map.get("id").toString(),appCode);
                if(childrenList.size() == 0 || childrenList == null){
                    map.put("isLeaf",true);
                }else{
                    map.put("children",new ArrayList<>());
                }
            }
        } catch (Exception e) {
            logger.info("异步加载查询机构异常" + e.getMessage());
        }
        return list;
    }

    @GetMapping("/syncLoadMechanism")
    @ApiOperation("异步加载查询机构")
    public List<Map<String, Object>> syncLoadMechanism(String appCode) {
        List<Map<String, Object>> retList = new ArrayList<>();
        try {
            retList = mechanismService.getRootMechanism(appCode);
            for(Map map : retList){
                map.put("isLeaf",false);
                map.put("children",new ArrayList<>());
            }
        } catch (Exception e) {
            logger.info("异步加载查询机构异常" + e.getMessage());
        }
        return retList;
    }

    @GetMapping("/checkIsRepeat")
    @ApiOperation("查询机构编码是否重复")
    public int checkIsRepeat(String appCode,String mechanismCode,String mechanismId) {
        int num = 0;
        try {
            Map<String, Object> retMap = mechanismService.getSyncMechanismOne(appCode,mechanismCode);
            if(retMap != null){
                if(!mechanismId.equals(retMap.get("mechanismId"))){
                    num = 1;
                }

            }
        } catch (Exception e) {
            logger.info("查询机构编码是否重复异常" + e.getMessage());
        }
        return num;
    }
    @GetMapping("/generateCode")
    @ApiOperation("三资系统根据规则生成编码")
    public String generateCode(String appCode,String code,String mechanismType) {
        String mechanismCode = "";
        try {
            String str = mechanismService.getCodeByMechanismType(appCode,code);
            if("2".equals(mechanismType) || "3".equals(mechanismType)){
                if(str != null){
                    String str1 = str.substring(code.length(),code.length()+2);
                    String str3 = addZero(2,Integer.parseInt(str1) + 1);
                    mechanismCode = code + str3 + "000";
                }else{
                    mechanismCode = code + "01000";
                }
            }else if("5".equals(mechanismType)){
                if(str != null){
                    String str1 = str.substring(code.length(),code.length()+2);
                    String str3 = addZero(2,Integer.parseInt(str1) + 1);
                    mechanismCode = code + str3;
                }else{
                    mechanismCode = code + "01";
                }
            }else if("6".equals(mechanismType)){
                if(str != null){
                    String str1 = str.substring(code.length());
                    String str3 = addZero(3,Integer.parseInt(str1) + 1);
                    mechanismCode = code + str3;
                }else{
                    mechanismCode = code + "001";
                }
            }
        } catch (Exception e) {
            logger.info("三资系统根据规则生成编码异常" + e.getMessage());
        }
        return mechanismCode;
    }

    private String addZero(int len,int a){
        String str = String.valueOf(a);
        if(len == 2 && a < 10){
            str = "0" + a;
        }else if(len == 3){
            if(a < 10){
                str = "00" + a;
            }else if(a > 10 && a < 100){
                str = "0" + a;
            }
        }
        return str;
    }


    @GetMapping("/getCurrentDept")
    public Map<String, Object> getCurrentDept(@RequestParam("mechanismId") String mechanismId) throws Exception{
        Map<String, Object> result = new HashMap<>(16);
        try {
            SysMechanismEntity mechanism = mechanismService.getMechanismById(mechanismId);
            String mechanismCode = mechanism != null ? mechanism.getMechanismCode() : "";
            result.put("mechanismId", mechanism != null ? mechanism.getMechanismId() : "");
            result.put("id", mechanismCode);
            result.put("title", mechanism != null ? mechanism.getMechanismName() : "");
            result.put("parentCode", mechanism != null ? mechanism.getParentMechanismCode() : "");
            result.put("areaCode", mechanism != null ? mechanism.getAreaCode() : "");
            String mechanismType = mechanism != null ? mechanism.getMechanismType() : "";
            result.put("mechanismType", mechanismType);
            result.put("children", new ArrayList<>());
        } catch (Exception e) {
            logger.error("获取机构树数据异常" + e.getMessage());
        }
        return result;
    }

    @GetMapping("/getSubDeptList")
    public List<Map<String, Object>> getSubDeptList(@RequestParam(value = "appCode") String appCode,
                                                    @RequestParam(value = "parentMechanismCode") String parentMechanismCode,
                                                    @RequestParam(value = "mechanismType", required=false) String mechanismType) throws Exception {
        List<Map<String, Object>> mechanismTree = new ArrayList<>();
        try {
            mechanismTree = mechanismService.getSubDeptList(appCode,parentMechanismCode, mechanismType);
            for (Map<String, Object> map: mechanismTree) {
                if(!"5".equals(map.get("regionLevel"))){
                    map.put("children", new ArrayList<>());
                    map.put("loading", false);
                } else {
                    map.put("isLeaf", true);
                }
            }
        } catch (Exception e) {
            logger.error("通过父级机构Code获取机构树异常：" + e.getMessage());
        }
        return mechanismTree;
    }

    @GetMapping("/getSubTreeByType")
    public List<Map<String, Object>> getSubTreeByType(@RequestParam(value = "appCode") String appCode,
                                                      @RequestParam("mechanismId") String mechanismId,
                                                      @RequestParam("mechanismType") String mechanismType,
                                                      @RequestParam("regionLevel") String regionLevel) throws Exception{
        List<Map<String, Object>> treeList = null;
        try {
            SysMechanismEntity mechanism = mechanismService.getMechanismById(mechanismId);
            String mechanismCode = mechanism != null ? mechanism.getMechanismCode() : "";
            treeList = mechanismService.getSubTreeByType(appCode,mechanismCode, mechanismType, regionLevel);
        } catch (Exception e) {
            logger.error("获取机构树数据异常" + e.getMessage());
        }
        return treeList;
    }
    /***************************************************机构信息共享-start*****************************************************************/
    /**
     * 第三方系统获取机构数据接口
     *
     * @return
     * @throws Exception
     */
    @PostMapping("/mechanismObtain")
    @ApiOperation("第三方系统获取机构数据接口")
    public String mechanismObtain() throws Exception {
        Map<String, Object> resMap = new HashMap<>(16);
        List<Map<String, Object>> mechanismMiddleList = new ArrayList<>();
        try {
            mechanismMiddleList = mechanismService.getAllMechanismMiddleData();
            if (mechanismMiddleList != null && mechanismMiddleList.size() > 0) {
                resMap.put("code", 200);
                resMap.put("msg", "数据同步成功");
                resMap.put("result", mechanismMiddleList);
                mechanismService.deleteAllMechanismMiddleData();
            }
        } catch (Exception e) {
            resMap.put("code", 200);
            resMap.put("msg", "数据同步失败");
            resMap.put("result", mechanismMiddleList);
            logger.error("用户同步接口异常：" + e.getMessage());
        }
        return JsonUtil.writeMapJSON(resMap);
    }

    /**
     * 数据同步操作，并插入sys_mechanism表中
     *
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/mechanismSync")
    @ApiOperation("数据同步操作")
    public Map<String, Object> mechanismSync() throws Exception {
        Long beginTime = new Date().getTime();
        String msg = "";
        String num = "";
        String flag = "false";
        String time = "";
        Map<String, Object> mapResult = new HashMap<>();
        try {
            //获取数据，并插入sys_mechanism表中
            mapResult = getThirdPartyMechanism();
            flag = mapResult.get("flag").toString();
            num = mapResult.get("num").toString();
            if ("true".equals(flag)) {
                msg = "同步数据成功" + num + "条";
            }
            Long totalConsumedTime = new Date().getTime() - beginTime;//接口调用时间计算
            time = String.valueOf(totalConsumedTime);
            mapResult.put("time", time);
        } catch (Exception e) {
            msg = "同步数据失败！";
            logger.error("调用第三方接口获取数据异常：" + e.getMessage());
        }
        return mapResult;
    }

    /**
     * 数据推送操作，将sys_mechanism中的数据插入sys_mechanism_middle表，并将sys_mechanism中的标识改为1
     *
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/mechanismPush")
    @ApiOperation("数据推送操作")
    public Map<String, Object> mechanismPush() throws Exception {
        Long beginTime = new Date().getTime();
        Map<String, Object> map = new HashMap<>();
        Map<String, Object> mapResult = new HashMap<>();
        String msg = "";
        String time = "";
        try {
            //将sys_mechanism中的数据插入sys_mechanism_middle表，并将sys_mechanism中的标识改为1
            mapResult = mechanismMiddleEntitySynData();
            String num = mapResult.get("num").toString();
            if ("true".equals(mapResult.get("flag").toString())) {
                msg = "数据推送成功" + num + "条";
                map.put("flag", "true");
                map.put("msg", msg);
                map.put("num", num);
                Long totalConsumedTime = new Date().getTime() - beginTime;
                time = String.valueOf(totalConsumedTime);
                map.put("time", time);
            } else {
                msg = "数据推送失败";
                map.put("flag", "false");
                map.put("msg", msg);
            }
        } catch (Exception e) {
            msg = "数据推送异常！";
            map.put("flag", "false");
            map.put("msg", msg);
            logger.error("数据推送异常：" + e.getMessage());
        }
        return map;
    }

    /**
     * 获取数据，并插入sys_mechanism表中
     *
     * @return
     */
    public Map<String, Object> getThirdPartyMechanism() {
        Map<String, Object> mapResult = new HashMap<>();
        List<Map<String, Object>> list = new ArrayList<>();
        LinkedMultiValueMap linkedMultiValueMap = new LinkedMultiValueMap<>();
        String msg = "";
        String flag = "false";
        try {
//            mechanismService.deleteAllMechanismData();
            List<Map<String, Object>> listMap = mechanismService.getMechanismByTempView();
            if (listMap.size() > 0) {
                for (Map<String, Object> map : listMap) {
                    //新增数据
                    if (1 == Integer.parseInt(map.get("OA").toString())) {
                        flag = insertSysMechanismEntity(map);
                    }
                    //删除数据
                    else if (3 == Integer.parseInt(map.get("OA").toString())) {
                        //获取机构编码
                        String mechanismCode = map.get("b0110_0").toString();
                        Integer num = mechanismService.updateMechanismState(mechanismCode);
                        //更新人事系统机构表中的信息标识字段OA为已同步
                        mechanismService.updateTempViewMechanism(mechanismCode);
                        flag = "true";
                    }
                    //更新数据
                    else if (2 == Integer.parseInt(map.get("OA").toString())) {
                        //获取机构编码
                        String mechanismCode = map.get("b0110_0").toString();
                        String mechanismName = null;
                        String parentMechanismCode = null;
                        String mechanismType = null;
                        if (map.containsKey("codeitemdesc") && map.get("codeitemdesc") != null) {//机构名称
                            mechanismName = map.get("codeitemdesc").toString();
                        }
                        if (map.containsKey("parentid") && map.get("parentid") != null) {//父级编号
                            parentMechanismCode = map.get("parentid").toString();
                        }
                        if (map.containsKey("codesetid") && map.get("codesetid") != null) {//机构类别
                            mechanismType = map.get("codesetid").toString();
                        }
                        Integer num = mechanismService.updateMechanismData(mechanismCode, mechanismName, parentMechanismCode, mechanismType);
                        //更新人事系统机构表中的信息标识字段OA为已同步
                        mechanismService.updateTempViewMechanism(mechanismCode);
                        flag = "true";
                    }
                }
            } else {
                flag = "true";
            }
            String num = String.valueOf(listMap.size());
            mapResult.put("num", num);
            mapResult.put("flag", flag);
        } catch (Exception e) {
            logger.info("获取数据失败" + e.getMessage());
        }
        return mapResult;
    }

    public String insertSysMechanismEntity(Map<String, Object> map) {
        String flag = "false";
        SysMechanismEntity mechanismEntity = new SysMechanismEntity();
        try {
            String uuid = UUID.randomUUID().toString().replace("-", "");
            mechanismEntity.setMechanismId(uuid);
            mechanismEntity.setAreaCode("420100"); //机构所属地区
            //mechanismEntity.setMechanismType("1");
            mechanismEntity.setMechanismState("1"); //机构状态
            mechanismEntity.setCreateTime(TimeHelper.getCurrentTime());
            if (map.containsKey("codeitemdesc")) {//机构名称
                mechanismEntity.setMechanismName(map.get("codeitemdesc") == null ? "" : map.get("codeitemdesc").toString());
            } else {
                mechanismEntity.setMechanismName("");
            }
            if (map.containsKey("b0110_0")) {//机构编号
                mechanismEntity.setMechanismCode(map.get("b0110_0") == null ? "" : map.get("b0110_0").toString());
            } else {
                mechanismEntity.setMechanismCode("");
            }
            if (map.containsKey("parentid")) {//父级编号
                mechanismEntity.setParentMechanismCode(map.get("parentid") == null ? "" : map.get("parentid").toString());
            } else {
                mechanismEntity.setParentMechanismCode("");
            }
            if (map.containsKey("codesetid")) {//机构类别
                mechanismEntity.setMechanismType(map.get("codesetid") == null ? "" : map.get("codesetid").toString());
            } else {
                mechanismEntity.setMechanismType("");
            }
            mechanismEntity.setSyncSign("0");
            mechanismEntity.setIdentifier("1");
            mechanismService.insertMechanism(mechanismEntity);
            //更新人事系统机构表中的信息标识字段OA为已同步
            mechanismService.updateTempViewMechanism(map.get("b0110_0").toString());
            flag = "true";
        } catch (Exception e) {
            logger.info("新增数据失败" + e.getMessage());
        }
        return flag;
    }

    /**
     * 将sys_mechanism中的数据插入sys_mechanism_middle表，并将sys_mechanism中的标识改为1
     *
     * @return
     */
    public Map<String, Object> mechanismMiddleEntitySynData() {
        Map<String, Object> mapResult = new HashMap<>();
        String flag = "false";
        int num = 0;
        try {
            //查出所有的同步状态为0的数据
            List<Map<String, Object>> mechanismList = mechanismService.getMechanismBySyncSign();
            if (mechanismList.size() > 0) {
                for (Map<String, Object> map : mechanismList) {
                    String mechanismCode = map.get("MECHANISM_CODE") == null ? "" : map.get("MECHANISM_CODE").toString();
                    String mechanismId = mechanismService.getMechanismMiddleByMechanismCode(mechanismCode);
                    if (StringUtils.isNotBlank(mechanismId)) {
                        mechanismService.deleteMechanismMiddle(mechanismId);
                    }
                    SysMechanismMiddleEntity mechanismMiddleEntity = new SysMechanismMiddleEntity();
                    if (map.get("MECHANISM_SEQ") != null) {
                        mechanismMiddleEntity.setMechanismSeq(Integer.parseInt(map.get("MECHANISM_SEQ").toString()));
                    } else {
                        mechanismMiddleEntity.setMechanismSeq(0);
                    }
                    String uuid = UUID.randomUUID().toString().replace("-", "");
                    mechanismMiddleEntity.setMechanismId(map.get("MECHANISM_ID") == null ? "" : map.get("MECHANISM_ID").toString());
                    mechanismMiddleEntity.setMechanismName(map.get("MECHANISM_NAME") == null ? "" : map.get("MECHANISM_NAME").toString());
                    mechanismMiddleEntity.setMechanismCode(map.get("MECHANISM_CODE") == null ? "" : map.get("MECHANISM_CODE").toString());
                    mechanismMiddleEntity.setAreaCode(map.get("AREA_CODE") == null ? "" : map.get("AREA_CODE").toString());
                    mechanismMiddleEntity.setMechanismType(map.get("MECHANISM_TYPE") == null ? "" : map.get("MECHANISM_TYPE").toString());
                    mechanismMiddleEntity.setParentMechanismCode(map.get("PARENT_MECHANISM_CODE") == null ? "" : map.get("PARENT_MECHANISM_CODE").toString());
                    mechanismMiddleEntity.setMechanismState(map.get("MECHANISM_STATE") == null ? "" : map.get("MECHANISM_STATE").toString());
                    mechanismMiddleEntity.setCreateTime(map.get("CREATE_TIME") == null ? "" : map.get("CREATE_TIME").toString());
                    mechanismMiddleEntity.setOpeAcctId(map.get("OPE_ACCT_ID") == null ? "" : map.get("OPE_ACCT_ID").toString());
                    mechanismMiddleEntity.setSyncSign(map.get("SYNC_SIGN") == null ? "" : map.get("SYNC_SIGN").toString());
                    mechanismMiddleEntity.setIdentifier(map.get("IDENTIFIER") == null ? "" : map.get("IDENTIFIER").toString());
                    mechanismService.addMechanismMiddle(mechanismMiddleEntity);
                    mechanismService.updateMechanismSyncSign(map.get("MECHANISM_ID") == null ? "" : map.get("MECHANISM_ID").toString());
                    flag = "true";
                }
            } else {
                flag = "true";
            }
            num = mechanismList.size();
            mapResult.put("num", num);
            mapResult.put("flag", flag);
        } catch (Exception e) {
            mapResult.put("num", num);
            mapResult.put("flag", "false");
            logger.info("同步数据失败" + e.getMessage());
        }
        return mapResult;
    }

    /**
     * 将t_org_view表中数据同步到sys_mechanism表：每天23点执行
     */
    @Scheduled(cron = "0 0 23 * * ?   ")
    public void synchronizationMechanism() {
        try {
            Map<String, Object> map = mechanismSync();
            if ("true".equals(map.get("flag").toString())) {
                logger.info("执行数据同步任务成功，定时任务时间: " + LocalDateTime.now());
            } else {
                logger.info("执行数据同步任务失败，定时任务时间: " + LocalDateTime.now());
            }
        } catch (Exception e) {
            logger.error("执行数据同步任务异常：" + e.getMessage());
        }
    }

    /**
     * 将sys_mechanism表中数据推送到sys_mechanism_middle表：每天0点执行
     */
    @Scheduled(cron = "0 0 0 * * ?   ")
    public void updateMechanismMiddle() {
        try {
            Map<String, Object> map = mechanismPush();
            if ("true".equals(map.get("flag"))) {
                logger.info("执行数据推送任务成功，定时任务时间: " + LocalDateTime.now());
            } else {
                logger.info("执行数据推送任务失败，定时任务时间: " + LocalDateTime.now());
            }
        } catch (Exception e) {
            logger.error("执行数据推送任务异常：" + e.getMessage());
        }
    }
    /***************************************************机构信息共享-end*****************************************************************/


}
