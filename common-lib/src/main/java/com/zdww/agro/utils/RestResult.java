/*
  系统  大后端信息化系统基于微服务架构应用开发项目
  项目  backend-app-standard
  创建时间  2016年11月7日 下午6:03:27
  Copyright (c) 2016, 中国电信甘肃万维公司 All rights reserved.
  中国电信甘肃万维公司 专有/保密源代码,未经许可禁止任何人通过任何* 渠道使用、修改源代码.
 */

package com.zdww.agro.utils;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Map;

/**
 * 类名: RestResult <br/>
 * 功能: rest接口返回的对象数据模型. <br/>
 * 创建日期: 2016年11月7日 下午6:03:27 <br/>
 *
 * @author zhanfc
 * @version V1.0
 * @since Jdk 1.8
 *
 */

@ApiModel
public class RestResult<T> implements Serializable{

	private static final long serialVersionUID = -4484534159809865861L;
	@ApiModelProperty(notes = "返回状态码")
	private String success = SUCCESS_ENUM.SUCCESS.getValue();
	@ApiModelProperty(notes = "接口消息描述")
	private String msg = MSG_ENUM.MSG_001.getValue();
	@ApiModelProperty(notes = "返回的json内容")
	private Map data;

	public RestResult() {
		this.setSuccess(SUCCESS_ENUM.SUCCESS.getValue());
		this.setMsg(MSG_ENUM.MSG_001.getValue());
	}
	private RestResult(String success, String msg) {
		this.success = success;
		this.msg = msg;
	}
	private RestResult(String success) {
		this.success = success;
	}
	private RestResult(String success, String msg, Map data) {
		this.success = success;
		this.msg = msg;
		this.data = data;
	}
	/** 手机系统枚举 */
	public enum SUCCESS_ENUM implements Serializable
	{
		/** 请求【成功】		SUCCESS_OK = "0" **/
		SUCCESS("0"),
		/** 请求【失败】		SUCCESS_NO = "1" **/
		ERROR("1");
		String value = "0";
		SUCCESS_ENUM(String value)
		{
			this.value = value;
		}
		public String getValue()
		{
			return this.value;
		}
	}

	/** 手机系统枚举 */
	public enum MSG_ENUM implements Serializable
	{
		/** 服务端无任何响应 **/
		MSG_001("请求成功"),
		/** 服务端无任何响应 **/
		MSG_002("服务端无任何响应"),
		/** 服务端繁忙，请稍后再尝试	**/
		MSG_003("服务端繁忙，请稍后再尝试"),
		/** 长时间未操作,请您重新登录进行操作	**/
		MSG_004("长时间未操作,请您重新登录后进行操作");
		String value = null;
		MSG_ENUM(String value)
		{
			this.value = value;
		}
		public String getValue()
		{
			return this.value;
		}
	}

	public String getSuccess() {
		return success;
	}

	public void setSuccess(String success) {
		this.success = success;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public Map getData() {
		return data;
	}

	public void setData(Map data) {
		this.data = data;
	}

	public static <T> RestResult<T> createSuccessMsg(String msg) {
		return new RestResult<T>(SUCCESS_ENUM.SUCCESS.getValue(), msg);
	}
	public static <T> RestResult<T> createSuccessMsg(String code, String msg) {
		return new RestResult<T>(code, msg);
	}
	public static <T> RestResult<T> createSuccessMsg(String msg, Map data) {
		return new RestResult<T>(SUCCESS_ENUM.SUCCESS.getValue(), msg, data);
	}
	public static <T> RestResult<T> createSuccessMsg(String successCode ,String msg, Map data) {
		return new RestResult<T>(successCode, msg, data);
	}
	public static <T> RestResult<T> createSuccessMsg() {
		return new RestResult<T>(SUCCESS_ENUM.SUCCESS.getValue());
	}
	public static <T> RestResult<T> createErrorMsg(String msg, Map data) {
		return new RestResult<T>(SUCCESS_ENUM.ERROR.getValue(), msg, data);
	}
	public static <T> RestResult<T> createErrorMsg(String errorCode, String msg) {
		return new RestResult<T>(errorCode, msg);
	}
	public static <T> RestResult<T> createErrorMsg(String msg) {
		return new RestResult<T>(SUCCESS_ENUM.ERROR.getValue(), msg);
	}
	public static <T> RestResult<T> createErrorMsg() {
		return new RestResult<T>(SUCCESS_ENUM.ERROR.getValue());
	}
}
