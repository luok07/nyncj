package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.dto.DashboardDTO;
import com.zdww.agro.bi.core.entity.Dashboard;
import com.zdww.agro.bi.core.entity.DashboardComponent;
import com.zdww.agro.bi.core.mapper.DashboardComponentMapper;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.DashboardVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.request.NativeWebRequest;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
public class DashboardModelService extends BasicServiceImpl<DashboardComponentMapper, DashboardComponent> {

    @Resource
    private DashboardService dashboardService;

    public DashboardVO findById(Long id) throws BusinessException {
        return dashboardService.findByKey(id);
    }


    @Transactional(rollbackFor = Exception.class)
    public DashboardVO create(DashboardDTO dashboard,NativeWebRequest webRequest) throws BusinessException {
        dashboard.setIsTemplate(true);
        return dashboardService.create(dashboard,webRequest);
    }

    @Transactional(rollbackFor = Exception.class)
    public DashboardVO update(DashboardDTO dashboard,NativeWebRequest webRequest) throws BusinessException  {
        return dashboardService.update(dashboard,webRequest);
    }

    public Boolean updateStatus(Long id, Integer status) {
        return dashboardService.updateStatus(id, status);
    }

    @Transactional(rollbackFor = Exception.class)
    public Boolean del(Long id,NativeWebRequest webRequest) throws BusinessException {
        return dashboardService.del(id,webRequest);
    }

    public Boolean logicDel(Long id,NativeWebRequest webRequest) throws BusinessException {
        return dashboardService.logicDel(id,webRequest);
    }

    public List<DashboardVO> findList(Long industryId, String name, Integer status, Boolean isPublic,Date startTime, Date endTime,NativeWebRequest webRequest) {
        String userId = getUserId();

        Dashboard dashboard = new Dashboard();
        dashboard.setIsTemplate(true);
        dashboard.setDeletedFlag(Consts.COMPONENT_TYPE_DELETED_FLAG_FALSE);
        if (startTime != null) {
            dashboard.setStartTime(startTime);
        }
        if (endTime != null) {
            dashboard.setEndTime(endTime);
        }
        if (status != null) {
            dashboard.setStatus(status);
        }
        if (industryId != null) {
            dashboard.setIndustryId(industryId);
        }

        if (StringUtils.isNotBlank(name)) {
            dashboard.setName(name);
        }

        if(isPublic == null){
            dashboard.setIsPublic(true);
            dashboard.setCreateUserId(userId);
        }else{
            dashboard.setIsPublic(isPublic);
            if(!isPublic){
                dashboard.setCreateUserId(userId);
            }
        }
        List<Dashboard> dashboardInfos = dashboardService.findDashboardByProperty(dashboard);
        if (dashboardInfos == null || dashboardInfos.isEmpty()) {
            return Collections.emptyList();
        }
        return BeanUtils.copyListToList(dashboardInfos, DashboardVO.class);
    }

    public IPage<Dashboard> findPage(Integer page, Integer size, Long industryId, String name, Date startTime, Date endTime,Integer status,Boolean isPublic,NativeWebRequest webRequest) {
        String userId = getUserId();
        return dashboardService.findPage(page, size, name, null, startTime, endTime, userId, status, Consts.COMPONENT_TYPE_DELETED_FLAG_FALSE,isPublic,industryId,true);
    }

    public String publish(Long id) throws BusinessException {
        return dashboardService.publish(id, null, null);
    }

    public DashboardVO findByKey(String key) throws BusinessException {
        return dashboardService.findByKey(key);
    }
}
