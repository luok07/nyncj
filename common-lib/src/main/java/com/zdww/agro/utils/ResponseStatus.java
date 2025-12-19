package com.zdww.agro.utils;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Getter
@AllArgsConstructor
public enum ResponseStatus {

    SUCCESS(200, "success"),
    FAIL(500, "failed"),

    HTTP_STATUS_200(200, "ok"),
    // 400
    BAD_REQUEST(400, "请求数据格式不正确!"),
    UNAUTHORIZED(401, "登录凭证过期!"),
    FORBIDDEN(403, "没有访问权限!"),
    NOT_FOUND(404, "请求的资源找不到!"),
    // 500
    INTERNAL_SERVER_ERROR(500, "服务器内部错误!"),
    SERVICE_UNAVAILABLE(503, "服务器正忙，请稍后再试!"),
    // 未知异常
    UNKNOWN(10000, "未知异常!"),
    // 自定义
    IS_NOT_NULL(10001,"%s不能为空"),

    MEDIA_TYPE_NOT_SUPPORTED(415,"请求方法不匹配"),

    VALIDATE_NO_PASS(10002,"校验失败"),

    DATA_BASE_OPERATE_ERROR(10003,"数据库操作异常"),
    CAPTCHA_EXPIRED(10004,"验证码已过期"),
    CAPTCHA_ERROR(10005,"验证码输入错误"),
    USER_NOT_FOUND(10006,"用户名不存在"),
    USER_ERROR(1007,"用户名或密码错误"),
    USER_NOT_AVAILABLE(1008,"用户已禁用"),
    USER_IS_LOCKED(1008,"用户已锁定"),
    ;

    public static final List<ResponseStatus> HTTP_STATUS_ALL = Collections.unmodifiableList(
            Arrays.asList(HTTP_STATUS_200, BAD_REQUEST, UNAUTHORIZED, FORBIDDEN, NOT_FOUND, INTERNAL_SERVER_ERROR,
                    SERVICE_UNAVAILABLE, UNKNOWN, IS_NOT_NULL, VALIDATE_NO_PASS, MEDIA_TYPE_NOT_SUPPORTED, DATA_BASE_OPERATE_ERROR
            ));

    /**
     * response code
     */
    private final int responseCode;

    /**
     * description.
     */
    private final String description;





}

