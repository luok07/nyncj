package com.zdww.agro.fileCenter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/31 8:36
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class MultipartFileDTO implements Serializable {
    private String taskId;//文件传输任务ID
    private long chunkNumber;//当前为第几分片
    private long chunkSize;//每个分块的大小
    private long totalChunks;//分片总数
    private String identifier;//文件唯一标识
    private MultipartFile file;//分块文件传输对象
}
