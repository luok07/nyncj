package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.Members;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface MembersMapper extends BaseMapper<Members> {
  List<Members> list(Long projectId, String userId);
  IPage<Members> list(Page<?> page, Long projectId, String userId);
  Members getOne(Long projectId, String userId);
}
