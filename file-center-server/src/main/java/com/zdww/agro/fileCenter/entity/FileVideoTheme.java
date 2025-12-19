package com.zdww.agro.fileCenter.entity;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/15 21:25
 */
public class FileVideoTheme {

    private String themeId;

    private String themeName;

    private String paraId;

    private String studyLimitDate;

    private String themeDescription;

    private String createTime;

    private String createUser;


    public String getThemeId() {
        return themeId;
    }

    public void setThemeId(String themeId) {
        this.themeId = themeId;
    }

    public String getThemeName() {
        return themeName;
    }

    public void setThemeName(String themeName) {
        this.themeName = themeName;
    }

    public String getParaId() {
        return paraId;
    }

    public void setParaId(String paraId) {
        this.paraId = paraId;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getCreateUser() {
        return createUser;
    }

    public void setCreateUser(String createUser) {
        this.createUser = createUser;
    }

    public String getStudyLimitDate() {
        return studyLimitDate;
    }

    public void setStudyLimitDate(String studyLimitDate) {
        this.studyLimitDate = studyLimitDate;
    }

    public String getThemeDescription() {
        return themeDescription;
    }

    public void setThemeDescription(String themeDescription) {
        this.themeDescription = themeDescription;
    }
}
