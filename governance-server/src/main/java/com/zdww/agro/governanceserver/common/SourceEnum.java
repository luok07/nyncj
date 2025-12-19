package com.zdww.agro.governanceserver.common;

public enum SourceEnum {
    S("市级","2"),
    X("县级","3"),
    Z("镇级","4"),
    C("村级","5"),
    Third("第三方","N")
    ;
    private String name;
    private String value;

    SourceEnum(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }
}
