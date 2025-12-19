package com.zdww.agro.fileCenter.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/20 16:44
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class StudyTask {

    private String fileId;

    private String fileGroupId;

    private String fileAddress;

    private String taskName;

    private long videoTime;

    private long studyTime;

    private String isStudyOver;

    private int logId;

    private int studyNum;

    private String m3u8Path;



}
