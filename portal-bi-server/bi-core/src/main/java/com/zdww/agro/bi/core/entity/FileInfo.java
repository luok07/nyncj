package com.zdww.agro.bi.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.ToString;

/**
 * class FileInfo
 *
 */
@Data
@ToString(callSuper = true)
@TableName(value = "file_info")
public class FileInfo {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String type;
    private Long size;
    private String fileKey;
    private byte[] file;
}
