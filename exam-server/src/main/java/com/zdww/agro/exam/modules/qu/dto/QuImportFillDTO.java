/*
 * Copyright (c) 1998, 2018, GSWW and/or its affiliates. All rights reserved.
 * GSWW PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 */
package com.zdww.agro.exam.modules.qu.dto;

import com.zdww.agro.exam.core.utils.easyexcel.BaseEntity;
import com.zdww.agro.exam.core.utils.excel.annotation.ExcelField;
import lombok.Data;

/*
 * <p>szsn-parent-QuImportDto</p>
 * <p></p>
 *
 * @author mjl
 * @create 2022-10-31 2:03
 *
 */
@Data
public class QuImportFillDTO extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ExcelField(title="题目序号", align=2, sort=1)
    private String no;
    @ExcelField(title="题目内容", align=2, sort=2)
    private String qContent;
    @ExcelField(title="填空答案", align=2, sort=3)
    private String aContent;
    @ExcelField(title="是否有次序要求", align=2, sort=4)
    private String aIsRight;

//    @ExcelField(title="选项解析", align=2, sort=10)
//    private String aAnalysis;
//    @ExcelField(title="选项图片", align=2, sort=11)
//    private String aImage;
}