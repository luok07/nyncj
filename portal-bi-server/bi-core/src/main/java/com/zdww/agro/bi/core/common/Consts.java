package com.zdww.agro.bi.core.common;

public class Consts {

    /**
     * 当前用户
     */
    public static final String CURRENT_USER = "CURRENT_USER";

    /**
     * 当前平台
     */
    public static final String CURRENT_PLATFORM = "CURRENT_PLATFORM";


    /**
     * auth code key
     */
    public static final String AUTH_CODE = "authCode";


    /**
     * Token 前缀
     */
    public static final String TOKEN_PREFIX = "Bearer ";

    /**
     * Token header名称
     */
    public static final String TOKEN_HEADER_STRING = "Authorization";

    /**
     * Token 用户名
     */
    public static final String TOKEN_USER_NAME = "token_user_name";

    /**
     * Token 创建时间
     */
    public static final String TOKEN_CREATE_TIME = "token_create_time";

    /**
     * 常用图片格式
     */
    public static final String REG_IMG_FORMAT = "^.+(.JPEG|.jpeg|.JPG|.jpg|.PNG|.png|.GIF|.gif)$";

    /**
     * 邮箱格式
     */
    public static final String REG_EMAIL_FORMAT = "^[a-z_0-9.-]{1,64}@([a-z0-9-]{1,200}.){1,5}[a-z]{1,6}$";

    /**
     * 敏感sql操作
     */
    public static final String REG_SENSITIVE_SQL = "drop\\s|alter\\s|grant\\s|insert\\s|replace\\s|delete\\s|truncate\\s|update\\s|remove\\s";


    /**
     * 匹配多行sql注解正则
     */
    public static final String REG_SQL_ANNOTATE = "(?ms)('(?:''|[^'])*')|--.*?$|/\\*[^+]*?\\*/";

    /** app name */
    public static final String APP_NAME = "DataV";
    /** relation */
    public static final String RELATION_TYPE = "2";
    /** dev */
    public static final String ENV_DEV = "dev";
    /** prod */
    public static final String ENV_PROD = "prod";

    /** create time */
    public static final String CREATE_TIME = "createTime";
    /** update time */
    public static final String UPDATE_TIME = "updateTime";
    /** deleted */
    public static final String DELETED_FLAG = "deletedFlag";
    /** 数据集缓存名称 */
    public static final String QUERY_CACHE="QUERY_CACHE";
    /** 缓存超时失效时间 */
    public static final int QUERY_CACHE_TTL= 2*60*60*1000;
    /** 连接空闲释放时间 */
    public static final int QUERY_CACHE_IDLE_TIME= 30*60*1000;

	public static final boolean COMPONENT_TYPE_DELETED_FLAG_FALSE = false;
	public static final boolean COMPONENT_TYPE_DELETED_FLAG_TRUE = true;

}
