package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.dto.DashboardComponentReleaseDTO;
import com.zdww.agro.bi.core.entity.ProjectRoleRel;
import com.zdww.agro.bi.core.mapper.ProjectRoleRelMapper;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.ProjectRoleRelVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class ProjectRoleRelService extends BasicServiceImpl<ProjectRoleRelMapper, ProjectRoleRel>{

    @Autowired
    private ProjectRoleRelMapper projectRoleRelMapper;

    public ProjectRoleRelVO saveAppRoleRel(ProjectRoleRel projectRoleRel) throws BusinessException{
        QueryWrapper<ProjectRoleRel> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("app_code",projectRoleRel.getAppCode());
        queryWrapper.eq("role_id",projectRoleRel.getRoleId());
        ProjectRoleRel projectRoleRels = projectRoleRelMapper.selectOne(queryWrapper);
        Map<String,Object> appMap = projectRoleRelMapper.getAppByCode(projectRoleRel.getAppCode());
        Map<String,Object> roleMap = projectRoleRelMapper.getRoleById(projectRoleRel.getRoleId());
        if(projectRoleRels != null){
            throw new BusinessException("应用("+appMap.get("appName")+")下的角色("+roleMap.get("roleName")+")已创建了图表");
        }
        this.save(projectRoleRel);
        return BeanUtils.copy(projectRoleRel, ProjectRoleRelVO.class);
    }

    public ProjectRoleRelVO updateAppRoleRel(ProjectRoleRel projectRoleRel)throws BusinessException{
        QueryWrapper<ProjectRoleRel> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("app_code",projectRoleRel.getAppCode());
        queryWrapper.eq("role_id",projectRoleRel.getRoleId());
        ProjectRoleRel projectRoleRels = projectRoleRelMapper.selectOne(queryWrapper);
        Map<String,Object> appMap = projectRoleRelMapper.getAppByCode(projectRoleRel.getAppCode());
        Map<String,Object> roleMap = projectRoleRelMapper.getRoleById(projectRoleRel.getRoleId());
        if(projectRoleRels != null){
            throw new BusinessException("应用("+appMap.get("appName")+")下的角色("+roleMap.get("roleName")+")已创建了图表");
        }
        projectRoleRelMapper.updateById(projectRoleRel);
        return BeanUtils.copy(projectRoleRel, ProjectRoleRelVO.class);
    }
    public List<ProjectRoleRelVO> getAppRoleRel(String projectId){
        QueryWrapper<ProjectRoleRel> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id",projectId);
        List<ProjectRoleRel> projectRoleRels = projectRoleRelMapper.selectList(queryWrapper);
        if (projectRoleRels == null || projectRoleRels.isEmpty()) {
            return Collections.emptyList();
        }
        return BeanUtils.copyListToList(projectRoleRels, ProjectRoleRelVO.class);
    }

    public ProjectRoleRelVO getProjectByRoleId(String appCode,String roleId){
        QueryWrapper<ProjectRoleRel> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("app_code",appCode);
        queryWrapper.eq("role_id",roleId);
        ProjectRoleRel projectRoleRel = projectRoleRelMapper.selectOne(queryWrapper);
        return BeanUtils.copy(projectRoleRel,ProjectRoleRelVO.class);
    }

    public List<Map<String,Object>> getMonthClick(String appCode){
        return projectRoleRelMapper.getMonthClick(appCode);
    }

    public List<Map<String,Object>> getCpuUseRate(String appCode){
        return projectRoleRelMapper.getCpuUseRate(appCode);
    }

    public List<Map<String,Object>> getAppUseRank(String appCode){
        return projectRoleRelMapper.getAppUseRank(appCode);
    }


    public List<Map<String,Object>> getLabelData(){
        return projectRoleRelMapper.getLabelData();
    }
}
