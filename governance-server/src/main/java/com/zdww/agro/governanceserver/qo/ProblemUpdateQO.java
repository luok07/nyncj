package com.zdww.agro.governanceserver.qo;

import lombok.Data;

import java.io.Serializable;

@Data
public class ProblemUpdateQO implements Serializable {
    private static final long serialVersionUID=1L;

    private String id;
    private String typeId;
    private String info;
}
