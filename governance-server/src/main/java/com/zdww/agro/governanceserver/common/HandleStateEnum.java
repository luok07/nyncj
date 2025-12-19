package com.zdww.agro.governanceserver.common;

public enum HandleStateEnum {

    // 当前状态 0问题创建 1农业农村局审核下发 -1问题审核不通过  2村整改 3镇审核 -3镇审核不通过 4县审核 -4县审核不通过 5农业农村局复核 -5农业农村局审核不通过
    INIT_PROBLEM("问题创建", "0"),
    NCJ_CHECKED("农业农村局审核下发", "1"),
    NCJ_NOCHECKED("问题审核不通过", "-1"),
    CZG("村整改","2"),
    Z_CHECKED("镇审核通过","3"),
    Z_NOCHECKED("镇审核不通过","-3"),
    X_CHECKED("县审核通过","4"),
    X_NOCHECKED("县审核不通过","-4"),
    NCJ_2_CHECKED("农业农村局复核通过","5"),
    NCJ_2_NOCHECKED("农业农村局复核通过","-5"),
    DEL("删除","9")
    ;
    private String name;
    private String value;

    HandleStateEnum(String name, String value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getValue() {
        return value;
    }

    public static HandleStateEnum get(String value){
        switch (value){
            case "0": return INIT_PROBLEM;
            case "1": return NCJ_CHECKED;
            case "-1": return NCJ_NOCHECKED;
            case "2": return CZG;
            case "3": return Z_CHECKED;
            case "-3": return Z_NOCHECKED;
            case "4": return X_CHECKED;
            case "-4": return X_NOCHECKED;
            case "5": return NCJ_2_CHECKED;
            case "-5": return NCJ_2_NOCHECKED;
            default: return null;
        }
    }

    /* 根据当前状态，获取通过时下个节点的状态 */
    public static HandleStateEnum nextChecked(String value){
        switch (value){
            case "0": return NCJ_CHECKED;
            case "1": return CZG;
            case "2": return Z_CHECKED;
            case "3": return X_CHECKED;
            case "4": return NCJ_2_CHECKED;
            case "-3": return Z_CHECKED;
            case "-4": return Z_CHECKED;
            case "-5": return Z_CHECKED;
            default: return null;
        }
    }

    /* 根据当前状态，获取未通过时下个节点的状态 */
    public static HandleStateEnum nextNoChecked(String value){
        switch (value){
            case "0": return NCJ_NOCHECKED;
            case "2": return Z_NOCHECKED;
            case "3": return X_NOCHECKED;
            case "-3": return Z_NOCHECKED;
            case "4": return NCJ_2_NOCHECKED;
            case "-4": return Z_NOCHECKED;
            case "-5": return Z_NOCHECKED;
            default: return null;
        }
    }
}
