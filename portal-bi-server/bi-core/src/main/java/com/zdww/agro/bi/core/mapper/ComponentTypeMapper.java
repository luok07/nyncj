package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.ComponentType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 组件类型 数据操作接口
 *
 */
@Mapper
public interface ComponentTypeMapper extends BaseMapper<ComponentType> {
	ComponentType queryComponentTypeByEname(@Param("ename") String ename, @Param("deletedFlag") boolean deletedFlag);

	List<ComponentType> findAll(@Param("name") String name, @Param("userId") String userId, @Param("parentId") Long parentId);

	IPage<ComponentType> findAll(Page<?> page, String name, String userId, Long parentId);
}
