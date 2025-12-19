package com.zdww.agro.iotserver.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.iotserver.dto.DeviceExportDTO;
import com.zdww.agro.iotserver.dto.OrganizationExportDTO;
import com.zdww.agro.iotserver.entity.Catalog;
import com.zdww.agro.iotserver.entity.Device;
import com.zdww.agro.iotserver.entity.DeviceArea;
import com.zdww.agro.iotserver.entity.Organization;
import com.zdww.agro.iotserver.mapper.OrganizationMapper;
import com.zdww.agro.iotserver.service.DeviceAreaService;
import com.zdww.agro.iotserver.service.OrganizationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrganizationServiceImpl extends ServiceImpl<OrganizationMapper, Organization> implements OrganizationService {


    @Autowired
    private OrganizationMapper organizationMapper;
    @Autowired
    private DeviceAreaService deviceAreaService;

    @Override
    public Page<Organization> pageList(int pageNo, int pageSize, String orgName,String areaCode) {
        Page<Organization> page = this.lambdaQuery()
                .like(ObjectUtil.isNotEmpty(orgName), Organization::getOrgName, orgName)
                .eq(ObjectUtil.isNotEmpty(areaCode), Organization::getAreaCode, areaCode)
                .page(new Page<>(pageNo, pageSize));
        List<Organization> records = page.getRecords();
        List<DeviceArea> areaList = deviceAreaService.list();
        Map<String, String> map = areaList.stream().collect(Collectors.toMap(DeviceArea::getAreaCode, DeviceArea::getAreaName, (v1, v2) -> v1));
        for(Organization organization : records){
            organization.setAreaName(map.get(organization.getAreaCode()));
        }
        return page;
    }

    @Override
    public List<Organization> getOrgByAreaCode(String areaCode) {
        LambdaQueryWrapper<Organization> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Organization::getAreaCode, areaCode);
        return organizationMapper.selectList(wrapper);
    }

    @Override
    public void exportExcel(HttpServletResponse response, String orgName, String areaCode) {
        List<Organization> records = this.lambdaQuery()
                .like(ObjectUtil.isNotEmpty(orgName), Organization::getOrgName, orgName)
                .eq(ObjectUtil.isNotEmpty(areaCode), Organization::getAreaCode, areaCode)
                .list();
        List<DeviceArea> areaList = deviceAreaService.list();
        Map<String, String> map = areaList.stream().collect(Collectors.toMap(DeviceArea::getAreaCode, DeviceArea::getAreaName, (v1, v2) -> v1));
        for(Organization organization : records){
            organization.setAreaName(map.get(organization.getAreaCode()));
        }
        List<OrganizationExportDTO> dtos = BeanUtil.copyToList(records, OrganizationExportDTO.class, null);
        try {
            //HttpServletResponse消息头参数设置
            response.setCharacterEncoding("UTF-8");
            response.setHeader("Content-Transfer-Encoding", "binary");
            response.setHeader("Cache-Control", "must-revalidate, post-check=0, pre-check=0");
            response.setHeader("Pragma", "public");
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8");
            String fileName = "导出设备列表"+ ".xlsx";
            fileName = new String(fileName.getBytes(), "ISO-8859-1");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName );
            EasyExcel.write(response.getOutputStream(), OrganizationExportDTO.class)
                    .autoCloseStream(Boolean.FALSE)
                    .sheet("导出列表")
                    .doWrite(dtos);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
