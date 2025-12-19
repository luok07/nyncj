package com.zdww.agro.utils;

public  class Contants {
    public static final String EXCHAGNE_PLATFORM= "/exchange/menu/";
    public static final String MANAGEER_PLATFORM="/manager/menu/";
    public static final String EXCHAGNE_PLATFORM_ID= "46214f49d76544d3bb4e439cae0de84b";
    public static final String MANAGEER_PLATFORM_ID="128b24ee3ee1429daf9879e9919bd4a4";
    public static final String PORTAL_PLATFORM_ID="e32fe60a3088430b9271d692c2297ab5";

    public static final String CAPTCHA_SESSION_POINT_KEY="captcha_session_pointx";//session存储验证码信息-位置信息标示符号
    public static final String CAPTCHA_USER_POINT_KEY="captcha_user_pointx";//用户提交的验证码信息-位置信息标示符号

    public static final int imagesNum=31;//素材数量
    /**
     * 验证码因样式问题需要矫正向左偏移10
     */
    public static final double offsetX = -10;
    /**
     * 验证码允许的误差正负4
     */
    public static final double errLimit = 4;
    /**
     * 同一个IP一段时间内请求失败的最大次数
     */
    public static final int maxErrorCount = 10;

    /**
     * 同一个IP限制的时间范围：5分钟内最大允许失败次数20次
     */
    public static final long maxErrorTime = 5 * 60 * 1000L;
    /**
     * 验证码校验成功后返回前端一个随机数据，并存在在会话中，作为验证操作成对出现的依据
     */
    public static final String CHECK_OK = "slideCheckResult";
    /**
     * 验证码校验成功后返回前端一个随机数据，前端登录提交到登录方法和CHECK_OK对比
     */
    public static final String CHECK_LOGIN_OK = "captchaToken";

    /**
     * 登录成功后设置的存储用户信息的Key
     */
    public static final String LOGIN_OK = "sessionUser";

}
