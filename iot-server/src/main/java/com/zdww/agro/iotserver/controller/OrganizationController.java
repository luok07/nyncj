package com.zdww.agro.iotserver.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.entity.Organization;
import com.zdww.agro.iotserver.service.OrganizationService;
import com.zdww.agro.utils.TimeHelper;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

@RestController
@RequestMapping("/organization")
public class OrganizationController {

    @Autowired
    private OrganizationService organizationService;

    @GetMapping("/page")
    @ApiOperation("主体分页列表")
    public HttpResult page(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") int pageNo,
                           @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") int pageSize,
                           @ApiParam(name = "orgName", value = "主体名称") @RequestParam(value = "orgName", required = false) String orgName,
                           @ApiParam(name = "areaCode", value = "地区编码") @RequestParam(value = "areaCode", required = false) String areaCode) {

        Page<Organization> page = organizationService.pageList(pageNo, pageSize, orgName,areaCode);
        return HttpResult.ok(page);
    }

    @GetMapping(value = "/getOrgByAreaCode")
    @ApiOperation(value = "所有主体")
    public HttpResult<List<Organization>> getOrgByAreaCode(String areaCode) {
        List<Organization> list = organizationService.getOrgByAreaCode(areaCode);
        return HttpResult.ok(list);
    }


    @PostMapping(value = "/updateOrganization")
    @ApiOperation(value = "修改主体信息")
    public HttpResult updateOrganization(@RequestBody Organization organization) {
        boolean flag = organizationService.updateById(organization);
        return HttpResult.ok(flag);
    }

    @PostMapping(value = "/insertOrganization")
    @ApiOperation(value = "新增主体信息")
    public HttpResult insertOrganization(@RequestBody Organization organization) {
        organization.setCreateTime(TimeHelper.getCurrentTime());
        boolean flag = organizationService.save(organization);
        return HttpResult.ok(flag);
    }

    @GetMapping("/export")
    @ApiOperation("导出主体信息")
    public void exportExcel(HttpServletResponse response,
                            @ApiParam(name = "orgName", value = "主体名称") @RequestParam(value = "orgName", required = false) String orgName,
                            @ApiParam(name = "areaCode", value = "地区编码") @RequestParam(value = "areaCode", required = false) String areaCode) {

        organizationService.exportExcel(response, orgName, areaCode);
    }
}
