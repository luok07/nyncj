package com.zdww.agro.manager.controller;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysParameter;
import com.zdww.agro.manager.model.SysParameterType;
import com.zdww.agro.manager.service.SysParameterService;
import com.zdww.agro.manager.service.SysParameterTypeService;
import com.zdww.agro.manager.utils.JsonUtil;
import com.zdww.agro.manager.utils.StringHelper;
import com.zdww.agro.manager.utils.TimeHelper;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;

/**
 * Created by yj on 2018/3/21.
 * @author yj
 * 数据资源管理 - 系统管理 - 参数类型管理
 */

@RestController
public class SysParameterTypeController {

    private Logger log = LoggerFactory.getLogger(SysParameterTypeController.class);

    @Resource(name = "sysParameterTypeServiceImpl")
    private SysParameterTypeService sysParameterTypeService;

    @Resource(name = "sysParameterServiceImpl")
    private SysParameterService sysParameterService;

    /**
     * 获取参数类型表类型参数
     * @param appCode
     * @param page
     * @param pageSize
     * @author lixr 修改
     * @return
     * @throws Exception
     */
    @GetMapping("/paraTypes/getParaTypeList")
    @ApiOperation("获取参数类型表类型参数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeName", value = "paraTypeName", required = true, paramType = "string"),
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "int"),
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "int")
    })
    public PageResult getParaTypeList(@RequestParam("paraTypeName") String paraTypeName,@RequestParam("appCode") String appCode,@RequestParam("page") int page,@RequestParam("pageSize") int pageSize) {
        List<SysParameterType> sysParameterTypeList = null;
        PageResult pageResult = new PageResult();
        try {
            /*sysParameterTypeList = sysParameterTypeService.getAllParameterType(paraTypeName,appCode,pageSize, page * pageSize);*/
            pageResult.setData(sysParameterTypeService.getAllParameterType(paraTypeName,appCode,pageSize, page * pageSize));
            List<SysParameterType> totalCount = sysParameterTypeService.getAllParameterType(paraTypeName, appCode, 0, 0);
            pageResult.setTotalCount(totalCount.size());
        } catch (Exception e) {
            log.error("获取参数类型异常：" + e.getMessage());
        }
        return pageResult;
    }

    /**
     * 获取单个参数类型信息
     * @param paraTypeId
     * @param paraTypeName
     * @author lixr 修改
     * @return
     * @throws Exception
     */
    @GetMapping("/paraTypes/getParaTypeOne")
    @ApiOperation("获取单个参数类型信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeId", value = "paraTypeId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "paraTypeName", value = "paraTypeName", required = true, paramType = "string")
    })
    public List<SysParameterType> getParaTypeOne(@RequestParam("paraTypeId") String paraTypeId,@RequestParam("paraTypeName") String paraTypeName) {
        List<SysParameterType> sysParameterTypeList = null;
        try {
            sysParameterTypeList = sysParameterTypeService.getParameterTypeOne(paraTypeId,paraTypeName);
        } catch (Exception e) {
            log.error("获取sys_parameter_type表类型参数异常：" + e.getMessage());
        }
        return sysParameterTypeList;
    }

    /**
     * 获取参数类型表数据
     * @param pageSize
     * @param page
     * @param paraTypeName
     * @return
     */
    @GetMapping("/paraTypes")
    @ApiOperation("获取单个参数类型信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "Integer"),
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "Integer"),
            @ApiImplicitParam(name = "paraTypeName", value = "paraTypeName", required = true, paramType = "String")
    })
    public PageResult paraTypes(Integer pageSize, Integer page, String paraTypeName) {
        PageResult pageResult = new PageResult();
        try{
            pageResult.setData(sysParameterTypeService.sysParameterTypesList(pageSize, page * pageSize, paraTypeName));
            pageResult.setTotalCount(sysParameterTypeService.sysParameterTypeSize(pageSize, page * pageSize, paraTypeName));
        }catch (Exception e) {
            log.error("获取paraType表数据异常：" +e.getMessage());
        }
        return pageResult;
    }

    /**
     * 新增参数类型
     * @param SysParameterTypeEntity
     * @return
     */
    @PostMapping("/paraTypes/insertParaType")
    @ApiOperation("新增参数类型")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysParameterType", value = "SysParameterType", required = true, paramType = "SysParameterType")
    })
    public SysParameterType insertParaType(@RequestBody SysParameterType SysParameterTypeEntity){
        try{
            SysParameterTypeEntity.setUpdateTime(TimeHelper.getCurrentTime());
            SysParameterTypeEntity.setParaTypeId(getUUID());
            SysParameterTypeEntity.setParaTypeState("1");
            sysParameterTypeService.insertSysParameterType(SysParameterTypeEntity);
        }catch (Exception e) {
            log.error("新增参数类型信息异常：" + e.getMessage());
        }
        return SysParameterTypeEntity;
    }

    /**
     * 更新参数类型信息
     * @param SysParameterTypeEntity
     * @return
     */
    @PostMapping("/paraTypes/updateParameterType")
    @ApiOperation("更新参数类型信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysParameterType", value = "SysParameterType", required = true, paramType = "SysParameterType")
    })
    public SysParameterType updateParameterType(@RequestBody SysParameterType SysParameterTypeEntity){
        try{
                SysParameterTypeEntity.setUpdateTime(TimeHelper.getCurrentTime());
                sysParameterTypeService.updateSysParameterType(SysParameterTypeEntity);
        }catch (Exception e) {
            log.error("更新参数类型信息异常：" + e.getMessage());
        }
        return SysParameterTypeEntity;
    }

    /**
     * 删除参数类型校验
     * @param paraTypeIds
     * @return
     */
    @PostMapping("/paraType/deleteParaTypesCheck")
    @ApiOperation("删除参数类型校验")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeIds", value = "paraTypeIds", required = true, paramType = "List<String>")
    })
    public Map<String,Object> deleteParaTypesCheck(@RequestBody List<String> paraTypeIds) {
        Map<String, Object> result = new HashMap<>(16);
        try{
            if (paraTypeIds.size() > 0) {
                for (int i = 0; i < paraTypeIds.size(); i++) {
                    SysParameterType sysParameterType = sysParameterTypeService.findByParaTypeId(paraTypeIds.get(i).trim());
                    //根据传来的paraTypeId查询是否有SysParameter实体
                    List<SysParameter> sysParameterList = sysParameterService.getAllParameter(paraTypeIds.get(i).trim(),0,0);
                    if(sysParameterList.isEmpty()){
                        result.put("state",  "0");
                    }else{
                        result.put("msg","请先删除“" + sysParameterType.getParaTypeName() + "”参数类型下的参数！</br> ");
                        result.put("state",  "1");
                    }
                }
            }
        }catch (Exception e) {
            log.error("获取所有平台数据异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 删除参数类型
     * @param paraTypeId
     * @return
     */
    @PostMapping("/paraType/deleteParaTypes")
    @ApiOperation("删除参数类型")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeId", value = "paraTypeId", required = true, paramType = "String")
    })
    public String deleteParaTypes(@RequestParam String paraTypeId) {
        Map<String, Object> sysMap = new HashMap<>(16);
        StringBuilder msg = new StringBuilder();
        int parameterList;
        try{
            parameterList = sysParameterTypeService.findParameterByParaTypeId(paraTypeId);
            if((parameterList > 0)){
                /*sysMap.put("code","0");
                sysMap.put("msg",  "该参数类型下有参数，无法直接删除");*/
                msg.append("该参数类型下有参数，无法直接删除");
            }else{
                sysParameterTypeService.deleteSyncSysParameterType(paraTypeId);
                /*sysMap.put("code","1");
                sysMap.put("msg",  "删除成功");*/
                msg.append("删除成功");
            }
        }catch (Exception e) {
            /*sysMap.put("code","1");
            sysMap.put("msg",  "删除成功");*/
            msg.append("删除失败");
            log.error("删除参数类型异常：" + e.getMessage());
        }
        return msg.toString();
    }

    /**
     * 参数类型名称重复验证
     * @param paraTypeId
     * @param paraTypeName
     * @return
     */
    @GetMapping("/paraType/checkParaTypeName")
    @ApiOperation("参数类型名称重复验证")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeId", value = "paraTypeId", required = true, paramType = "String"),
            @ApiImplicitParam(name = "paraTypeName", value = "paraTypeName", required = true, paramType = "String")
    })
    public String checkParaTypeName(String paraTypeId,String paraTypeName) {
        String flag = "";
        String message = "";
        try {
            flag = sysParameterTypeService.checkParaTypeName(paraTypeId,paraTypeName);
            if(StringHelper.isNotBlack(flag)){
                message = "该参数类型名称已存在！";
            }
        } catch (Exception e) {
            log.error("数类型名称重复验证异常：" + e.getMessage());
        }
        return message;
    }

    /**
     * 获取参数类型树
     * @return
     */
    @GetMapping("/paraType/getTree")
    @ApiOperation("获取参数类型树")
    public List<Map<String, Object>> getTree(){
        List<Map<String, Object>> tree = new ArrayList<>();
        try {
            List<SysParameterType> sysParameterTypes = sysParameterTypeService.sysParameterTypesList(null, null, null);
            for (SysParameterType s : sysParameterTypes) {
                Map<String, Object> map = new HashMap<>(16);
                map.put("id", s.getParaTypeId());
                map.put("title", s.getParaTypeName());
                tree.add(map);
            }
        } catch (Exception e) {
            log.error("获取参数类型树异常：" + e.getMessage());
        }
        return tree;
    }

}
