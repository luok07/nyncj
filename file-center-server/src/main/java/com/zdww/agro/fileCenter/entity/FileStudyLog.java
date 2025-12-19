package com.zdww.agro.fileCenter.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 15:51
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FileStudyLog {

    private int id;

    private String userId;

    private String themeId;

    private String fileId;

    private long studyTime;

    private String isStudyOver;

    private String startTime;

    private String endTime;


}
