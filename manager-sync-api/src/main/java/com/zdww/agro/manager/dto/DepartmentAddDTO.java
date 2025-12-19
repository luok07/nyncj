package com.zdww.agro.manager.dto;

import java.lang.ref.PhantomReference;

/**
 * @ClassName DepartmentAddDTO
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/26
 * @Version V1.0
 **/

public class DepartmentAddDTO {
    private String code;
    private String name;
    private String parentCode;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParentCode() {
        return parentCode;
    }

    public void setParentCode(String parentCode) {
        this.parentCode = parentCode;
    }

    @Override
    public String toString() {
        return "DepartmentAddDTO{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", parentCode='" + parentCode + '\'' +
                '}';
    }
}
