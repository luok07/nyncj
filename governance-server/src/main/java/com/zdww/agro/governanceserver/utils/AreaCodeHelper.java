package com.zdww.agro.governanceserver.utils;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 类描述：行政区划的帮助类
 *
 * @author Lenovo
 */
public final class AreaCodeHelper {



    /**
     * 方法描述：获取行政区划的行政等级
     *
     * @param areaCode 行政区划
     * @return String
     */
    public static final String getAreaCodeLevel(String areaCode) {
        int length = subAreaCode(areaCode).length();
        String level = "1";
        if (length > 0 && length <= 2) {// 省级
            level = "1";
        } else if (length > 2 && length <= 4) { // 市级
            level = "2";
        } else if (length > 4 && length <= 6) { // 县级
            level = "3";
        } else if (length > 6 && length <= 9) { // 乡级
            level = "4";
        } else if (length > 9 && length <= 12) { // 村级
            level = "5";
        }
        return level;
    }

    /**
     * 方法描述：获取行政区划的行政等级两位 01 02 03 04 05
     *
     * @param areaCode 行政区划
     * @return String
     */
    public static final String getAreaCodePart(String areaCode) {
        int length = SearchField.getVaildCode(areaCode).length();
        String level = "1";
        if (length > 0 && length <= 2) {// 省级
            level = "01";
        } else if (length > 2 && length <= 4) { // 市级
            level = "02";
        } else if (length > 4 && length <= 6) { // 县级
            level = "03";
        } else if (length > 6 && length <= 9) { // 乡级
            level = "04";
        } else if (length > 9 && length <= 12) { // 村级
            level = "05";
        }
        return level;
    }

    /**
     * 方法描述：截取areaCode
     *
     * @param areaCode 行政区划
     * @return String
     */
    public static final String subAreaCode(String areaCode) {
        if (areaCode == null) return "";
        if (areaCode.endsWith("0000000000")) {
            areaCode = areaCode.substring(0, 2);
        } else if (areaCode.endsWith("00000000")) {
            areaCode = areaCode.substring(0, 4);
        } else if (areaCode.endsWith("000000")) {
            areaCode = areaCode.substring(0, 6);
        } else if (areaCode.endsWith("000")) {
            areaCode = areaCode.substring(0, 9);
        }
        return areaCode;
    }


    /*****************************************数字馆*******************************************/
    /**
     * 方法描述：获取行政区划的行政等级
     * @param areaCode
     * @return
     */
    public static final Integer getAreaCodeLevel2(String areaCode){
        int length = SearchField.getVaildCode(areaCode).length();
        Integer level = 1;
        if (length > 0 && length <= 2) {// 省级
            level = 1;
        } else if (length > 2 && length <= 4) { // 市级
            level = 2;
        } else if (length > 4 && length <= 6) { // 县级
            level = 3;
        } else if (length > 6 && length <= 9) { // 乡级
            level = 4;
        } else if (length > 9 && length <= 12) { // 村级
            level = 5;
        }
        return level;
    }

}
