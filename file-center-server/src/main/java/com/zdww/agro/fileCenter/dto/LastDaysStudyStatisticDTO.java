package com.zdww.agro.fileCenter.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class LastDaysStudyStatisticDTO {

    private List<String> dateList;

    private List<Integer> oneHour;

    private List<Integer> overOneHour;
}
