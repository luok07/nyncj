package com.zdww.agro.exam.wjmodules.exam.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;

/**
 * <p>
 * 问卷用户分享表
 * </p>
 *
 * @author lsp
 * @since 2022-09-30
 */
@Data
@TableName("wj_share")
public class WjShare extends Model<WjShare> {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;
    /**
     * 部门id
     */
    @TableField("dept_id")
    private String deptId;
    /**
     * 用户id
     */
    @TableField("user_id")
    private String userId;
    /**
     * 试卷id
     */
    @TableField("exam_id")
    private String examId;
    /**
     * 分享链接
     */
    @TableField("share_url")
    private String shareUrl;
    /**
     * 答卷模式 1、全部显示2、下一题模式
     */
    @TableField("answer_type")
    private String answerType;


}
