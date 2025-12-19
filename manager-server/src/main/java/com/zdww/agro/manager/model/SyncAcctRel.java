package com.zdww.agro.manager.model;


/**
 * Created by zhuyd on 2021/09/13.
 *
 * @author zhuyd
 * @description sync_acct_rel
 * @modify
 */
public class SyncAcctRel {

    private String syncAcctRelId;

    private String userAcctId;

    private String syncUserAcctId;

    public SyncAcctRel() {
    }

    public SyncAcctRel(String syncAcctRelId, String userAcctId, String syncUserAcctId) {
        this.syncAcctRelId = syncAcctRelId;
        this.userAcctId = userAcctId;
        this.syncUserAcctId = syncUserAcctId;
    }

    public String getSyncAcctRelId() {
        return syncAcctRelId;
    }

    public void setSyncAcctRelId(String syncAcctRelId) {
        this.syncAcctRelId = syncAcctRelId;
    }

    public String getUserAcctId() {
        return userAcctId;
    }

    public void setUserAcctId(String userAcctId) {
        this.userAcctId = userAcctId;
    }

    public String getSyncUserAcctId() {
        return syncUserAcctId;
    }

    public void setSyncUserAcctId(String syncUserAcctId) {
        this.syncUserAcctId = syncUserAcctId;
    }

    @Override
    public String toString() {
        return "SyncAcctRel{" +
                "syncAcctRelId='" + syncAcctRelId + '\'' +
                ", UserAcctId='" + userAcctId + '\'' +
                ", SyncUserAcctId='" + syncUserAcctId + '\'' +
                '}';
    }
}
