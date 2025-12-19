package com.zdww.agro.governanceserver.qo;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ProblemRectQO {
    private String userKey;
    private String problemId;
    private String measure;
    private String fileIds;
    /* 是否无法处理 1是 0否 */
    private String opFlag;
}
