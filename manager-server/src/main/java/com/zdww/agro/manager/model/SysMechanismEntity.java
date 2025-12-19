package com.zdww.agro.manager.model;

/**
 * 目录机构实体
 *
 * @author lixr
 */
public class SysMechanismEntity {
    /**
     * 机构ID
     */
    private String mechanismId;
    /**
     * 对接系统机构ID
     */
    private String deptId;

    /**
     * 机构名称
     */
    private String mechanismName;

    /**
     * 机构编码
     */
    private String mechanismCode;

    /**
     * 行政区划
     */
    private String areaCode;

    /**
     * 父机构编码
     */
    private String parentMechanismCode;

    /**
     * 状态
     */
    private String mechanismState;

    /**
     * 排序
     */
    private Integer mechanismSeq;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 操作账号ID
     */
    private String opeAcctId;

    /**
     * 同步标识，0：未同步，1：已同步
     */
    private String syncSign;

    /**
     * 标识符 1：新增 2：删除 3：更新
     */
    private String identifier;
    /**
     * 应用编码
     */
    private String appCode;

    /**
     * 机构类型
     */
    private String mechanismType;

    private String socialCreditCode;

    public String getMechanismId() {
        return mechanismId;
    }

    public void setMechanismId(String mechanismId) {
        this.mechanismId = mechanismId;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getMechanismName() {
        return mechanismName;
    }

    public void setMechanismName(String mechanismName) {
        this.mechanismName = mechanismName;
    }

    public String getMechanismCode() {
        return mechanismCode;
    }

    public void setMechanismCode(String mechanismCode) {
        this.mechanismCode = mechanismCode;
    }

    public String getAreaCode() {
        return areaCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    public String getParentMechanismCode() {
        return parentMechanismCode;
    }

    public void setParentMechanismCode(String parentMechanismCode) {
        this.parentMechanismCode = parentMechanismCode;
    }

    public String getMechanismState() {
        return mechanismState;
    }

    public void setMechanismState(String mechanismState) {
        this.mechanismState = mechanismState;
    }

    public Integer getMechanismSeq() {
        return mechanismSeq;
    }

    public void setMechanismSeq(Integer mechanismSeq) {
        this.mechanismSeq = mechanismSeq;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getOpeAcctId() {
        return opeAcctId;
    }

    public void setOpeAcctId(String opeAcctId) {
        this.opeAcctId = opeAcctId;
    }

    public String getMechanismType() {
        return mechanismType;
    }

    public void setMechanismType(String mechanismType) {
        this.mechanismType = mechanismType;
    }

    public String getSyncSign() {
        return syncSign;
    }

    public void setSyncSign(String syncSign) {
        this.syncSign = syncSign;
    }

    public String getIdentifier() {
        return identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getSocialCreditCode() {
        return socialCreditCode;
    }

    public void setSocialCreditCode(String socialCreditCode) {
        this.socialCreditCode = socialCreditCode;
    }

    @Override
    public String toString() {
        return "SysMechanismEntity{" +
                "mechanismId='" + mechanismId + '\'' +
                ", mechanismName='" + mechanismName + '\'' +
                ", mechanismCode='" + mechanismCode + '\'' +
                ", areaCode='" + areaCode + '\'' +
                ", parentMechanismCode='" + parentMechanismCode + '\'' +
                ", mechanismState='" + mechanismState + '\'' +
                ", mechanismSeq=" + mechanismSeq +
                ", createTime='" + createTime + '\'' +
                ", opeAcctId='" + opeAcctId + '\'' +
                ", syncSign='" + syncSign + '\'' +
                ", identifier='" + identifier + '\'' +
                ", appCode='" + appCode + '\'' +
                ", mechanismType='" + mechanismType + '\'' +
                ", socialCreditCode='" + socialCreditCode + '\'' +
                '}';
    }
}
