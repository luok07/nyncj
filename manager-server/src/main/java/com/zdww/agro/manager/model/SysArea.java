package com.zdww.agro.manager.model;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * Created by xqlu on 2018-4-17.
 * 行政区划实体
 *
 * @author xqlu
 * @description
 * @modify
 */
@Table(name = "SYS_AREA_INFO")
public class SysArea implements Serializable {
    private String state;
    private String parentAreaCode;
    private String fullAreaName;
    private String areaName;
    private String areaId;
    private String areaCode;

    @javax.persistence.Basic
    @javax.persistence.Column(name = "STATE")
    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "PARENT_AREA_CODE")
    public String getParentAreaCode() {
        return parentAreaCode;
    }

    public void setParentAreaCode(String parentAreaCode) {
        this.parentAreaCode = parentAreaCode;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "FULL_AREA_NAME")
    public String getFullAreaName() {
        return fullAreaName;
    }

    public void setFullAreaName(String fullAreaName) {
        this.fullAreaName = fullAreaName;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "AREA_NAME")
    public String getAreaName() {
        return areaName;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    @Id
    @Column(name = "AREA_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public String getAreaId() {
        return areaId;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    @javax.persistence.Basic
    @javax.persistence.Column(name = "AREA_CODE")
    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SysArea sysArea = (SysArea) o;
        return Objects.equals(state, sysArea.state) &&
                Objects.equals(parentAreaCode, sysArea.parentAreaCode) &&
                Objects.equals(fullAreaName, sysArea.fullAreaName) &&
                Objects.equals(areaName, sysArea.areaName) &&
                Objects.equals(areaId, sysArea.areaId) &&
                Objects.equals(areaCode, sysArea.areaCode);
    }

    @Override
    public int hashCode() {

        return Objects.hash(state, parentAreaCode, fullAreaName, areaName, areaId, areaCode);
    }
}
