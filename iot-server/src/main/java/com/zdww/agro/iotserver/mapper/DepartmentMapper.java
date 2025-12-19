package com.zdww.agro.iotserver.mapper;

import com.zdww.agro.iotserver.entity.Department;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 * 单位 Mapper 接口
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
public interface DepartmentMapper extends BaseMapper<Department> {

    List<Department> dataUnit();
}
