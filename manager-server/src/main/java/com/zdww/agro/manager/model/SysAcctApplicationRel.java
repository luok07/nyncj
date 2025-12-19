package com.zdww.agro.manager.model;
/**
 *用户应用关系实体
 *
 * @author shiwh
 */
public class SysAcctApplicationRel {

    private String acctApplicationId;

    private String userAcctId;

    private String appCode;

    public String getAcctApplicationId() {
        return acctApplicationId;
    }

    public void setAcctApplicationId(String acctApplicationId) {
        this.acctApplicationId = acctApplicationId;
    }

    public String getUserAcctId() {
        return userAcctId;
    }

    public void setUserAcctId(String userAcctId) {
        this.userAcctId = userAcctId;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }
}
