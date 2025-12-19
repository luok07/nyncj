package com.zdww.agro.manager.sync;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.SysMenu;
import com.zdww.agro.manager.model.SysParameterType;
import com.zdww.agro.manager.service.SysParameterService;
import com.zdww.agro.manager.service.SysParameterTypeService;
import com.zdww.agro.manager.utils.TimeHelper;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/8/4 17:03
 * 数据资源管理 - 系统管理 - 参数类型管理
 */

@RestController
public class SysParameterTypeSyncController {

    private Logger log = LoggerFactory.getLogger(SysParameterTypeSyncController.class);

    @Resource(name = "sysParameterTypeServiceImpl")
    private SysParameterTypeService sysParameterTypeService;

    @Resource(name = "sysParameterServiceImpl")
    private SysParameterService sysParameterService;


/**********************************************第三方接口****************************************/
    /**
     * 批量增加或更改参数类型信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/batchInsertOrUpdateParaType")
    @ApiOperation("批量增加或更改菜单信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map"),
    })
    public Map<String,Object> batchInsertOrUpdateParaType(@RequestBody JSONObject paramsMap) throws Exception {
        Map<String,Object> sysMap = new HashMap<>();
        SysParameterType SysParameterTypeEntity = new SysParameterType();
        try {
            String appCode = paramsMap.getString("appCode");
            String createDate = paramsMap.getString("createDate");
            List<Map<String,Object>> parameterTypeList = (List<Map<String, Object>>) paramsMap.get("dataList");
            for (int i = 0;i <= parameterTypeList.size();i++){
                Map<String,Object> map = parameterTypeList.get(i);
                SysParameterTypeEntity.setParaTypeId((String) map.get("paraTypeId"));
                SysParameterTypeEntity.setParaTypeName((String) map.get("paraTypeName"));
                SysParameterTypeEntity.setParaTypeDesc((String) map.get("paraTypeDesc"));
                SysParameterTypeEntity.setAppCode((String) map.get("appCode"));
                SysParameterTypeEntity.setParaTypeState("1");
                SysParameterTypeEntity.setUpdateTime(createDate);
                SysParameterTypeEntity.setAppCode(appCode);
                sysParameterTypeService.insertSysParameterType(SysParameterTypeEntity);
                Map<String,Object> temp = sysParameterTypeService.getOneParameterSyncType(SysParameterTypeEntity.getAppCode(),SysParameterTypeEntity.getParaTypeName());
                if(temp.size() > 0 || temp != null){
                    sysParameterTypeService.updateSysParameterType(SysParameterTypeEntity);
                    sysMap.put("code","1");
                    sysMap.put("msg","编辑参数类型成功");
                }else{
                    sysParameterTypeService.insertSysParameterType(SysParameterTypeEntity);
                    sysMap.put("code","1");
                    sysMap.put("msg","新增参数类型成功");
                }
            }
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增或编辑参数类型失败");
            log.error("新增参数类型异常：" + e.getMessage());
        }
        return sysMap;
    }


    /**
     * 获取参数类型列表
     * @param appCode
     * @param createDate 创建日期
     * @author lixr 修改
     * @return
     * @throws Exception
     */
    @GetMapping("/paraTypes/getParaTypeSyncList")
    @ApiOperation("获取参数类型表类型参数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "createDate", value = "createDate", required = true, paramType = "String")

    })
    public List<Map<String,Object>> getParaTypeSyncList(@RequestParam("appCode") String appCode,@RequestParam("createDate") String createDate) {
        List<Map<String,Object>> sysParameterTypeSyncList = null;
        try {
            sysParameterTypeSyncList = sysParameterTypeService.getAllParameterSyncType(appCode,createDate);
        } catch (Exception e) {
            log.error("获取参数类型表异常：" + e.getMessage());
        }
        return sysParameterTypeSyncList;
    }

    /**
     * 获取单个参数类型列表
     * @param appCode
     * @param paraTypeName
     * @author lixr 修改
     * @return
     * @throws Exception
     */
    @GetMapping("/paraTypes/getParaTypeOneSyncList")
    @ApiOperation("获取参数类型表类型参数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "paraTypeName", value = "paraTypeName", required = true, paramType = "string"),

    })
    public Map<String,Object> getParaTypeOneSyncList(@RequestParam("appCode") String appCode,@RequestParam("paraTypeName") String paraTypeName) {
        Map<String,Object> sysParameterTypeOneSyncMap = null;
        try {
            sysParameterTypeOneSyncMap = sysParameterTypeService.getOneParameterSyncType(appCode,paraTypeName);
        } catch (Exception e) {
            log.error("获取参数类型表异常：" + e.getMessage());
        }
        return sysParameterTypeOneSyncMap;
    }

    /**
     * 新增参数类型
     * @param paramsMap
     * @return
     */
    @PostMapping("/paraTypes/insertSyncParaType")
    @ApiOperation("新增参数类型")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map")
    })
    public Map<String,Object> insertSyncParaType(@RequestBody JSONObject paramsMap){
        Map<String,Object> sysMap = new HashMap<>();
        try{
            String paraTypeId = paramsMap.getString("paraTypeId");
            String paraTypeName = paramsMap.getString("paraTypeName");
            String paraTypeDesc = paramsMap.getString("paraTypeDesc");
            String appCode = paramsMap.getString("appCode");
            SysParameterType SysParameterTypeEntity = new SysParameterType();
            SysParameterTypeEntity.setParaTypeId(paraTypeId);
            SysParameterTypeEntity.setParaTypeName(paraTypeName);
            SysParameterTypeEntity.setParaTypeDesc(paraTypeDesc);
            SysParameterTypeEntity.setParaTypeState("1");
            SysParameterTypeEntity.setUpdateTime(TimeHelper.getCurrentTime());
            SysParameterTypeEntity.setAppCode(appCode);
            sysParameterTypeService.insertSysParameterType(SysParameterTypeEntity);
            sysMap.put("code","1");
            sysMap.put("msg","新增参数类型成功");
        }catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增参数类型失败");
            log.error("新增参数类型异常：" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 更新参数类型信息
     * @param paramsMap
     * @return
     */
    @PostMapping("/paraTypes/updateSyncParameterType")
    @ApiOperation("更新参数类型信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map")
    })
    public Map<String,Object> updateSyncParameterType(@RequestBody JSONObject paramsMap){
        Map<String,Object> sysMap = new HashMap<>();
        try{
            String paraTypeId = paramsMap.getString("paraTypeId");
            String paraTypeName = paramsMap.getString("paraTypeName");
            String paraTypeDesc = paramsMap.getString("paraTypeDesc");
            String appCode = paramsMap.getString("appCode");
            SysParameterType SysParameterTypeEntity = new SysParameterType();
            SysParameterTypeEntity.setParaTypeId(paraTypeId);
            SysParameterTypeEntity.setParaTypeName(paraTypeName);
            SysParameterTypeEntity.setParaTypeDesc(paraTypeDesc);
            SysParameterTypeEntity.setUpdateTime(TimeHelper.getCurrentTime());
            SysParameterTypeEntity.setAppCode(appCode);
            sysParameterTypeService.updateSysParameterType(SysParameterTypeEntity);
            sysMap.put("code","1");
            sysMap.put("msg","编辑参数类型成功");
        }catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","编辑参数类型失败");
            log.error("更新参数类型异常：" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 删除参数类型
     * @param paraTypeId
     * @return
     */
    @PostMapping("/paraType/deleteSyncParaType")
    @ApiOperation("删除参数类型")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeId", value = "paraTypeId", required = true, paramType = "String")
    })
    public Map<String,Object> deleteSyncParaType(@RequestParam(value = "paraTypeId") String paraTypeId) {
        Map<String, Object> sysMap = new HashMap<>(16);
        int parameterList;
        try{
            parameterList = sysParameterTypeService.findParameterByParaTypeId(paraTypeId);
            if((parameterList > 0)){
                sysMap.put("code","0");
                sysMap.put("msg",  "该参数类型下有参数，无法直接删除");
            }else{
                sysParameterTypeService.deleteSyncSysParameterType(paraTypeId);
                sysMap.put("code","1");
                sysMap.put("msg",  "删除成功");
            }
        }catch (Exception e) {
            sysMap.put("code","1");
            sysMap.put("msg",  "删除成功");
            log.error("删除参数类型异常：" + e.getMessage());
        }
        return sysMap;
    }
}
