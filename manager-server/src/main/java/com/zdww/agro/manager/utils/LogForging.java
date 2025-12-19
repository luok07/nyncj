package com.zdww.agro.manager.utils;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;

/**
 * @Description Fortify漏洞之 Log Forging（日志伪造）
 * @Author fenng
 * @Date 14:46
 **/
public class LogForging {

    public static String vaildLog(String logs) {
        List<String> list = new ArrayList<>();
        list.add("%0d");
        list.add("%0a");
        list.add("%0A");
        list.add("%0D");
        list.add("\r");
        list.add("\n");
        String normalize = Normalizer.normalize(logs, Normalizer.Form.NFKC);
        for (String str : list) {
            normalize = normalize.replace(str, "");
        }
        return normalize;
    }
}
