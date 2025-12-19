package com.zdww.agro.governanceserver.vo;

import com.zdww.agro.governanceserver.entity.SspProblem;
import com.zdww.agro.governanceserver.entity.SspRectity;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ProblemDetailVO {

    private SspProblem sspProblem;
    private SspRectity sspRectity;

}
