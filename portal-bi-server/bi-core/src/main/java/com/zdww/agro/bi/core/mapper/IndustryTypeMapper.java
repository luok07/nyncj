package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.IndustryType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 行业类型 数据操作接口
 */
@Mapper
public interface IndustryTypeMapper extends BaseMapper<IndustryType> {
  List<IndustryType> list(@Param("name") String name, @Param("userId") String userId);
  IPage<IndustryType> list(Page<?> page, String name, String userId);
}
