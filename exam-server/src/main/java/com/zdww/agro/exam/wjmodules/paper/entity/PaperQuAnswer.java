package com.zdww.agro.exam.wjmodules.paper.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
* 试卷考题备选答案实体类
* </p>
*
* @author lsp
* @since 2022-09-30 17:31
*/
@Data
@TableName("wj_paper_qu_answer")
public class PaperQuAnswer extends Model<PaperQuAnswer> {


    /**
     * 自增ID
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 试卷ID
     */
    @TableField("paper_id")
    private String paperId;

    /**
     * 回答项ID
     */
    @TableField("answer_id")
    private String answerId;

    /**
     * 题目ID
     */
    @TableField("qu_id")
    private String quId;


    /**
     * 是否选中
     */
    private Boolean checked;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 选项标签
     */
    private String abc;

    /**
     * 填空和简答答案
     */
    private String answerObject;

}
