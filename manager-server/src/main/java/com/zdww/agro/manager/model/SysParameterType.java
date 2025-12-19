package com.zdww.agro.manager.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by yj on 2018/3/21.
 * @author yj
 */
public class SysParameterType {

    private static final long serialVersionUID = -3719656829396052454L;

    // Fields

    private String paraTypeId;
    private String paraTypeName;
    private String paraTypeDesc;
    private String paraTypeState;
    private String updateTime;
    private String appName;
    private String appCode;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }



    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    private List<SysParameter> sysPara = new ArrayList<SysParameter>();


    /** default constructor */
    public SysParameterType() {
    }

    /** minimal constructor */
    public SysParameterType(String paraTypeName, String paraTypeState) {
        this.paraTypeName = paraTypeName;
        this.paraTypeState = paraTypeState;
    }
    public String getParaTypeId() {
        return this.paraTypeId;
    }

    public void setParaTypeId(String paraTypeId) {
        this.paraTypeId = paraTypeId;
    }

    public String getParaTypeName() {
        return this.paraTypeName;
    }

    public void setParaTypeName(String paraTypeName) {
        this.paraTypeName = paraTypeName;
    }

    public String getParaTypeDesc() {
        return this.paraTypeDesc;
    }

    public void setParaTypeDesc(String paraTypeDesc) {
        this.paraTypeDesc = paraTypeDesc;
    }

    public String getParaTypeState() {
        return this.paraTypeState;
    }

    public void setParaTypeState(String paraTypeState) {
        this.paraTypeState = paraTypeState;
    }

    public List<SysParameter> getSysPara() {
        return sysPara;
    }

    public void setSysPara(List<SysParameter> sysParameter) {
        this.sysPara = sysParameter;
    }

}
