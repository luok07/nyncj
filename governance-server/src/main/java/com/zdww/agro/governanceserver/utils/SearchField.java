/**
 * 系统  综合办公开发平台-核心业务系统
 * 项目  JZFP-util
 * 创建时间  2015-7-17 下午2:56:31
 * Copyright (c) 2015, 中国电信甘肃万维公司 All rights reserved.
 * 中国电信甘肃万维公司 专有/保密源代码,未经许可禁止任何人通过任何* 渠道使用、修改源代码.
 */

package com.zdww.agro.governanceserver.utils;

/**
 * 类名: SearchField <br/>
 * 功能: TODO ADD FUNCTION. <br/>
 * 创建日期: 2015-7-17 下午2:56:31 <br/>
 *
 * @author vising
 * @version V3.0
 * @since Jdk 1.6
 * @see
 *
 */
public class SearchField {

    public static String getVaildCode(String code){

        StringBuffer stringBuffer = new StringBuffer(code);
        String b=stringBuffer.reverse().toString();
        char[] charArray = b.toCharArray();
        int c = 0;
        for (int i = charArray.length-1; i>=0; i--){
            if(charArray[i]!='0'){
                c = i;
            }
        }
        return code.substring(0, 12-c);
    }

    /**
     * 根据行政区划，返回行政区等级 省级=1，市级=2，县级=3，乡级=4，村级=5，户级=6
     * @author wyy 2016-01-5
     * @param areaCode
     * @return
     */
    public static String getAreaCodeLevel(String areaCode){
        int length = getVaildCode(areaCode).length();
        String level="1";
        if (length>0&&length<=2) {//省级
            level="1";
        }else if(length>2&&length<=4){ //市级
            level="2";
        }else if(length>4&&length<=6){ //县级
            level="3";
        }else if(length>6&&length<=9){ //乡级
            level="4";
        }else if(length>9&&length<=12){ //村级
            level="5";
        }else{
            level="1";
        }
        return level;

    }

    /**
     * 根据行政区划，返回子级行政区等级 省级=1，市级=2，县级=3，乡级=4，村级=5，户级=6
     * @author wyy 2016-01-5
     * @param areaCode
     * @return
     */
    public static String getChildAreaCodeLevel(String areaCode){
        int length = getVaildCode(areaCode).length();
        String level="1";
        if (length>0&&length<=2) {//省级
            level="2";
        }else if(length>2&&length<=4){ //市级
            level="3";
        }else if(length>4&&length<=6){ //县级
            level="4";
        }else if(length>6&&length<=9){ //乡级
            level="5";
        }else if(length>9&&length<=12){ //村级
            level="6";
        }else{
            level="1";
        }
        return level;

    }

    //获取父级区域code
    public static String getPerCode(String code){
        String convertCode = "";
        int length = getVaildCode(code).length();
        if(length<=2 && length>0){
            convertCode = code;
        }else if(length<=4 && length>2){
            convertCode = code.substring(0, 2)+"0000000000";
        }else if(length>4 && length<=6){
            convertCode = code.substring(0, 4)+"00000000";
        }else if(length>6 && length<=9){
            convertCode = code.substring(0, 6)+"000000";
        }else if(length>9 && length<=12){
            convertCode = code.substring(0, 9)+"000";
        }
        return convertCode;
    }

    public static String[] getSearchField(String code){
        String convertCode[] = {};
        int length = getVaildCode(code).length();
        if(length<=2 && length>0){
            convertCode[0] = code;
        }else if(length<=4 && length>2){
            convertCode[0] = code.substring(0, 2)+"0000000000";
        }else if(length>4 && length<=6){
            convertCode[0] = code.substring(0, 4)+"00000000";
        }else if(length>6 && length<=9){
            convertCode[0] = code.substring(0, 6)+"000000";
        }else if(length>9 && length<=12){
            convertCode[0] = code.substring(0, 9)+"000";
        }
        return convertCode;
    }
    public static void main(String[] args) {
        String a = "620301100010";
        System.out.println(getPerCode(a));
    }

    /**
     * 根据areaCode截取有效字段
     * @param code
     * @return
     */
    public static String getVaildCodes(String code){
        if(code.substring(2,12).equals("0000000000")){
            code = code.substring(0,2);
        }else if(code.substring(4,12).equals("00000000")){
            code = code.substring(0,4);
        }else if(code.substring(6,12).equals("000000")){
            code = code.substring(0,6);
        }else if(code.substring(9,12).equals("000")){
            code = code.substring(0,9);
        }
        return code;
    }

}
