package com.zdww.agro.exam.core.utils.easyexcel;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Entity基类
 *
 * @author agro
 */
public class BaseEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Excel(name = "序号",index = 1)
    @Getter
    @Setter
    protected int index;
    /**
     * 创建者
     */
    @Getter
    @Setter
    protected String createBy;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Getter
    @Setter
    protected Date createTime;

    /**
     * 更新者
     */
    @Getter
    @Setter
    protected String updateBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Getter
    @Setter
    protected Date updateTime;

    /**
     * 备注
     */
    @Getter
    @Setter
    protected String remark;

    /**
     * 逻辑删除标记（false：正常；true：删除），默认false即未删除
     */
    @Getter
    @Setter
    protected boolean isDeleted = false;

    /**
     * 请求参数
     */
    protected Map<String, Object> params;//NOSONAR

    public Map<String, Object> getParams() {
        if (params == null) {
            params = new HashMap<>();
        }
        return params;
    }

    public void setParams(Map<String, Object> params) {
        this.params = params;
    }
}
