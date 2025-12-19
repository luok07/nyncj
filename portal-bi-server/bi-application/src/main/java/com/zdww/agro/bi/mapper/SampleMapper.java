package com.zdww.agro.bi.mapper;

import com.zdww.agro.bi.entity.Project;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;
import tk.mybatis.mapper.common.BaseMapper;

import java.util.List;

@Repository
@Mapper
public interface SampleMapper extends BaseMapper<Project> {

  List<Project> list();
}
