package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.ComponentConfig;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.context.annotation.Primary;

@Primary
@Mapper
public interface ComponentConfigMapper extends BaseMapper<ComponentConfig> {
  IPage<ComponentConfig> findPage(Page<?> page, @Param("parentId")Long parentId);
}
