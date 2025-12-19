package com.zdww.agro.iotserver.service.impl;

import com.zdww.agro.iotserver.entity.Department;
import com.zdww.agro.iotserver.mapper.DepartmentMapper;
import com.zdww.agro.iotserver.service.DepartmentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * 单位 服务实现类
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@Service
public class DepartmentServiceImpl extends ServiceImpl<DepartmentMapper, Department> implements DepartmentService {

    @Autowired
    private DepartmentMapper departmentMapper;

    @Override
    public List<Department> dataUnit() {
        return departmentMapper.dataUnit();
    }
}
