package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysConfig;
import com.zdww.agro.manager.model.SysParameter;
import com.zdww.agro.manager.service.SysConfigureService;
import com.zdww.agro.manager.service.SysParameterService;
import com.zdww.agro.manager.service.SysParameterTypeService;
import com.zdww.agro.manager.service.SysPlatformInfoService;
import com.zdww.agro.manager.utils.Contants;
import com.zdww.agro.manager.utils.TimeHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

import static com.zdww.agro.manager.utils.UUIDTool.getUUID;

/**
 * Created by yj on 2018/4/8.
 *
 * @author yj
 *
 * 数据资源管理 - 系统管理 - 配置管理
 */
@RestController
public class SysConfigureController {
    private Logger logger = LoggerFactory.getLogger(SysConfigureController.class);

    @Resource(name = "sysConfigureServiceImpl")
    private SysConfigureService sysConfigureService;

    @Resource(name = "sysPlatformInfoServiceImpl")
    private SysPlatformInfoService sysPlatformInfoService;

    @Resource(name = "sysParameterTypeServiceImpl")
    private SysParameterTypeService sysParameterTypeService;

    @Resource(name = "sysParameterServiceImpl")
    private SysParameterService sysParameterService;

    /**
     * 获取配置管理分页数据
     * @param platformId
     * @param pageSize
     * @param page
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/configure/configureList")
    public PageResult getConfigureList(String platformId, String paraTypeId, String paraId, int pageSize, int page) throws Exception{
        PageResult pageResult = new PageResult();
        try {
            List<Map<String, Object>> configList = sysConfigureService.configureList(platformId, paraTypeId, paraId, pageSize, page * pageSize);
            pageResult.setData(configList);
            pageResult.setTotalCount(sysConfigureService.configureSize(platformId, paraTypeId, paraId));
        }catch (Exception e) {
            logger.error("分页查询configure表数据异常" + e.getMessage());
        }
        return pageResult;
    }

    /**
     * 新增配置信息
     * @param sysConfig
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/configure/addConfigure")
    public SysConfig addConfigure(@RequestBody SysConfig sysConfig) throws Exception{
        try {
            sysConfig.setState("1");
            sysConfig.setCreateTime(TimeHelper.getCurrentTime());
            SysParameter sysParameter = sysParameterService.findByParaId(sysConfig.getParaId());
            sysConfig.setParaCode(sysParameter.getParaCode());
            sysConfig.setConfigId(getUUID());
            sysConfigureService.addConfig(sysConfig);
        }catch (Exception e){
            logger.error("新增配置信息异常：" + e.getMessage());
        }
        return sysConfig;
    }

    /**
     * 编辑配置信息
     * @param sysConfig
     * @param configId
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/configure/configureEdit{configId}")
    public SysConfig configureEdit(@RequestBody SysConfig sysConfig, @PathVariable(value = "configId") String configId) throws Exception {
        try {
            if(configId.equals(sysConfig.getConfigId())){
                sysConfig.setCreateTime(TimeHelper.getCurrentTime());
                sysConfigureService.editConfig(sysConfig);
            }
        }catch (Exception e){
            logger.error("编辑配置信息异常：" + e.getMessage());
        }
        return sysConfig;
    }
    /**
     * 启用配置信息
     * @param groupId
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/configure/configureStart", produces = "text/plain;charset=UTF-8")
    public String configureStart(@RequestBody List<String> groupId) throws Exception {
        String msg = "";
        try {
            if (groupId.size() > 0) {
                for (int i = 0; i < groupId.size(); i++) {
                    SysConfig sysConfig = sysConfigureService.findByConfigId(groupId.get(i).trim());
                    if (Contants.CONFIG_START.equals(sysConfig.getState())) {
                        msg += "该数据已经启用！   </br>   ";
                    }else if (Contants.CONFIG_STOP.equals(sysConfig.getState())) {
                        sysConfigureService.startConfig(groupId.get(i).trim());
                        msg += "该数据启用成功！   </br>   ";
                    }
                }
            }
        }catch (Exception e) {
            msg += "启用配置信息失败！";
            logger.error("启用配置信息异常：" + e.getMessage());
        }
        return msg;
    }

    /**
     * 停用配置信息
     * @param groupId
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/configure/configureStop", produces = "text/plain;charset=UTF-8")
    public String configureStop(@RequestBody List<String> groupId) throws Exception {
        String msg = "";
        try {
            if (groupId.size() > 0) {
                for (int i = 0; i < groupId.size(); i++) {
                    SysConfig sysConfig = sysConfigureService.findByConfigId(groupId.get(i).trim());
                    if (Contants.CONFIG_STOP.equals(sysConfig.getState())) {
                        msg += "该数据已经停用！   </br>   ";
                    }else if (Contants.CONFIG_START.equals(sysConfig.getState())) {
                        sysConfigureService.stopConfig(groupId.get(i).trim());
                        msg += "该数据停用成功！   </br>   ";
                    }
                }
            }
        }catch (Exception e) {
            msg += "停用配置信息失败！";
            logger.error("停用配置信息异常：" + e.getMessage());
        }
        return msg;
    }

    /**
     * 删除配置信息
     * @param groupId
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/configure/configureDelete")
    public List<String> configureDelete(@RequestBody List<String> groupId) throws Exception {
        sysConfigureService.deleteConfig(groupId);
        return groupId;
    }

    /**
     * 查询配置图片是否唯一
     * @param configId
     * @param platformId
     * @param paraId
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/configure/dataRepeatCheck", produces = "text/plain;charset=UTF-8")
    public String dataRepeatCheck(@RequestParam(value = "configId") String configId, @RequestParam(value = "platformId") String platformId, @RequestParam(value = "paraId") String paraId) throws Exception{
        String msg = "";
        try {
            SysConfig sysConfig = sysConfigureService.repeatCheck(configId, platformId, paraId);
            if (sysConfig != null) {
                SysParameter sysParameter = sysParameterService.findByParaId(sysConfig.getParaId());
                msg += "该平台的" + sysParameter.getParaName() + "已经上传,不能重复上传！";
            }
        } catch (Exception e) {
            logger.error("查询配置图片是否唯一出现异常：" + e.getMessage());
        }
        return msg;
    }

    /**
     * 查询配置图片paraCode
     * @param paraId
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/configure/getParaCodeByParaId", produces = "text/plain;charset=UTF-8")
    public String getParaCodeByParaId(@RequestParam(value = "paraId") String paraId) throws Exception{
        String paraCode = "";
        try{
            SysParameter sysParameter = sysParameterService.findByParaId(paraId);
            if(sysParameter != null){
                paraCode = sysParameter.getParaCode();
            }
        }catch (Exception e) {
            logger.error("查询配置图片paraCode出现异常：" + e.getMessage());
        }
        return paraCode;
    }


}
