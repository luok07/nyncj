package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysAccess;
import com.zdww.agro.manager.model.SysPlatformInfo;
import com.zdww.agro.manager.service.SysAccessService;
import com.zdww.agro.manager.service.SysPlatformInfoService;
import com.zdww.agro.manager.utils.StringHelper;
import com.zdww.agro.manager.utils.TimeHelper;
import com.zdww.agro.manager.utils.UUIDTool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/6/6.
 *
 * 数据资源管理 - 系统管理 - 接入管理
 *
 * @author yj
 */
@RestController
public class SysAccessController {
    private Logger logger = LoggerFactory.getLogger(SysAccessController.class);

    @Resource(name = "sysAccessServiceImpl")
    private SysAccessService sysAccessService;

    @Resource(name = "sysPlatformInfoServiceImpl")
    private SysPlatformInfoService sysPlatformInfoService;


    /**
     * 获取SysAccess列表信息
     * @param appCode
     * @param pageSize
     * @param page
     * @return
     * @throws Exception
     */
    @GetMapping(value = "/access/accessList")
    public PageResult accessList(String appCode, int pageSize, int page){
        PageResult pageResult = new PageResult();
        try {
            List<SysAccess> accessList = sysAccessService.accessList(appCode, pageSize, page * pageSize);
            pageResult.setData(accessList);
            List<SysAccess> accessCountList = sysAccessService.accessList(appCode, 0, 0);
            pageResult.setTotalCount(accessCountList.size());
        } catch (Exception e) {
            logger.error("获取SysAccess表数据异常：" + e.getMessage());
        }
        return pageResult;
    }

    /**
     * 新建客户端信息
     * @param sysAccess
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/access/accessAdd")
    public SysAccess accessAdd(@RequestBody SysAccess sysAccess) throws Exception {
        try {
            if(sysAccess != null){
                /*if (!StringHelper.isNotBlack(sysAccess.getClientId())){
                    sysAccess.setClientId(UUIDTool.getUUID());
                }*/
                sysAccess.setState("1");
                sysAccess.setCreateTime(TimeHelper.getCurrentTime());
                sysAccess.setAutoapprove("true");
                sysAccessService.insertSysAccess(sysAccess);
            }
        }catch (Exception e) {
            logger.error("新增客户端信息异常：" + e.getMessage());
        }
        return sysAccess;
    }

    /**
     * 删除客户端信息
     * @param groupId
     * @return
     */
    @PostMapping("/access/deleteSysAccess")
    public Map<String,Object> deleteSysAccess(@RequestBody List<String> groupId) {
        Map<String, Object> result = new HashMap<>(16);
        try{
            if (groupId.size() > 0) {
                for (int i = 0; i < groupId.size(); i++) {
                    SysAccess sysAccess = sysAccessService.findByClientId(groupId.get(i).trim());
                    sysAccessService.deleteSysAccess(sysAccess);
                    result.put("msg",  "删除成功");
                }
            }else{
                result.put("msg", "删除失败");
            }
        }catch (Exception e) {
            logger.error("删除数据异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 编辑客户端信息
     * @param sysAccess
     * @param clientId
     * @return
     */
    @PostMapping("/access/updateSysAccess/{clientId}")
    public SysAccess updateSysAccess(@RequestBody SysAccess sysAccess, @PathVariable String clientId){
        try {
            if (sysAccess != null) {
                sysAccess.setCreateTime(TimeHelper.getCurrentTime());
                sysAccess.setAutoapprove("true");
                sysAccessService.editSysAccess(sysAccess);
            }
        }catch (Exception e) {
            logger.error("编辑客户端信息异常：" + e.getMessage());
        }
        return sysAccess;
    }

    /**
     * 生成客户端id和密码
     * @return
     */
    @PostMapping(value = "/access/generationCoding")
    public Map<String,Object> generationCoding() {
        Map<String, Object> result = new HashMap<>(16);
        try{
            //自动生成6位的UUid作为客户端Id
            String clientId = UUIDTool.generateShortUuid();
            //自动生成32位的UUid拼装作为客户端密码
            String clientSecret = "{noop}" + UUIDTool.getUUID();
            result.put("state","1");
            result.put("clientId",clientId);
            result.put("clientSecret",clientSecret);
        }catch (Exception e) {
            result.put("state","0");
            result.put("error","生成ID异常");
            logger.error("生成ID异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 检查接入的平台是否重复
     * @param platformName
     * @return
     */
    @GetMapping("/access/checkPlatformId")
    public boolean checkPlatformId(String platformName,String clientId){
        boolean flag=false;
        try {
            Integer integer = sysAccessService.checkPlatformId(platformName,clientId);
            if (integer>0){
                flag=true;
            }
        } catch (Exception e) {
            logger.error("检查接入的平台是否重复异常：" + e.getMessage(),e);
        }
        return flag;
    }


    /**
     * 将接入管理实体类转为map集合
     * @param sysAccess
     * @return
     */
    private Map<String, Object> addPutMap(SysAccess sysAccess) {
        Map<String, Object> accessAndPlatMap = new HashMap<>(16);
        accessAndPlatMap.put("clientId", sysAccess.getClientId());
        accessAndPlatMap.put("resourceIds", sysAccess.getResourceIds());
        accessAndPlatMap.put("clientSecret", sysAccess.getClientSecret());
        String scope = sysAccess.getScope();
        String[] arrayScope = scope.split(",");
        accessAndPlatMap.put("scope", arrayScope);
        String authorizedGrantTypes = sysAccess.getAuthorizedGrantTypes();
        String[] arrayAuthorizedGrantTypes = authorizedGrantTypes.split(",");
        accessAndPlatMap.put("authorizedGrantTypes",arrayAuthorizedGrantTypes );

        accessAndPlatMap.put("webServerRedirectUri", sysAccess.getWebServerRedirectUri());
        accessAndPlatMap.put("authorities", sysAccess.getAuthorities());
        accessAndPlatMap.put("accessTokenValidity", sysAccess.getAccessTokenValidity());
        accessAndPlatMap.put("refreshTokenValidity", sysAccess.getRefreshTokenValidity());
        accessAndPlatMap.put("additionalInformation", sysAccess.getAdditionalInformation());

        accessAndPlatMap.put("autoapprove", sysAccess.getAutoapprove());
        accessAndPlatMap.put("appCode", sysAccess.getAppCode());
        accessAndPlatMap.put("state", sysAccess.getState());
        accessAndPlatMap.put("createTime", sysAccess.getCreateTime());
        accessAndPlatMap.put("userName", sysAccess.getUserName());
        accessAndPlatMap.put("tokenUrl", sysAccess.getTokenUrl());
        accessAndPlatMap.put("checkTokenUrl", sysAccess.getCheckTokenUrl());
        accessAndPlatMap.put("getUserUrl", sysAccess.getGetUserUrl());
        return accessAndPlatMap;
    }

    @GetMapping("/access/getClientInfo")
    public SysAccess getClientInfo(String clientId){
        SysAccess sysAccess=new SysAccess();
        try {
            sysAccess = sysAccessService.findByClientId(clientId);
        } catch (Exception e) {
            logger.error("获取第三方系统接入信息异常：" + e.getMessage(),e);
        }
        return sysAccess;
    }
}
