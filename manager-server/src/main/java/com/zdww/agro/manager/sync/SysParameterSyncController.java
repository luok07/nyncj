package com.zdww.agro.manager.sync;

import com.zdww.agro.manager.model.SysParameter;
import com.zdww.agro.manager.model.SysParameterType;
import com.zdww.agro.manager.service.SysConfigureService;
import com.zdww.agro.manager.service.SysParameterService;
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

/**
 * @author fqc
 * @date 2021/8/4 17:03
 *
 * 数据资源管理 - 系统管理 - 参数管理
 */
@RestController
public class SysParameterSyncController {

    private Logger log = LoggerFactory.getLogger(SysParameterSyncController.class);

    @Resource(name = "sysParameterServiceImpl")
    private SysParameterService sysParameterService;

    @Resource(name = "sysConfigureServiceImpl")
    private SysConfigureService sysConfigureService;

    public static final  String STATE = "state";

    /********************************第三方接口*********************************************/
    /**
     * 批量增加或更改参数信息
     * @param paramsMap
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/batchInsertOrUpdatePara")
    @ApiOperation("批量增加或更改参数信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map"),
    })
    public Map<String,Object> batchInsertOrUpdatePara(@RequestBody JSONObject paramsMap) throws Exception {
        Map<String,Object> sysMap = new HashMap<>();
        SysParameter sysParameter = new SysParameter();
        try {
            String createDate = paramsMap.getString("createDate");
            List<Map<String,Object>> parameterList = (List<Map<String, Object>>) paramsMap.get("dataList");
            for (int i = 0;i <= parameterList.size();i++){
                Map<String,Object> map = parameterList.get(i);
                sysParameter.setParaId((String) map.get("paraId"));
                sysParameter.setParaTypeId((String) map.get("paraTypeId"));
                sysParameter.setParaName((String) map.get("paraName"));
                String paraName = (String) map.get("paraName");
                sysParameter.setParaSeq((Integer) map.get("paraSeq"));
                int paraSize = sysParameterService.getParameter((String) map.get("paraTypeId"));
                paraSize = paraSize + 1;
                if (paraSize < 10){
                    sysParameter.setParaCode(paraName +"00"+ paraSize);
                }else if(paraSize > 99){
                    sysParameter.setParaCode(paraName + paraSize);
                }else{
                    sysParameter.setParaCode(paraName +"0"+ paraSize);
                }
                sysParameter.setParaCode(paraName + paraSize);
                sysParameter.setUpdateTime(createDate);
                sysParameter.setParaState("1");
                sysParameterService.insertSysParameter(sysParameter);
                Map<String,Object> temp = sysParameterService.getOneParameterSync((String) map.get("paraId"));
                if(temp.size() > 0 || temp != null){
                    sysParameterService.updateSysParameter(sysParameter);
                    sysMap.put("code","1");
                    sysMap.put("msg","编辑参数成功");
                }else{
                    sysParameterService.insertSysParameter(sysParameter);
                    sysMap.put("code","1");
                    sysMap.put("msg","新增参数成功");
                }
            }
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增或编辑参数失败");
            log.error("新增参数异常：" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 获取参数列表信息
     * @param paraTypeId
     * @param createDate 创建日期
     * @return
     * @throws Exception
     */
    @GetMapping("/paras/parasSyncList")
    @ApiOperation("获取参数列表信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraTypeId", value = "paraTypeId", required = true, paramType = "string"),
            @ApiImplicitParam(name = "createDate", value = "createDate", required = true, paramType = "String")

    })
    public List<Map<String,Object>> parasSyncList(String paraTypeId,String createDate) {
        List<Map<String,Object>> sysParameterList = null;
        try {
            sysParameterList = sysParameterService.getSyncAllParameter(paraTypeId,createDate);
        }catch (Exception e) {
            log.error("获取参数列表数据异常：" + e.getMessage());
        }
        return sysParameterList;
    }

    /**
     * 新建参数
     * @param paramsMap
     * @return
     */
    @PostMapping("/paras/insertSyncPara")
    @ApiOperation("新建参数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map")
    })
    public Map<String,Object> insertSyncPara(@RequestBody JSONObject paramsMap) {
        Map<String,Object> sysMap = new HashMap<>();

        try {
            String paraId = paramsMap.getString("paraId");
            String paraTypeId = paramsMap.getString("paraTypeId");
            String paraName = paramsMap.getString("paraName");
            int paraSeq = paramsMap.getInt("paraSeq");
            SysParameter sysParameter = new SysParameter();
            sysParameter.setParaId(paraId);
            sysParameter.setParaTypeId(paraTypeId);
            int paraSize = sysParameterService.getParameter(paraTypeId);
            sysParameter.setParaCode(paraName + paraSize);
            sysParameter.setParaName(paraName);
            sysParameter.setParaSeq(paraSeq);
            sysParameter.setUpdateTime(TimeHelper.getCurrentTime());
            sysParameter.setParaState("1");
            sysParameterService.insertSysParameter(sysParameter);
            sysMap.put("code","1");
            sysMap.put("msg","新增参数成功");
        } catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg","新增参数失败");
            log.error("新建参数异常" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 更新参数信息
     * @param paramsMap
     * @return
     */
    @PostMapping("/paras/updateSyncParameter")
    @ApiOperation("更新参数信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paramsMap", value = "paramsMap", required = true, paramType = "Map")
    })
    public Map<String,Object> updateSyncParameter(@RequestBody JSONObject paramsMap){
        Map<String,Object> sysMap = new HashMap<>();
        try {
            String paraId = paramsMap.getString("paraId");
            String paraTypeId = paramsMap.getString("paraTypeId");
            String paraCode = paramsMap.getString("paraCode");
            String paraName = paramsMap.getString("paraName");
            int paraSeq = paramsMap.getInt("paraSeq");
            SysParameter sysParameter = new SysParameter();
            sysParameter.setParaId(paraId);
            sysParameter.setParaTypeId(paraTypeId);
            sysParameter.setParaCode(paraCode);
            sysParameter.setParaName(paraName);
            sysParameter.setParaSeq(paraSeq);
            sysParameter.setUpdateTime(TimeHelper.getCurrentTime());
            sysParameter.setParaState("1");
            sysParameterService.updateSysParameter(sysParameter);
            sysMap.put("code","1");
            sysMap.put("msg","编辑参数成功");
        }catch (Exception e){
            sysMap.put("code","1");
            sysMap.put("msg","编辑参数失败");
            log.error("更新参数异常" + e.getMessage());
        }
        return sysMap;
    }

    /**
     * 删除参数
     * @param paraId
     * @return
     */
    @PostMapping("/paras/deleteSyncPara")
    @ApiOperation("删除参数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "paraId", value = "paraId", required = true, paramType = "String")
    })
    public Map<String,Object> deleteSyncPara(@RequestBody String paraId) {
        Map<String, Object> sysMap = new HashMap<>(16);
        try{
            sysParameterService.deleteSyncPara(paraId);
            sysMap.put("code","1");
            sysMap.put("msg",  "删除成功");
        }catch (Exception e) {
            sysMap.put("code","0");
            sysMap.put("msg",  "删除失败");
            log.error("删除参数异常：" + e.getMessage());
        }
        return sysMap;
    }
}
