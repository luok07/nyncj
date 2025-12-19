package com.zdww.agro.fileCenter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/16 10:53
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class FileVideoDTO {

    private String fileId;

    private String fileName;

    private String paraName;

    private String themeName;

    private String fileSize;

    private String uploadDate;

    private String isCovertToM3u8Success;


}
