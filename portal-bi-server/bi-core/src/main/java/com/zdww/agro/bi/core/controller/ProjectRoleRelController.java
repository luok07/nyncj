package com.zdww.agro.bi.core.controller;

import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.entity.Dashboard;
import com.zdww.agro.bi.core.entity.ProjectRoleRel;
import com.zdww.agro.bi.core.service.DashboardService;
import com.zdww.agro.bi.core.service.ProjectRoleRelService;
import com.zdww.agro.bi.core.service.ProjectService;
import com.zdww.agro.bi.core.vo.*;
import com.zdww.agro.manager.client.DataSyncClient;
import com.zdww.agro.manager.client.SysAccountClient;
import com.zdww.agro.manager.client.SysRoleClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;

import java.util.*;


@RestController
@Tag(name = "项目管理API")
@RequestMapping(path = "/easysight/biz/v1/projectRoleRel")
public class ProjectRoleRelController extends BaseController{

    @Autowired
    private ProjectRoleRelService projectRoleRelService;
    @Autowired
    private SysAccountClient sysAccountClient;
    @Autowired
    private SysRoleClient sysRoleClient;
    @Autowired
    private DashboardService dashboardService;
    @Autowired
    private ProjectService projectService;

    @Operation(summary = "查询所有应用")
    @GetMapping(path = "/getApplicationInfoList")
    public ResultEntity getApplicationInfoList() {
        return returnSuccess(sysAccountClient.getApplicationInfoList());
    }

    @Operation(summary = "通过应用查询角色")
    @GetMapping(path = "/getRoleByApp")
    public ResultEntity getRoleByApp(@RequestParam("appCode")String appCode) {
        return returnSuccess(sysRoleClient.getRoleByApp(appCode));
    }

    @Operation(summary = "编辑时获取项目中设置的应用与角色")
    @GetMapping(path = "/getAppRoleRel")
    public ResultEntity getAppRoleRel(@RequestParam("projectId")String projectId) {
        List<ProjectRoleRelVO> projectRoleRelVOList = projectRoleRelService.getAppRoleRel(projectId);
        List<ProjectRoleRelVO2> projectRoleRelVO2s = new ArrayList<>();
        if(!CollectionUtils.isEmpty(projectRoleRelVOList)){
            for(ProjectRoleRelVO projectRoleRelVO : projectRoleRelVOList){
                List<Map<String,Object>> roleList = sysRoleClient.getRoleByApp(projectRoleRelVO.getAppCode());
                ProjectRoleRelVO2 projectRoleRelVO2 = new ProjectRoleRelVO2();
                projectRoleRelVO2.setId(projectRoleRelVO.getId());
                projectRoleRelVO2.setProjectId(projectRoleRelVO.getProjectId());
                projectRoleRelVO2.setAppCode(projectRoleRelVO.getAppCode());
                projectRoleRelVO2.setRoleId(projectRoleRelVO.getRoleId());
                projectRoleRelVO2.setRoleList(roleList);
                projectRoleRelVO2s.add(projectRoleRelVO2);
            }
        }
        return returnSuccess(projectRoleRelVO2s);
    }

    @Operation(summary = "保存项目、应用与角色关系")
    @PostMapping(path = "/saveAppRole")
    public ResultEntity saveAppRole(@RequestBody List<Map<String,String>> appRoleList) {
        if(!CollectionUtils.isEmpty(appRoleList)){
            String projectId = appRoleList.get(0).get("projectId");
            List<ProjectRoleRelVO> projectRoleRelVOList = projectRoleRelService.getAppRoleRel(projectId);
            List<ProjectRoleRel> projectRoleRels = new ArrayList<>();
            for(Map<String,String> map : appRoleList){
                ProjectRoleRel projectRoleRel = new ProjectRoleRel();
                String id = map.get("id").equals("") ? "0" : map.get("id");
                projectRoleRel.setId(Long.parseLong(id));
                projectRoleRel.setAppCode(map.get("appCode"));
                projectRoleRel.setRoleId(map.get("roleId"));
                projectRoleRel.setProjectId(Long.parseLong(map.get("projectId")));
                projectRoleRels.add(projectRoleRel);
                try{
                    if(id.equals("0")){
                        projectRoleRelService.saveAppRoleRel(projectRoleRel);
                    }else{
                        projectRoleRelService.updateAppRoleRel(projectRoleRel);
                    }
                }catch (BusinessException b){
                    return returnFail(b.getMessage());
                }

            }
            if(projectRoleRels.size() != projectRoleRelVOList.size()){
                for(ProjectRoleRelVO projectRoleRelVO : projectRoleRelVOList){
                    boolean flag = true;
                    for(ProjectRoleRel projectRoleRel : projectRoleRels){
                        if(projectRoleRelVO.getId().equals(projectRoleRel.getId())){
                            flag = false;
                        }
//                        if(projectRoleRelVO.getId() == projectRoleRel.getId()){
//                            flag = false;
//                        }
                    }
                    if(flag){
                        projectRoleRelService.removeById(projectRoleRelVO.getId());
                    }
                }
            }
        }
        return returnSuccess("保存成功");
    }


