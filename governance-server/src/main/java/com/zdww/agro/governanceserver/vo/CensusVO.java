package com.zdww.agro.governanceserver.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author liushubo
 * @date 2022/9/30
 */
@Data
@ApiModel("统计vo")
public class CensusVO {

    /**
     * 地区编码
     */
    @ApiModelProperty("地区编码")
    @ExcelProperty(value = "地区编码")
    @ColumnWidth(value = 18)
    private String villageCode;
    /**
     * 地区名称
     */
    @ApiModelProperty("地区名称")
    @ExcelProperty(value = "地区名称")
    @ColumnWidth(value = 18)
    private String villageName;
    /**
     * 问题发现数
     */
    @ApiModelProperty("问题发现数")
    @ExcelProperty(value = "问题发现数")
    @ColumnWidth(value = 18)
    private String allTotal;
    /**
     * 整改完成数
     */
    @ApiModelProperty("整改完成数")
    @ExcelProperty(value = "整改完成数")
    @ColumnWidth(value = 18)
    private String doTotal;
    /**
     * 逾期未整改数
     */
    @ApiModelProperty("逾期未整改数")
    @ExcelProperty(value = "逾期未整改数")
    @ColumnWidth(value = 18)
    private String undoTotal;
    /**
     * 日期
     */
    @ApiModelProperty("日期")
    @ExcelIgnore
    private String date;
}
