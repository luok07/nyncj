package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.dto.DashboardComponentDTO;
import com.zdww.agro.bi.core.dto.DashboardComponentReleaseDTO;
import com.zdww.agro.bi.core.entity.DashboardComponentRelease;
import com.zdww.agro.bi.core.entity.DashboardRelease;
import com.zdww.agro.bi.core.mapper.DashboardComponentReleaseMapper;
import com.zdww.agro.bi.core.mapper.DashboardReleaseMapper;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.DashboardReleaseVO;
import com.zdww.agro.bi.core.vo.DashboardVO;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;

/**
 * 仪表盘管理 业务逻辑 接口
 */
@Service
public class DashboardReleaseService extends
    BasicServiceImpl<DashboardReleaseMapper, DashboardRelease> {

  @Resource
  private DashboardReleaseMapper dashboardReleaseMapper;
  @Resource
  private DashboardComponentReleaseMapper dashboardReleaseComponentMapper;

  public List<DashboardReleaseVO> findList(Long projectId, Long dashboardId, Long version) {
    List<DashboardRelease> dashboardInfos = baseMapper
        .findList(projectId, dashboardId, version, Consts.COMPONENT_TYPE_DELETED_FLAG_FALSE);
    if (dashboardInfos == null || dashboardInfos.isEmpty()) {
      return Collections.emptyList();
    }
    return BeanUtils.copyListToList(dashboardInfos, DashboardReleaseVO.class);
  }

  public IPage<DashboardRelease> findPage(Integer page, Integer size, Long projectId,
      Long dashboardId, Long version) {
    Page<DashboardRelease> pageInfo = new Page<DashboardRelease>(page, size);
    return baseMapper.findList(pageInfo, projectId, dashboardId, version,
        Consts.COMPONENT_TYPE_DELETED_FLAG_FALSE);
  }

  public DashboardReleaseVO findByKey(Long releaseId) throws BusinessException {
    DashboardReleaseVO dashboardVO = BeanUtils
        .copy(dashboardReleaseMapper.selectById(releaseId), DashboardReleaseVO.class);
    dashboardVO.setComponents(this.findDashboardComponents(dashboardVO.getId()));
    return dashboardVO;
  }

  public void createPublishRelease(DashboardVO dashboardVO, long version) throws BusinessException {
    DashboardRelease dashboardInfo = BeanUtils.copy(dashboardVO, DashboardRelease.class);
    //dashboardInfo.setId(null);
    dashboardInfo.setDashboardId(dashboardVO.getId());
    dashboardInfo.setVersion(version);
    save(dashboardInfo);
    if (dashboardInfo.getId() != null) {
      List<DashboardComponentReleaseDTO> dtos = BeanUtils
          .copyListToList(dashboardVO.getComponents(), DashboardComponentReleaseDTO.class);
      this.insertComponents(dtos, dashboardInfo.getId());
    }
  }

  public void down(Long dashboardId, Long version) {
//        Example example = getExample(null,dashboardId,version);
//        DashboardRelease release = new DashboardRelease();
//        release.setIsPublish(false);
//        mapper.updateByConditionSelective(release,example);
  }


  public DashboardVO findByKey(String key) throws BusinessException {

    List<DashboardRelease> list = baseMapper.findByKey(key, false);

    DashboardRelease dashboard = null;
    if (list.size() > 0) {
      dashboard = list.get(0);
    }

    if (dashboard == null) {
      return null;
    }
    DashboardVO dashboardVO = BeanUtils.copy(dashboard, DashboardVO.class);
    dashboardVO.setId(dashboard.getDashboardId());
    dashboardVO.setCurrentVersion(dashboard.getVersion());
    List<DashboardComponentReleaseDTO> dashboardComponents = this
        .findDashboardComponents(dashboard.getId());

    List<DashboardComponentDTO> components = new ArrayList<DashboardComponentDTO>();
    for (int index = 0; index < dashboardComponents.size(); index++) {
      DashboardComponentReleaseDTO bean = dashboardComponents.get(index);
      DashboardComponentDTO component = BeanUtils.copy(bean, DashboardComponentDTO.class);
      component.setDashboardId(dashboard.getDashboardId());
      components.add(component);
    }
    dashboardVO.setComponents(components);
    return dashboardVO;
  }

  public void logicDelByDashboardId(Long id) {
    this.removeById(id);
  }

  /**
   * 查询组件配置
   *
   * @param dashboardId 发布版本
   * @return 配置
   */
  private List<DashboardComponentReleaseDTO> findDashboardComponents(Long dashboardId) {
    Map<String, Object> paramMap = new HashMap<String, Object>();
    paramMap.put("release_id", dashboardId);
    List<DashboardComponentRelease> dashboardModelComponents = dashboardReleaseComponentMapper
        .selectByMap(paramMap);
    if (dashboardModelComponents == null || dashboardModelComponents.isEmpty()) {
      return Collections.emptyList();
    }
    return BeanUtils.copyListToList(dashboardModelComponents, DashboardComponentReleaseDTO.class);
  }

  /**
   * 保存组件配置
   *
   * @param releaseId  发布版本
   * @param components 配置
   * @throws BusinessException
   */
  private void insertComponents(List<DashboardComponentReleaseDTO> components, Long releaseId)
      throws BusinessException {
    LocalDateTime date = LocalDateTime.now();
    if (components != null && !components.isEmpty()) {
      for (int index = 0; index < components.size(); index++) {
        DashboardComponentReleaseDTO dto = components.get(index);
        DashboardComponentRelease release = BeanUtils.copy(dto, DashboardComponentRelease.class);
        release.setReleaseId(releaseId);
        release.setCreateTime(date);
        release.setUpdateTime(date);
        //release.setId(null);
        dashboardReleaseComponentMapper.insert(release);
      }
//            List<DashboardComponentRelease> dashboardComponents = components.stream().map(component ->
//                    BeanUtils.copy(component, DashboardComponentRelease.class)).peek(component -> {
//                component.setReleaseId(releaseId);
//                component.setCreateTime(date);
//                component.setUpdateTime(date);
//                component.setId(null);
//            }).collect(Collectors.toList());
//            dashboardComponents.forEach(component -> dashboardReleaseComponentMapper.insert(component));
    }
  }

  public void updateDashboardRelease(DashboardRelease dashboardRelease) {
    this.updateById(dashboardRelease);
  }

  public void deleteDashboardById(Long id) {
    this.deleteDashboardById(id);
  }
}
