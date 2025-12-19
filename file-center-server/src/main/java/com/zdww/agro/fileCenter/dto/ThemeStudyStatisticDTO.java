package com.zdww.agro.fileCenter.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ThemeStudyStatisticDTO {

    private String themeName;

    private String personNum;
}
