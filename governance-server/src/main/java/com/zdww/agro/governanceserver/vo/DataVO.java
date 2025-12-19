package com.zdww.agro.governanceserver.vo;

import lombok.Data;

import java.util.List;

/**
 * @author liushubo
 * @date 2022-10-12
 */
@Data
public class DataVO {

    private List<CensusVO> list;

    private String ip;
}
