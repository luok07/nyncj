package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.Dashboard;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 仪表盘数据操作接口
 */
@Mapper
public interface DashboardMapper extends BaseMapper<Dashboard> {
  List<Dashboard> findList(String name, Long projectId, Date startTime, Date endTime, String userId, Integer status, Boolean del, Boolean isPublic, Long industryId, Boolean isTemplate);
  IPage<Dashboard> findList(Page<?> page, @Param("name") String name, @Param("projectId") Long projectId, @Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("userId") String userId, @Param("status") Integer status, @Param("del") Boolean del, @Param("isPublic") Boolean isPublic, @Param("industryId") Long industryId,@Param("isTemplate") Boolean isTemplate);
  Dashboard getOne(@Param("name") String name, @Param("userId") String userId);
  List<Dashboard> findDashboardByProperty(Dashboard dashboard);
}
