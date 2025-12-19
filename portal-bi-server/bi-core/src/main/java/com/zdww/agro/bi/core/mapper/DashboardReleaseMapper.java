package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.DashboardRelease;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 仪表盘数据操作接口
 *
 */
@Mapper
public interface DashboardReleaseMapper extends BaseMapper<DashboardRelease> {
  List<DashboardRelease> findList(Long projectId, Long dashboardId, Long version, boolean delFlg);
  IPage<DashboardRelease> findList(Page<?> page, Long projectId, Long dashboardId, Long version, boolean delFlg);
  List<DashboardRelease> findByKey(String key, boolean delFlg);
}
