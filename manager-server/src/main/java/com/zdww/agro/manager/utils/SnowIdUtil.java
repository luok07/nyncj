package com.zdww.agro.manager.utils;

import cn.hutool.core.lang.Snowflake;

/**
 * Created by SuperS on 2021/7/6.
 *
 * @author SuperS
 */
public class SnowIdUtil {

    private static final Snowflake SNOW_FLAKE = cn.hutool.core.util.IdUtil.getSnowflake(1, 1);

    public static String generate(String prefix) {
        String snowIdStr = SNOW_FLAKE.nextIdStr();
        if (prefix != null) {
            return prefix.toUpperCase() + snowIdStr;
        }
        return snowIdStr;
    }

}
