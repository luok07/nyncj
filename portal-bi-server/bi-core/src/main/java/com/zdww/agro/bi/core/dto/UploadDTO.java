package com.zdww.agro.bi.core.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
@Schema(name = "UploadDTO", description = "上传")
public class UploadDTO implements Serializable {

	@Schema(name = "机构编码,必须要")
	private String orgCode;

	@Schema(name = "附件名称")
	private String qualiFilename;

	@Schema(name = "附件路径")
	private String qualiFilepath;

	@JsonIgnore
	@Schema(name = "错误码")
	private String errorMeg;

	@Schema(name = "是否上传成功")
	private Boolean flag;

}
