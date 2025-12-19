package com.zdww.agro.iotserver.common;

import java.util.ArrayList;
import java.util.List;

public class CataKeysConstant {

    public final static List<DataKeyEnum> dapeng = new ArrayList<>();
    public final static List<DataKeyEnum> turang = new ArrayList<>();
    public final static List<DataKeyEnum> shuizhi = new ArrayList<>();
    public final static List<DataKeyEnum> qixiang = new ArrayList<>();

    static {
        /* 大棚 */
        dapeng.add(DataKeyEnum.airTemp);
        dapeng.add(DataKeyEnum.airHumidity);
        dapeng.add(DataKeyEnum.soilMoisture);
        dapeng.add(DataKeyEnum.lightIntensity);
        dapeng.add(DataKeyEnum.dioxideCond);

        /* 土壤 */
        turang.add(DataKeyEnum.soilTemp);
        turang.add(DataKeyEnum.soilMoisture);
        turang.add(DataKeyEnum.dioxideCond);
        turang.add(DataKeyEnum.ph);
        turang.add(DataKeyEnum.soilEC);

        /* 水质 */
        shuizhi.add(DataKeyEnum.soilMoisture.WTemp);
        shuizhi.add(DataKeyEnum.dissolveO);

        /* 气象 */
        qixiang.add(DataKeyEnum.airTemp);
        qixiang.add(DataKeyEnum.airHumidity);
        qixiang.add(DataKeyEnum.windDirection);
        qixiang.add(DataKeyEnum.windVelocity);

    }

}
