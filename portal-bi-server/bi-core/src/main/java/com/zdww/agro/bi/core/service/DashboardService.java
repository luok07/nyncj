package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.OptType;
import com.zdww.agro.bi.core.common.SourceType;
import com.zdww.agro.bi.core.dto.DashboardComponentDTO;
import com.zdww.agro.bi.core.dto.DashboardDTO;
import com.zdww.agro.bi.core.entity.Dashboard;
import com.zdww.agro.bi.core.entity.DashboardComponent;
import com.zdww.agro.bi.core.entity.ProjectRoleRel;
import com.zdww.agro.bi.core.mapper.DashboardComponentMapper;
import com.zdww.agro.bi.core.mapper.DashboardMapper;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.util.DateUtils;
import com.zdww.agro.bi.core.vo.DashboardReleaseVO;
import com.zdww.agro.bi.core.vo.DashboardVO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.NativeWebRequest;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService extends BasicServiceImpl<DashboardMapper, Dashboard> {
    private static final String MAX_TIME = "9999-12-31 23:59:59";

    @Resource
    private DashboardComponentMapper dashboardComponentMapper;
    //  @Resource
//  ResourcePermissionService resourcePermissionService;
    @Resource
    private DashboardReleaseService dashboardReleaseService;

    @Value("${easysight.biz.openUrlPrefix:/}")
    private String openUrlPrefix;

    public DashboardVO findByKey(Long id) throws BusinessException {
        DashboardVO dashboardVO = BeanUtils.copy(this.getById(id), DashboardVO.class);
        dashboardVO.setComponents(this.findDashboardComponents(dashboardVO.getId()));
        return dashboardVO;
    }

    private List<DashboardComponentDTO> findDashboardComponents(Long dashboardId) {
        List<DashboardComponent> dashboardModelComponents = dashboardComponentMapper.findDashboardComponents(dashboardId);
        if (dashboardModelComponents == null || dashboardModelComponents.isEmpty()) {
            return Collections.emptyList();
        }
        return BeanUtils.copyListToList(dashboardModelComponents, DashboardComponentDTO.class);
    }

    @Transactional(rollbackFor = Exception.class)
    public DashboardVO create(DashboardDTO dashboard, NativeWebRequest webRequest) throws BusinessException {
        String userId = getUserId();
        if (userProcDashboardNameExists(dashboard.getName(), dashboard.getId(), dashboard.getProjectId(), userId)) {
            throw new BusinessException("项目仪表盘/模板已存在");
        }
        checkResourcePerm(dashboard.getProjectId(), SourceType.DASHBOARD, OptType.EDIT, null);
        Dashboard dashboardInfo = BeanUtils.copy(dashboard, Dashboard.class);
        dashboardInfo.setDeletedFlag(false);
//    dashboardInfo.setIsPublic(false);
//    dashboardInfo.setIsPublish(false);
        //dashboardInfo.setPublicKey(null);
        //dashboardInfo.setPublicUrl(null);
        dashboardInfo.setCreateUserId(userId);
        save(dashboardInfo);
        if (dashboardInfo.getId() != null) {
            this.insertComponents(dashboard.getComponents(), dashboardInfo.getId());
        }
        return BeanUtils.copy(dashboardInfo, DashboardVO.class);
    }

    private void insertComponents(List<DashboardComponentDTO> components, Long dashboardId) throws BusinessException {
        LocalDateTime date = LocalDateTime.now();
        if (components != null && !components.isEmpty()) {
            for (int index = 0; index < components.size(); index++) {
                DashboardComponentDTO dto = components.get(index);
                dto.setDashboardId(dashboardId);
                dto.setCreateTime(date);
                dto.setUpdateTime(date);
                //dto.setId(null);

                DashboardComponent dashboardComponent = BeanUtils.copy(dto, DashboardComponent.class);
                dashboardComponentMapper.insert(dashboardComponent);
            }
//            List<DashboardComponent> dashboardComponents = components.stream().map(component -> BeanUtils.copy(component, DashboardComponent.class)).peek(component -> {
//                component.setDashboardId(dashboardId);
//                component.setCreateTime(date);
//                component.setUpdateTime(date);
//                component.setId(null);
//            }).collect(Collectors.toList());
//            dashboardComponents.forEach(component -> dashboardComponentMapper.insert(component));
        }

    }

    private void deleteComponentsByDashboardId(Long dashboardId) {
        Map<String, Object> param = new HashMap<String, Object>();
        param.put("dashboard_id", dashboardId);
        dashboardComponentMapper.deleteByMap(param);
    }

    @Transactional(rollbackFor = Exception.class)
    public DashboardVO update(DashboardDTO dashboard, NativeWebRequest webRequest) throws BusinessException {
        String userId = getUserId();
        if (userProcDashboardNameExists(dashboard.getName(), dashboard.getId(), dashboard.getProjectId(), userId)) {
            throw new BusinessException("项目仪表盘/模板已存在");
        }
        checkResourcePerm(dashboard.getProjectId(), SourceType.DASHBOARD, OptType.EDIT, dashboard.getId());
        Dashboard dashboardInfo = BeanUtils.copy(dashboard, Dashboard.class);
        LocalDateTime date = LocalDateTime.now();
        dashboardInfo.setUpdateTime(date);

        this.updateById(dashboardInfo);
        this.deleteComponentsByDashboardId(dashboardInfo.getId());
        this.insertComponents(dashboard.getComponents(), dashboardInfo.getId());
        return BeanUtils.copy(dashboardInfo, DashboardVO.class);
    }

    public Boolean updateStatus(Long id, Integer status) {
        Dashboard dashboardInfo = new Dashboard();
        dashboardInfo.setId(id);
        dashboardInfo.setStatus(status);
        LocalDateTime date = LocalDateTime.now();
        dashboardInfo.setUpdateTime(date);
        return this.updateById(dashboardInfo);
    }

    @Transactional(rollbackFor = Exception.class)
    public Boolean del(Long id, NativeWebRequest webRequest) throws BusinessException {
        Dashboard da = this.getById(id);
        checkResourcePerm(da.getProjectId(), SourceType.DASHBOARD, OptType.DEL, da.getId());
        this.deleteComponentsByDashboardId(id);
        dashboardReleaseService.logicDelByDashboardId(id);
        return this.removeById(id);
    }

    public Boolean logicDel(Long id, NativeWebRequest webRequest) throws BusinessException {
        Dashboard da = this.getById(id);
        checkResourcePerm(da.getProjectId(), SourceType.DASHBOARD, OptType.DEL, da.getId());
        this.deleteComponentsByDashboardId(id);
        dashboardReleaseService.logicDelByDashboardId(id);
        return true;
    }

    public List<DashboardVO> findList(String name, Long projectId, String userId, Integer status, Boolean del, Boolean isTemplet) throws BusinessException {
        List<Dashboard> dashboardInfos = baseMapper.findList(name, projectId, null, null, userId, status, del, null,null,isTemplet);
        if (dashboardInfos == null || dashboardInfos.isEmpty()) {
            return Collections.emptyList();
        }
        List<DashboardVO> result = new ArrayList<DashboardVO>();
        for (int index = 0; index < dashboardInfos.size(); index++) {
            Dashboard dashboard = dashboardInfos.get(index);
            DashboardVO vo = BeanUtils.copy(dashboard, DashboardVO.class);
            result.add(vo);
        }
        return result;
    }

    public IPage<Dashboard> findPage(Integer page, Integer size, String name, Long projectId, Date startTime, Date endTime, String userId, Integer status, Boolean del,Boolean isPublic,Long industryId, Boolean isTemplet) {
        Page<Dashboard> pageInfo = new Page<Dashboard>(page, size);
        return baseMapper.findList(pageInfo, name, projectId, startTime, endTime, userId, status, del, isPublic,industryId,isTemplet);
    }


    @Transactional(rollbackFor = Exception.class)
    public Boolean saveAsModel(Long id, Long industryId, String modelName, NativeWebRequest webRequest) throws BusinessException {
        DashboardVO dashboardVO = this.findByKey(id);
        if (dashboardVO == null) {
            throw new BusinessException("仪表盘不存在或已被删除");
        }
        DashboardDTO dashboardDTO = BeanUtils.copy(dashboardVO, DashboardDTO.class);
        dashboardDTO.setId(0L);
        dashboardDTO.setName(modelName);
        dashboardDTO.setIsPublish(false);
        dashboardDTO.setIndustryId(industryId);
        dashboardDTO.setIsTemplate(true);
        List<DashboardComponentDTO> components = dashboardDTO.getComponents();
        if (components != null) {
            dashboardDTO.setComponents(components.stream().peek(component -> component.setId(0L)).collect(
                Collectors.toList()));
        }
        return this.create(dashboardDTO, webRequest) != null;
    }

    @Transactional(rollbackFor = Exception.class)
    public String publish(Long id, Date startTime, Date endTime) throws BusinessException {
        Dashboard dashboard = this.getById(id);
        if (dashboard == null) {
            throw new BusinessException("仪表盘不存在");
        }
        if (startTime == null) {
            startTime = DateUtils.now();
        }
        if (endTime == null) {
            endTime = DateUtils.getDate(MAX_TIME);
        }
        dashboard.setStartTime(startTime);
        dashboard.setEndTime(endTime);
        long version = System.currentTimeMillis();
        dashboard.setCurrentVersion(version);
        String publishKey = UUID.randomUUID().toString().replace("-", "") + "_" + id + "_" + version;
        dashboard.setPublicKey(publishKey);
        String publishUrl = openUrlPrefix + "&code=" + publishKey;
        dashboard.setPublicUrl(publishUrl);
        dashboard.setIsPublish(true);
        this.updateById(dashboard);
        // 创建发布版本
        DashboardVO dashboardVO = this.findByKey(id);
        dashboardReleaseService.createPublishRelease(dashboardVO, version);
        return dashboard.getPublicUrl();
    }

    public DashboardVO findByKey(String key) throws BusinessException {
        DashboardVO vo = dashboardReleaseService.findByKey(key);
        if (vo == null) {
            throw new BusinessException("未找到发布的仪表盘");
        }
        if (vo.getIsPublish() == null || !vo.getIsPublish()) {
            throw new BusinessException("版本未发布");
        }
        LocalDateTime now = LocalDateTime.now();
        if (now.compareTo(vo.getStartTime()) < 0) {
            throw new BusinessException("未到发布日期：" + vo.getStartTime());
        }
        if (now.compareTo(vo.getEndTime()) > 0) {
            throw new BusinessException("超过有效发布日期：" + vo.getEndTime());
        }
        return vo;
    }

    @Transactional(rollbackFor = Exception.class)
    public DashboardVO switchVersion(Long id, Long releaseId) throws BusinessException {
        DashboardReleaseVO dashboardRelease = dashboardReleaseService.findByKey(releaseId);
        Dashboard dashboard = this.getById(id);
        dashboard.setSetting(dashboardRelease.getSetting());
        dashboard.setIsPublish(dashboardRelease.getIsPublish());
        dashboard.setCurrentVersion(dashboardRelease.getVersion());
        dashboard.setPublicUrl(dashboardRelease.getPublicUrl());
        dashboard.setPublicKey(dashboardRelease.getPublicKey());
        this.deleteComponentsByDashboardId(id);
        if (dashboardRelease.getComponents() != null) {
            List<DashboardComponentDTO> dtos = BeanUtils.copyListToList(dashboardRelease.getComponents(), DashboardComponentDTO.class);
            this.insertComponents(dtos, id);
        }
        this.updateById(dashboard);
        return BeanUtils.copy(dashboard, DashboardVO.class);
    }

    public void down(Long id) {
        Dashboard dashboard = this.getById(id);
        dashboard.setIsPublish(false);
        dashboard.setStatus(0);
        this.updateById(dashboard);
    }

    private Boolean userProcDashboardNameExists(String name, Long boardId, Long projectId, String userId) {
        Dashboard dashboard = baseMapper.getOne(name, userId);

        return !(dashboard == null || dashboard.getId().equals(boardId));
    }

    public List<Dashboard> findDashboardByProperty(Dashboard dashboard) {
        return baseMapper.findDashboardByProperty(dashboard);
    }


    public List<DashboardVO> getByProjectId(Long projectId,String dashboardType){
        QueryWrapper<Dashboard> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("project_id",projectId);
        queryWrapper.eq("type",dashboardType);
        List<Dashboard> dashboards = baseMapper.selectList(queryWrapper);
        return BeanUtils.copyListToList(dashboards,DashboardVO.class);
    }
}
