package com.zdww.agro.iotserver.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
public class OrganizationExportDTO {

    @ColumnWidth(30)
    @ExcelProperty("统一社会信用代码")
    private String orgNo;

    @ColumnWidth(40)
    @ExcelProperty("主体名称")
    private String orgName;

    @ColumnWidth(40)
    @ExcelProperty("地址")
    private String address;

    @ColumnWidth(30)
    @ExcelProperty("所属地区名称")
    private String areaName;
}
