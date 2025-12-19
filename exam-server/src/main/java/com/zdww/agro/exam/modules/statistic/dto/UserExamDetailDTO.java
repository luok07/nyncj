package com.zdww.agro.exam.modules.statistic.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import lombok.Data;

import java.io.Serializable;

@Data
@ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
public class UserExamDetailDTO implements Serializable {
    private static final long serialVersionUID = 1L;


    @ExcelProperty(value = "用户名称", index = 0)
    private String userName;

    @ExcelProperty(value = "手机号", index = 1)
    private String userMobilePhone;

    @ExcelProperty(value = "考试名称", index = 2)
    private String title;

    @ExcelProperty(value = "考试次数", index = 3)
    private String tryCount;

    @ExcelProperty(value = "最高分数用时(分钟)", index = 4)
    private String userTime;

    @ExcelProperty(value = "最高分数", index = 5)
    private String maxScore;

    @ExcelProperty(value = "是否通过", index = 6)
    private String passed;

    @ExcelProperty(value = "最后考试时间", index = 7)
    private String updateTime;

}
