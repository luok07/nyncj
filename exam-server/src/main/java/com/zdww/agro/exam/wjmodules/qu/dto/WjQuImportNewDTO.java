/*
 * Copyright (c) 1998, 2018, GSWW and/or its affiliates. All rights reserved.
 * GSWW PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 */
package com.zdww.agro.exam.wjmodules.qu.dto;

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
public class WjQuImportNewDTO extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ExcelField(title="问题序号", align=2, sort=1)
    private String no;
    @ExcelField(title="问题类型", align=2, sort=2)
    private String quType;
    @ExcelField(title="问题内容", align=2, sort=3)
    private String qContent;
//    @ExcelField(title="整体解析", align=2, sort=4)
//    private String qAnalysis;
//    @ExcelField(title="题目图片", align=2, sort=5)
//    private String qImage;
//    @ExcelField(title="题目视频", align=2, sort=6)
//    private String qVideo;
//    @ExcelField(title="所属题库", align=2, sort=7, fieldType = ListType.class)
//    private List<String> repoList;
//    @ExcelField(title="是否正确项", align=2, sort=8)
//    private String aIsRight;
    @ExcelField(title="选项内容", align=2, sort=9)
    private String aContent;
//    @ExcelField(title="选项解析", align=2, sort=10)
//    private String aAnalysis;
//    @ExcelField(title="选项图片", align=2, sort=11)
//    private String aImage;
}