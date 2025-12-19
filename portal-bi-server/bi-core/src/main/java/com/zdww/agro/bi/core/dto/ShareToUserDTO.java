package com.zdww.agro.bi.core.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 用户资源分享实体
 *
 */
@Data
@Schema(name = "用户资源分享")
public class ShareToUserDTO {
    @NotNull
    @Schema(name = "资源id")
    private Long id;
    @Schema(name = "用户id")
    private List<String> userId;
}
