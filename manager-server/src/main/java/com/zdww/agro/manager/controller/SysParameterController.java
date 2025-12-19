package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysConfig;
import com.zdww.agro.manager.model.SysParameter;
import com.zdww.agro.manager.model.SysParameterType;
import com.zdww.agro.manager.service.SysConfigureService;
import com.zdww.agro.manager.service.SysParameterService;
import com.zdww.agro.manager.utils.PinYinUtil;
import com.zdww.agro.manager.utils.StringHelper;
import com.zdww.agro.manager.utils.TimeHelper;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;

/**
 * Created by yj on 2018/3/22.
 *
 * @author yj
 *
 * 数据资源管理 - 系统管理 - 参数管理
 */
@RestController
public class SysParameterController {

    private Logger log = LoggerFactory.getLogger(SysParameterController.class);

    @Resource(name = "sysParameterServiceImpl")
    private SysParameterService sysParameterService;

    @Resource(name = "sysConfigureServiceImpl")
    private SysConfigureService sysConfigureService;

    public static final  String STATE = "state";
    /**
     * 获取参数列表信息
     * @param paraTypeId
     * @return
     * @throws Exception
     */
    @GetMapping("/paras/parasList")
    @ApiOperation("获取参数列表信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeId", value = "paraTypeId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "int"),
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "int"),

    })
    public PageResult parasList(String paraTypeId,int page,int pageSize) {
        List<SysParameter> sysParameterList = null;
        PageResult pageResult = new PageResult();
        try {
            List<SysParameter> totalCount = sysParameterService.getAllParameter(paraTypeId,0,0);
            pageResult.setData(sysParameterService.getAllParameter(paraTypeId,pageSize,page * pageSize));
            pageResult.setTotalCount(totalCount.size());
        }catch (Exception e) {
            log.error("获取列表信息数据异常：" + e.getMessage());
        }
        return pageResult;
    }
    /**
     * 获取sys_parameter表数据
     * @param pageSize
     * @param page
     * @param paraName
     * @return
     */
    @GetMapping("/paras")
    @ApiOperation("获取sys_parameter表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "int"),
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "int"),
            @ApiImplicitParam(name = "paraName", value = "paraName", required = true, paramType = "string"),
            @ApiImplicitParam(name = "paraTypeId", value = "paraTypeId", required = true, paramType = "string")
    })
    public PageResult paras(int pageSize, int page, String paraName, String paraTypeId) {
        PageResult pageResult = new PageResult();
        if(StringHelper.isNotBlack(paraName)){
            pageResult.setData(sysParameterService.sysParametersList(pageSize, page * pageSize, paraName,paraTypeId));
            pageResult.setTotalCount(sysParameterService.sysParameterSize(pageSize, page * pageSize, paraName,paraTypeId));
        }else{
            pageResult.setData(sysParameterService.sysParametersListById(pageSize, page * pageSize, paraTypeId));
            pageResult.setTotalCount(sysParameterService.sysParameterSizeById(pageSize, page * pageSize, paraTypeId));
        }
        log.debug("The method is ending");
        return pageResult;
    }

    /**
     * 新建参数
     * @param sysParameter
     * @return
     */
    @PostMapping("/paras/insertPara")
    @ApiOperation("新建参数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysParameter", value = "SysParameter", required = true, paramType = "SysParameter")
    })
    public SysParameter insertPara(@RequestBody SysParameter sysParameter) {
        try {
            if(sysParameter != null){
                sysParameter.setUpdateTime(TimeHelper.getCurrentTime());
                sysParameter.setParaId(getUUID());
                sysParameter.setParaState("1");
                sysParameterService.insertSysParameter(sysParameter);
            }
        } catch (Exception e) {
            log.error("新建参数异常" + e.getMessage());
        }
        return sysParameter;
    }

    /**
     * 更新参数信息
     * @param sysParameter
     * @return
     */
    @PostMapping("/paras/updateParameter")
    @ApiOperation("更新参数信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysParameter", value = "SysParameter", required = true, paramType = "SysParameter")
    })
    public SysParameter updateParameter(@RequestBody SysParameter sysParameter){
        try {
            sysParameter.setUpdateTime(TimeHelper.getCurrentTime());
            sysParameterService.updateSysParameter(sysParameter);
        }catch (Exception e){
            log.error("更新参数异常" + e.getMessage());
        }
        return sysParameter;
    }

    /**
     * 删除参数校验
     * @param groupId
     * @return
     */
    @PostMapping("/paras/deleteParasCheck")
    @ApiOperation("删除参数校验")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "groupId", value = "groupId", required = true, paramType = "List<String>")
    })
    public Map<String,Object> deleteParasCheck(@RequestBody List<String> groupId) {
        Map<String, Object> result = new HashMap<>(16);
        try{
            if (groupId.size() > 0) {
                for (int i = 0; i < groupId.size(); i++) {
                    List<SysConfig> sysConfig = sysConfigureService.findByParaId(groupId.get(i).trim());
                    SysParameter sysParameter = sysParameterService.findByParaId(groupId.get(i).trim());
                    //判断该参数下是否有配置资源，null表示没有，直接删除
                    if(sysConfig != null && sysConfig.size() > 0){
                        result.put("msg",  "请先删除参数" + sysParameter.getParaName() + "下的配置资源！");
                        result.put(STATE,  "1");
                    }else{
                        result.put(STATE,  "0");
                    }
                }
            }
        }catch (Exception e) {
            log.error("删除参数校验异常：" + e.getMessage());
        }
        return result;
    }
    /**
     * 删除参数
     * @param paraId
     * @return
     */
    @PostMapping("/paras/deleteParas")
    @ApiOperation("删除参数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraId", value = "paraId", required = true, paramType = "String")
    })
    public Map<String,Object> deleteParas(@RequestParam String paraId) {
        Map<String, Object> sysMap = new HashMap<>(16);
        try{
            sysParameterService.deleteSyncPara(paraId);
            sysMap.put("flag","1");
            sysMap.put("msg",  "删除成功");
        }catch (Exception e) {
            sysMap.put("flag","0");
            sysMap.put("msg",  "删除失败");
            log.error("删除参数异常：" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 检测参数名是否重复
     * @param paraName
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/paras/paraNameRepeatCheck", produces = "text/plain;charset=utf-8")
    @ApiOperation("检测参数名是否重复")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeId", value = "paraTypeId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "paraId", value = "paraId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "paraName", value = "paraName", required = true, paramType = "string")
    })
    public String paraNameRepeatCheck(@RequestParam(value = "paraTypeId") String paraTypeId, @RequestParam(value = "paraId") String paraId, @RequestParam(value = "paraName") String paraName) {
        String msg = "";
        try {
            if (StringHelper.isNotBlack(paraName)) {
                String firstSpell = PinYinUtil.getFirstSpell(paraName);
                SysParameter sysParameter = sysParameterService.getParameterByCode(paraTypeId, paraId, firstSpell);
                if ((sysParameter != null) && firstSpell.equals(sysParameter.getParaCode())) {
                    msg += "该参数名对应的参数编码已经存在,请重新输入";
                } else {
                    msg += "1";
                }
            }

        } catch (Exception e) {
            log.error("检测参数名是否重复异常：" + e.getMessage());
        }
        return msg;
    }

    /**
     * 获取表字段类型参数
     * @return
     * @throws Exception
     */
    @GetMapping("/paras/getFieldTypeList")
    @ApiOperation("通过参数类型名称获取参数")
    public List<Map<String, Object>> getFieldTypeList(String paraTypeName) throws Exception {
        List<Map<String, Object>> fieldTypeList = null;
        try {
            fieldTypeList = sysParameterService.getFieldTypeList(paraTypeName);
        } catch (Exception e) {
            log.error("通过参数类型名称获取参数异常：" + e.getMessage());
        }
        return fieldTypeList;
    }

    /**
     * 根据参数类型ID和参数code,获取参数信息
     * @return
     * @throws Exception
     */
    @GetMapping("/paras/getParaByTypeAndCode")
    @ApiOperation("根据参数类型ID和参数code,获取参数信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeId", value = "paraTypeId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "paraCode", value = "paraCode", required = true, paramType = "string")
    })
    public SysParameter getParaByTypeAndCode(String paraTypeId, String paraCode) throws Exception {
        SysParameter sysParameter = null;
        try {
            sysParameter = sysParameterService.getParameterByCode(paraTypeId, null, paraCode);
        } catch (Exception e) {
            log.error("获取表字段类型参数异常：" + e.getMessage());
        }
        return sysParameter;
    }

}
