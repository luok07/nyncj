package com.zdww.agro.iotserver.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.iotserver.entity.Organization;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

public interface OrganizationService extends IService<Organization> {


    Page<Organization>  pageList(int pageNo, int pageSize, String orgName,String areaCode);

    List<Organization> getOrgByAreaCode(String areaCode);

    void exportExcel(HttpServletResponse response,String orgName,String areaCode);


}
