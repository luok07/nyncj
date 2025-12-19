package com.zdww.agro.manager.model;

/**
 * @author 张鑫周   用户映射实体类
 * @date 2019/10/25 17:18
 */
public class SysAccountMappings {
    private String accountMappingsKey;

    private String userAcctId;

    private String thirdUserAcct;

    private String platFormId;

    private String createTime;

    public String getUserAcctId() {
        return userAcctId;
    }

    public void setUserAcctId(String userAcctId) {
        this.userAcctId = userAcctId;
    }

    public String getAccountMappingsKey() {
        return accountMappingsKey;
    }

    public void setAccountMappingsKey(String accountMappingsKey) {
        this.accountMappingsKey = accountMappingsKey;
    }

    public String getThirdUserAcct() {
        return thirdUserAcct;
    }

    public void setThirdUserAcct(String thirdUserAcct) {
        this.thirdUserAcct = thirdUserAcct;
    }

    public String getPlatFormId() {
        return platFormId;
    }

    public void setPlatFormId(String platFormId) {
        this.platFormId = platFormId;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }


}
