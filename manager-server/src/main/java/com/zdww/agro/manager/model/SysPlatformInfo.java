package com.zdww.agro.manager.model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * Created by xiaoli on 2018/3/28.
 * @author yj
 */

public class SysPlatformInfo implements Serializable {
    private String platformId;
    private String platformName;
    private String platformUrl;
    private String parentId;
    private String platformIcon;
    private String platformDes;
    private String platformPrice;
    private Integer platformScore;
    private String platformEnglishName;
    private String platformFullName;
    private Integer orderNum;
    private String state;
    private String createTime;
    private String platformDesKey;
    private String platformType;
    private String platformCategory;
    private String platformDockState;

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_DOCK_STATE")
    public String getPlatformDockState() {
        return platformDockState;
    }

    public void setPlatformDockState(String platformDockState) {
        this.platformDockState = platformDockState;
    }
    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_CATEGORY")
    public String getPlatformCategory() {
        return platformCategory;
    }

    public void setPlatformCategory(String platformCategory) {
        this.platformCategory = platformCategory;
    }

    /**
     * 平台标语
     */
    private String platformSlogan;
    @Column(name = "AREA_CODE")
    private String platformArea;
    @Transient
    private SysArea sysArea;

    @Id
    @Column(name = "PLATFORM_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_NAME")
    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_URL")
    public String getPlatformUrl() {
        return platformUrl;
    }

    public void setPlatformUrl(String platformUrl) {
        this.platformUrl = platformUrl;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PARENT_ID")
    public String getParentId() {
        return parentId;

    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_ICON")
    public String getPlatformIcon() {
        return platformIcon;
    }

    public void setPlatformIcon(String platformIcon) {
        this.platformIcon = platformIcon;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_DES")
    public String getPlatformDes() {
        return platformDes;
    }

    public void setPlatformDes(String platformDes) {
        this.platformDes = platformDes;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_PRICE")
    public String getPlatformPrice() {
        return platformPrice;
    }

    public void setPlatformPrice(String platformPrice) {
        this.platformPrice = platformPrice;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_SCORE")
    public Integer getPlatformScore() {
        return platformScore;
    }

    public void setPlatformScore(Integer platformScore) {
        this.platformScore = platformScore;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_ENGLISH_NAME")
    public String getPlatformEnglishName() {
        return platformEnglishName;
    }

    public void setPlatformEnglishName(String platformEnglishName) {
        this.platformEnglishName = platformEnglishName;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFOEM_FULL_NAME")
    public String getPlatformFullName() {
        return platformFullName;
    }

    public void setPlatformFullName(String platformFullName) {
        this.platformFullName = platformFullName;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "ORDER_NUM")
    public Integer getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(Integer orderNum) {
        this.orderNum = orderNum;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "STATE")
    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "CREATE_TIME")
    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_DES_KEY")
    public String getPlatformDesKey() {
        return platformDesKey;
    }

    public void setPlatformDesKey(String platformDesKey) {
        this.platformDesKey = platformDesKey;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_TYPE")
    public String getPlatformType() {
        return platformType;
    }

    public void setPlatformType(String platformType) {
        this.platformType = platformType;
    }

    public String getPlatformArea() {
        return platformArea;
    }

    public void setPlatformArea(String platformArea) {
        this.platformArea = platformArea;
    }

    public SysArea getSysArea() {
        return sysArea;
    }

    public void setSysArea(SysArea sysArea) {
        this.sysArea = sysArea;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PLATFORM_SLOGAN")
    public String getPlatformSlogan() {
        return platformSlogan;
    }

    public void setPlatformSlogan(String platformSlogan) {
        this.platformSlogan = platformSlogan;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SysPlatformInfo that = (SysPlatformInfo) o;
        return Objects.equals(platformId, that.platformId) &&
                Objects.equals(platformName, that.platformName) &&
                Objects.equals(platformUrl, that.platformUrl) &&
                Objects.equals(parentId, that.parentId) &&
                Objects.equals(platformIcon, that.platformIcon) &&
                Objects.equals(platformDes, that.platformDes) &&
                Objects.equals(platformPrice, that.platformPrice) &&
                Objects.equals(platformScore, that.platformScore) &&
                Objects.equals(platformEnglishName, that.platformEnglishName) &&
                Objects.equals(platformFullName, that.platformFullName) &&
                Objects.equals(orderNum, that.orderNum) &&
                Objects.equals(state, that.state) &&
                Objects.equals(createTime, that.createTime) &&
                Objects.equals(platformDesKey, that.platformDesKey) &&
                Objects.equals(platformType, that.platformType) &&
                Objects.equals(platformSlogan, that.platformSlogan) &&
                Objects.equals(platformArea, that.platformArea) &&
                Objects.equals(sysArea, that.sysArea);
    }

    @Override
    public int hashCode() {

        return Objects.hash(platformId, platformName, platformUrl, parentId, platformIcon, platformDes, platformPrice, platformScore, platformEnglishName, platformFullName, orderNum, state, createTime, platformDesKey, platformType, platformSlogan, platformArea, sysArea);
    }
}
