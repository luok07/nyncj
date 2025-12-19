package com.zdww.agro.manager.model;

/**
 * Created by yj on 2018/3/21.
 * @author yj
 */
public class SysParameter {
    private static final long serialVersionUID = -4883107463733534239L;

    // Fields

    private String paraId;
    private String paraTypeId;
    private SysParameterType sysParaType;
    private String paraCode;
    private String paraName;
    private Integer paraSeq;
    private String paraState;
    private String updateTime;

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }
    // Constructors

    /** default constructor */
    public SysParameter() {
    }

    /** minimal constructor */
    public SysParameter(SysParameterType sysParaType, String paraName,
                        String paraState) {
//		this.sysParameterType = sysParameterType;
        this.paraName = paraName;
        this.paraState = paraState;
    }

    /** full constructor */
    public SysParameter(SysParameterType sysParaType, String paraCode,
                        String paraName, Integer paraSeq, String paraState) {
//		this.sysParameterType = sysParameterType;
        this.paraCode = paraCode;
        this.paraName = paraName;
        this.paraSeq = paraSeq;
        this.paraState = paraState;
    }

    // Property accessors

    public String getParaId() {
        return this.paraId;
    }

    public void setParaId(String paraId) {
        this.paraId = paraId;
    }

    public String getParaCode() {
        return this.paraCode;
    }

    public void setParaCode(String paraCode) {
        this.paraCode = paraCode;
    }

    public String getParaName() {
        return this.paraName;
    }

    public void setParaName(String paraName) {
        this.paraName = paraName;
    }

    public Integer getParaSeq() {
        return this.paraSeq;
    }

    public void setParaSeq(Integer paraSeq) {
        this.paraSeq = paraSeq;
    }

    public String getParaState() {
        return this.paraState;
    }

    public void setParaState(String paraState) {
        this.paraState = paraState;
    }
    public SysParameterType getSysParaType() {
        return this.sysParaType;
    }

    public void setSysParaType(SysParameterType sysParaType) {
        this.sysParaType = sysParaType;
    }

    public String getParaTypeId() {
        return paraTypeId;
    }

    public void setParaTypeId(String paraTypeId) {
        this.paraTypeId = paraTypeId;
    }
}
