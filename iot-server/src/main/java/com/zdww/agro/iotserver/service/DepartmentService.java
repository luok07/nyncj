package com.zdww.agro.iotserver.service;

import com.zdww.agro.iotserver.entity.Department;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 * 单位 服务类
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
public interface DepartmentService extends IService<Department> {

    List<Department> dataUnit();

}
