package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.ViewComponent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 前端组件数据操作接口
 */
@Mapper
public interface ViewComponentMapper extends BaseMapper<ViewComponent> {
  List<ViewComponent> findList(@Param("name") String name, @Param("typeId") Long typeId, @Param("userId") String userId, @Param("isPublic") Boolean isPublic);
  IPage<ViewComponent> findList(Page<?> page, String name, Long typeId, String userId, Boolean isPublic);
  ViewComponent getOne(String ename);
}
