package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.SystemParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

/**
 * 系统参数操作接口
 */
@Mapper
public interface SystemParamMapper extends BaseMapper<SystemParam> {
  List<SystemParam> list(String name, String code, String userId, Date startTime, Date endTime);

  IPage<SystemParam> list(Page<?> page, String name, String code, String userId, Date startTime, Date endTime);
}
