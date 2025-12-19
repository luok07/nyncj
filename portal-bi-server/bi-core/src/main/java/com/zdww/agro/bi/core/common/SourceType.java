package com.zdww.agro.bi.core.common;

public enum SourceType {
    /** 资源类型 */
    DATA_SOURCE("数据源"),
    DATA_SET("数据集"),
    DASHBOARD("仪表盘"),
    TEMPLATE("模板"),
    PROJECT("项目"),
    ;

    private String name;

    public String getName() {
        return name;
    }


    SourceType(String name) {
        this.name = name;
    }

}
