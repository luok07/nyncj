package com.zdww.agro.manager.dto;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import org.springframework.util.Assert;

import java.io.Serializable;

/**
 * @author by wenzewoo on 2018/2/4.
 */
@Getter
public final class RetEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;
    @JSONField(ordinal = 1)
    private int code;
    @JSONField(ordinal = 3)
    private String message;
    @JSONField(ordinal = 4)
    private T body;
    @JSONField(ordinal = 5)
    private long timestamp;

    public RetEntity() {
        this.code = Constant.Code.SC_OK;
        this.message = Constant.Message.SC_OK;
    }

    public RetEntity(Constant.SysCode sysCode) {
        this.code = Integer.parseInt(sysCode.getCode());
        this.message = sysCode.getName();
    }

    public static <T> RetEntity<T> error() {
        return error(null);
    }

    public static <T> RetEntity<T> error(String message) {
        return error(null, message);
    }

    public static <T> RetEntity<T> error(Integer code, String message) {
        if (code == null) {
            code = Constant.Code.SC_INTERNAL_SERVER_ERROR;
        }
        if (message == null) {
            message = Constant.Message.SC_INTERNAL_SERVER_ERROR;
        }
        return build(code, message);
    }

    public static <T> RetEntity<T> error(String message, Integer code) {
        if (code == null) {
            code = Constant.Code.SC_INTERNAL_SERVER_ERROR;
        }
        if (message == null) {
            message = Constant.Message.SC_INTERNAL_SERVER_ERROR;
        }
        return build(code, message);
    }

    public static <T> RetEntity<T> ok(T t) {
        RetEntity<T> ok = new RetEntity<>();
        ok.setCode(Constant.Code.SC_OK)
                .setMessage(Constant.Message.SC_OK).setBody(t).setTimestamp(System.currentTimeMillis());
        return ok;
    }

    public static <T> RetEntity<T> ok() {
        return ok(null);
    }

    public static <T> RetEntity<T> ok(Integer code, String message) {
        if (code == null) {
            code = Constant.Code.SC_OK;
        }
        if (message == null) {
            message = Constant.Message.SC_OK;
        }
        return build(code, message);
    }


    public static <T> RetEntity<T> build(int code, String message) {
        RetEntity<T> ok = new RetEntity<>();
        ok.setCode(code).setMessage(message).setTimestamp(System.currentTimeMillis());
        return ok;
    }

    public static <T> RetEntity<T> build(Constant.SysCode sysCode) {
        RetEntity<T> ok = new RetEntity<>();
        ok.setCode(Integer.parseInt(sysCode.getCode())).setMessage(sysCode.getName()).setTimestamp(System.currentTimeMillis());
        return ok;
    }

    @Override
    public String toString() {
        return JSON.toJSONString(this, true);
    }

    public static <T> RetEntity<T> convert(String jsonString) {
        Assert.hasLength(jsonString, "jsonString is null or empty");
        try {
            return JSON.parseObject(jsonString, new TypeReference<RetEntity<T>>() {
            });
        } catch (Exception e) {
            throw new IllegalArgumentException("jsonString did not comply with the format");
        }
    }

    public RetEntity<T> setCode(int code) {
        this.code = code;
        return this;
    }

    public RetEntity<T> setMessage(String message) {
        this.message = message;
        return this;
    }

    public RetEntity<T> setTimestamp(long timestamp) {
        this.timestamp = timestamp;
        return this;
    }

    public RetEntity<T> setBody(T body) {
        this.body = body;
        return this;
    }

    public boolean success() {
        return code == Constant.Code.SC_OK;
    }

    public boolean failure() {
        return code != Constant.Code.SC_OK;
    }
}
