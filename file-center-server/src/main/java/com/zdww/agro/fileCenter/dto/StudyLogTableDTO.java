package com.zdww.agro.fileCenter.dto;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class StudyLogTableDTO {

    private String fileName;

    private String themeName;

    private Integer studyNum;

    private Double averageStudyTime;

    private Double totalStudyTime;

    private Double videoTime;

}
