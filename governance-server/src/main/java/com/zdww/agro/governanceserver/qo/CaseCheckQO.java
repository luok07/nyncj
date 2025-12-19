package com.zdww.agro.governanceserver.qo;

import lombok.Data;

@Data
public class CaseCheckQO {

    private String userKey;
    private String caseId;
    private String checkState;
    private String checkRemark;
}
