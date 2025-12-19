package com.zdww.agro.exam.modules.paper.enums;


/**
 * 考试状态
 * @author bool 
 * @date 2019-10-30 13:11
 */
public interface ExamState {


    /**
     * 考试中
     */
    Integer ENABLE = 0;

    /**
     * <del>待阅卷</del>
     * 禁用
     */
    Integer DISABLED = 1;

    /**
     * <del>已完成</del>
     * 未开始
     */
    Integer READY_START = 2;

    /**
     * 已结束
     */
    Integer OVERDUE = 3;

    
}
