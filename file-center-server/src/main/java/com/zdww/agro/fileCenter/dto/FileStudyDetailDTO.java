package com.zdww.agro.fileCenter.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class FileStudyDetailDTO {

    @ExcelProperty(value = "文件名称")
    private String fileName;
    @ExcelProperty(value = "学习人员")
    private String userName;
    @ExcelProperty(value = "开始学习时间")
    private String startTime;
    @ExcelProperty(value = "学习结束时间")
    private String endTime;
    @ExcelProperty(value = "学习时长(小时)")
    private Double studyTime;
    @ExcelProperty(value = "视频总时长(小时)")
    private Double totalTime;

}
