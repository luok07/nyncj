package com.zdww.agro.governanceserver.entity;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class UserInfo {

    private String areaCode;
    private String loginAccount;
    private String loginPassword;
    private String mechanismCode;
    private String mechanismId;
    private String mechanismName;
    private String userAcctId;
    private String userEmail;
    private String userName;
    private String userPosition;
    private String userSex;
    private String userTel;
    private String userType;
    private String areaName;

}
