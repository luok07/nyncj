package com.zdww.agro.iotserver.common;

public enum DataKeyEnum {
    airTemp("airTemp","空气温度"),
    airHumidity("airHumidity","空气湿度"),
    soilTemp("soilTemp","土壤温度"),
    soilMoisture("soilMoisture","土壤湿度"),
    lightIntensity("lightIntensity","光照强度"),
    dioxideCond("dioxideCond","二氧化碳浓度"),
    WTemp("WTemp","水温值"),
    ph("ph","PH"),
    dissolveO("dissolveO","溶解氧值"),
    soilEC("soilEC","土壤EC值"),
    windDirection("windDirection","风向"),
    windVelocity("windVelocity","风速"),
    dayrain("dayrain","降雨量")
    ;
    private String code;
    private String name;

    private DataKeyEnum(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

}