    @Operation(summary = "通过用户id获取用户所属应用及角色下的项目图表")
    @GetMapping(path = "/getEcharts")
    public ResultEntity getEcharts(@RequestParam("userAcctId")String userAcctId, @RequestParam("dashboardType")String dashboardType) {
        Set<Long> hashSet = new HashSet<Long>();
        List<Map<String,Object>> roleList = sysRoleClient.getRoleByUserId(userAcctId);
        for(Map map : roleList){
            ProjectRoleRelVO projectRoleRelVO= projectRoleRelService.getProjectByRoleId(map.get("appCode").toString(),map.get("roleId").toString());
            if(projectRoleRelVO != null && projectRoleRelVO.getProjectId() != null){
                List<DashboardVO> dashboardvos = dashboardService.getByProjectId(projectRoleRelVO.getProjectId(), dashboardType);
                if(!CollectionUtils.isEmpty(dashboardvos)){
                    for(DashboardVO dashboardVO : dashboardvos){
                        hashSet.add(dashboardVO.getId());
                    }
                }
            }
        }
        return returnSuccess(hashSet);
    }

    /**
     * 内蒙古演示demo用
     * @param userAcctId
     * @param dashboardType
     * @return
     */
    @Operation(summary = "通过用户id获取用户所属应用及角色下的项目图表")
    @GetMapping(path = "/getEchartsDemo")
    public ResultEntity getEchartsDemo(@RequestParam("userAcctId")String userAcctId, @RequestParam("dashboardType")String dashboardType, NativeWebRequest webRequest) {
        Set<Long> hashSet = new HashSet<Long>();
        List<ProjectVO> projectVOList = projectService.findList("",null,userAcctId,null,false,webRequest);
        for(ProjectVO projectVO : projectVOList){
            List<DashboardVO> dashboardvos = dashboardService.getByProjectId(projectVO.getId(), dashboardType);
            if(!CollectionUtils.isEmpty(dashboardvos)){
                for(DashboardVO dashboardVO : dashboardvos){
                    hashSet.add(dashboardVO.getId());
                }
            }
        }
        return returnSuccess(hashSet);
    }

    @Operation(summary = "获取月度点击量数据")
    @GetMapping(path = "/getMonthClick")
    public ResultEntity getMonthClick(String appCode) {
        List<Map<String,Object>> list = projectRoleRelService.getMonthClick(appCode);
        return returnSuccess(list);
    }

    @Operation(summary = "获取cpu使用率数据")
    @GetMapping(path = "/getCpuUseRate")
    public ResultEntity getCpuUseRate(String appCode) {
        List<Map<String,Object>> list = projectRoleRelService.getCpuUseRate(appCode);
        return returnSuccess(list);
    }

    @Operation(summary = "获取cpu使用率数据")
    @GetMapping(path = "/getAppUseRank")
    public ResultEntity getAppUseRank(String appCode) {
        List<Map<String,Object>> list = projectRoleRelService.getAppUseRank(appCode);
        return returnSuccess(list);
    }

    @Operation(summary = "获取首页标签数据")
    @GetMapping(path = "/getLabelData")
    public ResultEntity getLabelData() {
        return returnSuccess(projectRoleRelService.getLabelData());
    }

}
