package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.SourceType;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class BasicServiceImpl<M extends BaseMapper<T>, T> extends ServiceImpl<M, T> {

  @Resource
  ResourcePermissionService resourcePermissionService;

  public void checkResourcePerm(Long projectId, SourceType sourceType, String opt, Long sourceId)
      throws BusinessException {
    resourcePermissionService.checkProjectResourcePermission(projectId, getUserId(), sourceType,
        opt, sourceId);
  }

  public String getUserId() {
    return "1";
  }

}
