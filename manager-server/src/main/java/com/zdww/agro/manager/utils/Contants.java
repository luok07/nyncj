package com.zdww.agro.manager.utils;

/**
 * @author everyone
 */
public  class Contants {
    public final static String DATABASE_MYSQL = "mysql";
    public final static String DATABASE_ORACLE = "oracle";
    public final static String DATABASE_SQL_SERVER = "sqlserver";
    public final static String DATABASE_MONGODB = "mongodb";
    /**
     * 元数据分类 基础类
     */
    public final static String METADATA_TYPE_ID = "7afbfb35cd2c11e896c4005056ac10e6";

    /**
     * 目录无条件共享
     */
    public final static String UN_CONDITION_SHARED = "00A";

    /**
     * 目录有条件共享
     */
    public final static String CONDITION_SHARED = "00B";

    /**
     * 不予共享
     */
    public final static String NONE_SHARED = "00C";

    /**
     * 目录共享接口方式
     */
    public final static String SHARED_INTERFACE = "3";

    /**
     * 目录共享数据库方式
     */
    public final static String SHARED_DATABASE = "2";

    /**
     * 目录共享文件方式
     */
    public final static String SHARED_FILE = "1";

    public final static String FLAG_TRUE = "true";

    /**
     * 目录为草稿状态
     */
    public final static String DRAFT_STATE = "1";

    /**
     * 目录为注册状态
     */
    public final static String REGISTERED_STATE = "2";

    /**
     * 目录为已审核状态
     */
    public final static String AUDIT_STATE = "3";

    /**
     * 目录已创建状态
     */
    public final static String CHEECK_RELEASE = "5";

    /**
     * 目录已发布状态
     */
    public final static String HAVA_PUBLISHED = "4";

    /**
     * 目录为非导入数据
     */
    public final static String NOT_IMPORT = "0";

    /**
     * 目录为导入数据
     */
    public final static String IMPORT = "1";

    /**
     * 目录为补全状态
     */
    public final static String COMPLETION_IMPORT = "2";

    /**
     * 目录资源类型为文件
     */
    public final static String FILE = "1";

    /**
     * 目录资源类型为数据库
     */
    public final static String DATABASE = "2";

    /**
     * 目录资源类型为接口
     */
    public final static String INTERFACE = "3";

    /**
     * 互联网数据中心建表失败(表存在)
     */
    public final static String TABLE_EXIST="1";

    /**
     * 互联网数据中心建表失败(建表失败)
     */
    public final static String TABLE_ERROR = "2";

    /**
     * 新增交换任务成功
     */
    public final static String TASK_SUCCESS = "sus";

    /**
     * 采集业务分类编码以2000开头
     */
    public final static String COLLECT_TYPE = "2000";

    /**
     *私有日期长度
     */
    public final static Integer DATA_ITEM_PRIVATE_DATE_LENGTH = 10;

    /**
     *失效时间长度
     */
    public final static Integer DATA_ITEM_VALIDATE_LENGTH = 10;

    /**
     * 元数据为注册状态
     */
    public final static String METADATA_STATE_REGISTER= "1";

    public final static String MANAGER_NAME="admin";
    /**
     * 操作停用
     */
    public final static String CONFIG_STOP="0";
    /**
     * 操作启用
     */
    public final static String CONFIG_START="1";

    /**
     * 平台类型为应用
     */
    public final static String PLATFORMINFO_TYPE="4";

