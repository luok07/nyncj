package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zdww.agro.bi.core.entity.ProjectInfo;
import com.zdww.agro.bi.core.entity.ProjectRoleRel;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
@Mapper
public interface ProjectRoleRelMapper extends BaseMapper<ProjectRoleRel> {

    Map<String,Object> getAppByCode(String appCode);

    Map<String,Object> getRoleById(String roleId);

    List<Map<String,Object>> getMonthClick(String appCode);

    List<Map<String,Object>> getCpuUseRate(String appCode);

    List<Map<String,Object>> getAppUseRank(String appCode);

    List<Map<String,Object>> getLabelData();
}
