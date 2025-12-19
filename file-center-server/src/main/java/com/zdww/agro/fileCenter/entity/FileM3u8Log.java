package com.zdww.agro.fileCenter.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/9/1 8:57
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FileM3u8Log {

    private int id;

    private String fileId;

    private String startTime;

    private String endTime;

    private String isSuccess;




}
