package com.zdww.agro.bi.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;


@Schema(name = "com-wee-easysight-module-sys-entity-MenuDO")
@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
@TableName("members")
public class Members implements Serializable {

	private static final long serialVersionUID = 5855034205383957975L;

    @TableId(type = IdType.AUTO)
    private Long id;

	/**
     * 项目id
     */
    @Schema(name = "项目ID")
    private Long projectId;

    /**
     * 成员类型（管理员，开发者，访客， 拥有者）
     */
    private String type;
    /**
     * 成员名称
     */
    private String userName;

    /**
     * 用户id
     */
    @Schema(name = "项目ID")
    private String userId;

    /**
     * 删除标识
     */
    private Boolean deletedFlag;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    /**
     * 最后修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;
    /**
     * 创建人id
     */
    private String createUserId;

    /**
     * 最后更新人id
     */
    private String updateUserId;
}
