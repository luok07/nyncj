package com.zdww.agro.exam.wjmodules.paper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;

/**
* <p>
* 试卷考题实体类
* </p>
*
* @author lsp
* @since 2022-09-30 17:31
*/
@Data
@TableName("wj_paper_qu")
public class PaperQu extends Model<PaperQu> {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 试卷ID
     */
    @TableField("paper_id")
    private String paperId;

    /**
     * 题目ID
     */
    @TableField("qu_id")
    private String quId;

    /**
     * 题目类型
     */
    @TableField("qu_type")
    private Integer quType;

    /**
     * 是否已答
     */
    private Boolean answered;

    /**
     * 问题排序
     */
    private Integer sort;

    /**
     * 候选项id集
     */
    private String quIds;

    /**
     * 候选项name集
     */
    private String quNames;

    /**
     * 选项结果id
     */
    private String answerIds;

    /**
     * 选项结果name
     */
    private String answerNames;

}
