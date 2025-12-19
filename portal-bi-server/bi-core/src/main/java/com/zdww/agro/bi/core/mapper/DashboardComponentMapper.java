package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zdww.agro.bi.core.entity.DashboardComponent;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 仪表盘数据操作接口
 *
 */
@Mapper
public interface DashboardComponentMapper extends BaseMapper<DashboardComponent> {
  List<DashboardComponent> findDashboardComponents(Long dashboardId);
}
