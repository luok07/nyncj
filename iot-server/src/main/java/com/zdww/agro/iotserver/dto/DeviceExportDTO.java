package com.zdww.agro.iotserver.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

@Data
public class DeviceExportDTO {

    @ColumnWidth(30)
    @ExcelProperty("设备名称")
    private String sbmc;

    @ColumnWidth(30)
    @ExcelProperty(value = "设备编号")
    private String sbbh;

    @ColumnWidth(15)
    @ExcelProperty("设备类型")
    private String deviceTypeName;

    @ColumnWidth(30)
    @ExcelProperty("所属单位")
    private String belongUnit;

    @ColumnWidth(30)
    @ExcelProperty("安装位置")
    private String azwz;

    @ColumnWidth(15)
    @ExcelProperty(value = "设备状态")
    private String sbzt;

}
