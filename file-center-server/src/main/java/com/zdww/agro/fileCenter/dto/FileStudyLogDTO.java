package com.zdww.agro.fileCenter.dto;

import com.zdww.agro.fileCenter.entity.StudyTask;

import java.util.List;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 16:36
 */
public class FileStudyLogDTO {

    //主题名称
    private String themeName;
    //学习人数
    private int personNum;
    //评价人数
    private int evaluateNum;
    //平均评价星级
    private int evaluateStar;
    //已学习个数
    private int studyNum;
    //需学习总数
    private int totalNum;
    //学习截至日期
    private String studyLimitTime;
    //下一下学习任务
    private String nextTask;
    //主题介绍
    private String themeDescription;
    //需学习任务
    private List<StudyTask> taskList;

    private int studyProgress;


    public String getThemeName() {
        return themeName;
    }

    public void setThemeName(String themeName) {
        this.themeName = themeName;
    }

    public int getPersonNum() {
        return personNum;
    }

    public void setPersonNum(int personNum) {
        this.personNum = personNum;
    }

    public int getEvaluateNum() {
        return evaluateNum;
    }

    public void setEvaluateNum(int evaluateNum) {
        this.evaluateNum = evaluateNum;
    }

    public int getStudyNum() {
        return studyNum;
    }

    public void setStudyNum(int studyNum) {
        this.studyNum = studyNum;
    }

    public int getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(int totalNum) {
        this.totalNum = totalNum;
    }

    public String getStudyLimitTime() {
        return studyLimitTime;
    }

    public void setStudyLimitTime(String studyLimitTime) {
        this.studyLimitTime = studyLimitTime;
    }

    public String getNextTask() {
        return nextTask;
    }

    public void setNextTask(String nextTask) {
        this.nextTask = nextTask;
    }

    public String getThemeDescription() {
        return themeDescription;
    }

    public void setThemeDescription(String themeDescription) {
        this.themeDescription = themeDescription;
    }

    public List<StudyTask> getTaskList() {
        return taskList;
    }

    public void setTaskList(List<StudyTask> taskList) {
        this.taskList = taskList;
    }

    public int getEvaluateStar() {
        return evaluateStar;
    }

    public void setEvaluateStar(int evaluateStar) {
        this.evaluateStar = evaluateStar;
    }

    public int getStudyProgress() {
        return studyProgress;
    }

    public void setStudyProgress(int studyProgress) {
        this.studyProgress = studyProgress;
    }
}
