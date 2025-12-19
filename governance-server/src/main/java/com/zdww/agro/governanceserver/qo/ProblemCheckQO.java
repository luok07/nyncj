package com.zdww.agro.governanceserver.qo;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ProblemCheckQO {

    private String userKey;
    private String problemIds;
    private String checkState;
    private String noPassReason;

}