    /**
     * 元数据状态为已审核
     */
    public final static String METADATA_AUDIT="2";
    /**
     * 元数据状态为已发布
     */
    public final static String METADATA_PUBLISH="3";
    /**
     * 元数据状态为注册
     */
    public final static String METADATA_REGISTERED="1";
    /**
     * 工作流类型为数据库
     */
    public final static String WORKFLOW_DATABASE="0";
    /**
     * 工作流类型为文件
     */
    public final static String WORKFLOW_FILE="1";
    /**
     *在目标FTP创建文件夹
     */
    public final static String WORKFLOW_CREATE_DIRECTORY="create_directory";
    /**
     *数据流开启
     */
    public final static String WORKFLOW_START="start";
    /**
     *根据网络类型把执行文件上传至Azkaban
     */
    public final static String WORKFLOW_UPLOAD_AZKABAN="upload_azkaban";
    /**
     *Azkaban根据目录更新频率调度执行
     */
    public final static String WORKFLOW_DISPATCH_EXECUTE="dispatch_execute";
    /**
     *在目标数据库中建表
     */
    public final static String WORKFLOW_CREATE_TABLE="create_table";
    /**
     *执行文件生产服务收到消息后生成执行文件
     */
    public final static String WORKFLOW_PRODUCE_RULEFILE="produce_rulefile";
    /**
     *根据网络类型把执行文件上传至FTP
     */
    public final static String WORKFLOW_UPLOAD_FTP="upload_ftp";
    /**
     *修改目录状态为已创建或者已发布
     */
    public final static String WORKFLOW_UPDATE_STATE="update_state";
    /**
     *kafka服务发送消息
     */
    public final static String WORKFLOW_SEND_MESSAGE="send_message";
    /**
     *数据流结束
     */
    public final static String WORKFLOW_END="end";
    /**
     * 在数据中心数据库中创建表
     */
    public final static String WORKFLOW_CREATE_TABLE_CENTER="create_table_center";
    /**
     * 在数据中心数据库中创建目录
     */
    public final static String WORKFLOW_CREATE_DIRECTORY_CENTER="create_directory_center";
    /**
     * 修改数据库目录状态为已创建
     */
    public final static String WORKFLOW_MODIFY_STATE="modify_state";
    /**
     * Azkaban根据目录更新频率调度执行project进行同步数据
     */
    public final static String WORKFLOW_SCHEDULE_EXECUTE="schedule_execute";
    /**
     * kafka消息订阅系统发送消息触发执行文件生产服务
     */
    public final static String WORKFLOW_POST_MESSAGE="post_message";
    /**
     * 根据网络类型把执行文件上传至FTP，同时删除文件夹rule_file_package_hlw下的执行文件
     */
    public final static String WORKFLOW_UPLOAD_FILE_FTP="upload_file_ftp";
    /**
     * 根据网络类型把执行文件上传至Azkaban，同时删除文件夹rule_file_package_zww下的执行文件
     */
    public final static String WORKFLOW_UPLOAD_FILE_AZKABAN="upload_file_azkaban";
    /**
     * 执行文件生产服务收到消息后生成执行文件
     */
    public final static String WORKFLOW_GENERATE_EXECUTABLE="generate_executable";
    /**
     * 数据流开启
     */
    public final static String WORKFLOW_BEGIN="begin";
    /**
     * 工作流未启动
     */
    public final static String WORKFLOW_UNSTART="0";
    /**
     * 工作流通过
     */
    public final static String WORKFLOW_PASS="2";
    /**
     * 工作流未通过
     */
    public final static String WORKFLOW_NOT_PASS="3";
    /**
     * 流程图高
     */
    public final static String WORKFLOW_HEIGHT="300";
    /**
     * 流程图宽
     */
    public final static String WORKFLOW_WIDTH="800";
    /**
     * 苏周到同步用户
     */
    public final static String IS_SUZHOUDAO="1";
    /**
     * 短信验证前缀
     */
    public final static String APP_CAPTCHA_CODE_KEY="app_captcha_code_key";
    /**
     * 短信验证码在redis中存储时长
     */
    public final static Long CAPTCHA_EXPIRATION = 5 * 60L;
    /**
     * 每一个号码每天短信验证码发送限制次数
     */
    public final static int PER_DAY_REGISTER_NUM = 10;

    public static class App {
        private App() {
        }

        /**
         * 系统配置中的应用注册默认部门ID CODE值
         */
        public static final String APP_REGISTER_DEFAULT_DEPARTMENT_ID_SYS_CONFIG_CODE = "APP_REGISTER_DEFAULT_DEPARTMENT_ID";
        /**
         * 应用注册日志类型
         */
        public static final String APP_REGISTER_LOG_TYPE = "APP_REGISTER";
        /**
         * 应用集合key
         */
        public static final String APP_LIST_KEY = "APP_LIST";
        /**
         * 应用注册日志名称
         */
        public static final String APP_REGISTER_LOG_NAME = "应用注册";
        /**
         * 删除标识 0 正常
         */
        public static final String DEL_FLAG_NORMAL = "0";
        /**
         * 状态常量
         */
        public static final String STATUS = "status";
        /**
         * 状态标识 0 正常
         */
        public static final String STATUS_ONLINE = "1";
        /**
         * 状态标识 1 禁用
         */
        public static final String STATUS_OFFLINE = "2";
        /**
         * 字段name名称
         */
        public static final String NAME = "name";
        /**
         * client_secret正则验证
         */
        public static final String REGX_CLIENT_SECRET = "^[a-zA-Z0-9]{6,16}$";
        /**
         * authorized_grant_types默认值
         */
        public static final String AUTHORIZED_GRANT_TYPES = "authorization_code,password,client_credentials,implicit,refresh_token";
        /**
         * access_token_validity默认超时时长
         */
        public static final Integer ACCESS_TOKEN_VALIDITY_DEFAULT = 43200;
        /**
         * 换行符
         */
        public static final String R = "\r";
        /**
         * 换行符
         */
        public static final String N = "\n";
        /**
         * 应用名称最小长度
         */
        public static final int NAME_MIN_LENGTH = 3;
        /**
         * 应用名称最大长度
         */
        public static final int NAME_MAX_LENGTH = 100;
        /**
         * 用户创建应用标识
         */
        public static final String USER_CREATE_APP_IDENTIFY = "1";
        /**
         * dept_code字段
         */
        public static final String DEPT_CODE_COLUMN_NAME = "dept_code";
        /**
         * app_id
         */
        public static final String APP_ID = "app_id";

        public static final String COMBINATION_APP = "服务编排";

        public static final String DEFAULT_PASS = "zdww@2020";


        public static final int ACCESS_TOKEN_VALIDITY = 43200;

    }
}
