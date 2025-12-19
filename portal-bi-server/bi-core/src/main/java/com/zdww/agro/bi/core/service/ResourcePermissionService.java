package com.zdww.agro.bi.core.service;

import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.SourceType;
import org.springframework.stereotype.Service;

@Service
public class ResourcePermissionService {

  void checkProjectResourcePermission(Long projectId, String userId, SourceType resourceType,
      String opt, Long resourceId) throws BusinessException{

  }
}
