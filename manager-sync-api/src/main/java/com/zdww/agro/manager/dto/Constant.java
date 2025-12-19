package com.zdww.agro.manager.dto;
import org.apache.http.HttpStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 统一常量池
 *
 * @author by wenzewoo on 2018/2/4.
 */
public class Constant {
    /**
     * 聚合应用id
     */
    public static final String APP_CLIENT_ID = "AM1424665774336905216";

    /**
     * 业务融合client_id
     */
    public static final String SZSN_YWRH_CLIENT_ID = "AM1424666308422799360";

    public static final String REMOTE_URL = "REMOTE_URL";

    public static final String REMOTE_IP_ADDRESS = "remoteIpAddrs";

    public static final String IP_ADRESS = "ipAdress";

    /**
     * 登录次数redis key
     */
    public static final String LOGIN_NUMBER_KEY = "login:number:";

    /**
     * 标识正常
     */
    public static final Integer UN_LOCK_VALUE = 0;
    /**
     * 标识被锁
     */
    public static final Integer LOCK_VALUE = 1;

    /**
     * 默认的登录失效时长
     */
    public static final Integer DEFAULT_LOGIN_TIMEOUT = 10;

    /**
     * 系统配置登录失败失效时长 单位 分钟
     */
    public static final String LOGIN_FAIL_TIMEOUT_CODE = "LOGIN_FAIL_TIMEOUT";

    /**
     * 默认的登录次数
     */
    public static final Integer DEFAULT_LOGIN_NUMBER = 10;

    /**
     * 系统配置登录次数限制大小code
     */
    public static final String LOGIN_NUMBER_LIMIT_SIZE_CODE = "LOGIN_NUMBER_LIMIT_SIZE";

    public static final String TIME = "time";

    /**
     * 白名单组件 键名
     */
    public static final String IP_WHITE_LIST_GATEWAY_COMPONENT = "IpWhiteListGatewayComponent";
    /**
     * value
     */
    public static final String VALUE = "value";
    /**
     * 索引0
     */
    public static final int INDEX_ZERO = 0;
    /**
     * 盐城其他省市的appid
     */
    public static final String APP_GUID = "appguid";
    /**
     * 换算-1000
     */
    public static final int TRANS_TH = 1000;
    /**
     * 返回json-code
     */
    public static final String RESULT_CODE_KEY = "code";
    /**
     * 左括号
     */
    public static final String LEFT_BRACKET = "(";
    /**
     * 右括号
     */
    public static final String RIGHT_BRACKET = ")";
    /**
     * APP常量key
     */
    public static final String NORMAL_APP_KEY = "app_key";

    /**
     * JSON 资源
     */
    public static final String CONTENT_TYPE = "application/json; charset=utf-8";
    /**
     * admin用户名称
     */
    public static final String ADMIN_USER_NAME = "admin";

    /**
     * 用于江苏接口下发 默认版本号 version字段
     */
    public static final String DEFAULT_VERSION = "1.0";
    /**
     * 接口下发openPath前缀
     */
    public static final String INTERFACE_ISSUED_OPEN_PATH_PREFIX = "/api/interface/issued/";

    /**
     * 接口服务生成相关
     */
    public static class ServiceApiGeneration {
        private ServiceApiGeneration() {
        }

        /**
         * 服务生成前缀标识
         */
        public static final String SERVICE_API_PREFIX_URL = "gateway_service_api_generation_prefix_url";
        /**
         * 服务相关信息uri标识
         */
        public static final String SERVICE_API_URI_KEY = "gateway_service_api_generation_uri_key";
        /**
         * 服务相关信息executeKey标识
         */
        public static final String EXECUTE_KEY = "executeKey";
        /**
         * 服务相关信息executeSql标识
         */
        public static final String EXECUTE_SQL = "executeSql";
        /**
         * 服务生成电话号码
         */
        public static final String SERVICE_BECOMING_PHONE = "SERVICE_BECOMING_PHONE";
        /**
         * 服务生成联系人
         */
        public static final String SERVICE_BECOMING_LINKMAN = "SERVICE_BECOMING_LINKMAN";
        /**
         * 服务生成默认单位
         */
        public static final String SERVICE_BECOMING_UNIT = "SERVICE_BECOMING_UNIT";
        /**
         * 发布前是否测试的系统配置code
         */
        public static final String PRE_RELEASE_TESTING_CODE = "PRE_RELEASE_TESTING";

        /**
         * 服务生成配置集群IP地址
         */
        public static final String SERVICE_API_CLUSTER_CONFIG_PREFIX_URL = "GENERATION_CLUSTER_CONFIG_PREFIX_URL";
    }

    /**
     * 数据源sqlOnAll相关
     */
    public static class DataSourceSqlOnAll {
        private DataSourceSqlOnAll() {
        }

        /**
         * 数据源queryKey在redis中的标识
         */
        public static final String REDIS_DATA_SOURCE_QUERY_KEY = "gateway_data_source_query_key";
        /**
         * 数据源连接名称键值
         */
        public static final String CONNECT_NAME = "connectName";
        /**
         * 数据源key键值
         */
        public static final String QUERY_KEY = "queryKey";
        /**
         * 数据源ID键值
         */
        public static final String DATA_SOURCE_ID = "dataSourceId";
    }

    /**
     * sqlOnAll返回信息中的key值名称
     */
    public static class SqlOnAllResponseDataKey {
        private SqlOnAllResponseDataKey() {
        }

        public static final String DATA = "data";
        public static final String PAGE_NO = "pageNo";
        public static final String PAGE_SIZE = "pageSize";
        public static final String TOTAL_PAGE = "totalPage";
        public static final String TOTAL_RECORD = "totalRecord";
    }

    /**
     * sqlOnAll数据库连接额外参数
     */
    public static class SqlOnAllDataBaseUrlExtraParameter {
        private SqlOnAllDataBaseUrlExtraParameter() {
        }

        public static final String QUESTION_MARK = "?";
        public static final String AND_MARK = "&";
        public static final String MYSQL_USE_UNICODE = "useUnicode";
        public static final String MYSQL_CHARACTER_ENCODING = "characterEncoding";
        public static final String MYSQL_USE_OLD_ALIAS = "useOldAliasMetadataBehavior";
    }

    public static class Code implements HttpStatus {
        private Code() {
        }

        /**
         * feign客户端调用失败
         */
        public static final int SC_FEIGN_FALLBACK = 5001;
    }

    public static class Message {
        private Message() {
        }

        public static final String SC_OK = "操作成功.";
        public static final String SC_INTERNAL_SERVER_ERROR = "操作失败(服务器内部错误).";
        public static final String SC_FEIGN_FALLBACK = "服务器开小差了~请稍后重试!";
        public static final String SC_FORBIDDEN = "没有权限访问该资源~";
        public static final String SC_UNAUTHORIZED = "授权失败~";
    }

    /**
     * 微服务名统一管理
     */
    public static class Service {
        private Service() {
        }

        public static final String FAST_JEE_AUTHORITY = "gateway-authority";
        public static final String FAST_JEE_USER_CENTER = "gateway-system";
        public static final String FAST_JEE_GATEWAY_CORE = "gateway-core";
        public static final String BIG_DATA_SQL_ON_ALL = "sql-on-all";
        public static final String FAST_JEE_GENERATION = "gateway-generation";
        public static final String FAST_JEE_STATS = "gateway-stats";
        public static final String GATEWAY_SENTINEL = "gateway-sentinel";
        public static final String SZSN_AUTH2 = "oauth-server";
    }

    public static class Auth {
        private Auth() {
        }

        public static final String Authorization_HEADER_KEY = "Authorization";
        public static final String Authorization_HEADER_VALUE_PREFIX = "Basic";
        public static final String TOKEN_HEADER = "GatewayAuth";
        public static final String TOKEN_VALUE_PREV = "Bearer ";
        public static final String JWT_SIGNING_KEY = "Gsww";
        /**
         * 标识网关调用者身份
         */
        public static final String CLIENT_ID = "gateway_client_id";
    }

    /**
     * 节点监控字典
     */
    public static class NodeMonitor {
        private NodeMonitor() {
        }

        /**
         * redis锁超时时长
         */
        public static final long REDIS_LOCK_TIME_OUT_SIZE = 15L;
        /**
         * 核心网关名称
         */
        public static final String GATEWAY_CORE_NAME = "gateway-core";
        /**
         * shell脚本属性文件位置
         */
        public static final String SHELL_LOCATION = "shellLocation.properties";
        /**
         * 编号字段
         */
        public static final String CODE = "code";
        /**
         * 状态字段
         */
        public static final String STATUS = "status";
        /**
         * 状态在线value值
         */
        public static final Integer STATUS_ONLINE = 0;
        /**
         * 状态掉线value值
         */
        public static final Integer STATUS_OFFLINE = 1;
        /**
         * 删除常量
         */
        public static final String DEL_FLAG = "delFlag";
        /**
         * 删除标识 0 正常
         */
        public static final String DEL_FLAG_NORMAL = "0";
        /**
         * 删除标识 1 已删除
         */
        public static final String DEL_FLAG_DELETED = "1";
        /**
         * redis锁的key
         */
        public static final String REDIS_LOCK_KEY = "redis_lock_key";
    }

    /**
     * 部门字典
     */
    public static class Department {
        private Department() {
        }

        /**
         * 部门的根ID
         */
        public static final String ROOT_DEPT_ID = "-1";
        /**
         * 部门id的字段名称
         */
        public static final String COLUMN_ID_NAME = "id";
        /**
         * 部门code的字段名称
         */
        public static final String COLUMN_CODE_NAME = "code";
    }

    /**
     * 服务类型字典
     */
    public static class ServiceApiType {
        private ServiceApiType() {
        }

        /**
         * 国家所属服务类型系统配置code
         */
        public static final String NATION_SERVICE_TYPE_SYSTEM_CONFIG = "NATION_SERVICE_TYPE";
        /**
         * 服务类型名称字段
         */
        public static final String NAME = "name";

        /**
         * 服务类型名称字段
         */
        public static final String PREFIX = "AT";

        /**
         * 逻辑删除 正常
         */
        public static final String DEL_FLAG_NORMAL = "0";
        /**
         * 逻辑删除 删除
         */
        public static final String DEL_FLAG_DELETED = "1";

    }

    /**
     * 服务巡检字典
     */
    public static class RoutingInspection {
        private RoutingInspection() {
        }

        /**
         * 服务巡检用户日志名称
         */
        public static final String ROUTING_INSPECTION_USER_LOG_NAME = "服务巡检";
        /**
         * 服务巡检用户日志path变量值
         */
        public static final String ROUTING_INSPECTION_USER_LOG_PATH = "RoutingInspectionCommonService.takeStrategy(String serviceId, Integer strategyId, String username)";
        /**
         * 服务巡检用户日志类型
         */
        public static final String ROUTING_INSPECTION_USER_LOG_TYPE = "ROUTING_INSPECTION";

        public static final Integer CALL_FLAG = 1;
    }

    /***
     * 应用字典
     */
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
    }

    /**
     * 应用IP字典
     */
    public static class AppIp {
        private AppIp() {
        }

        /**
         * 应用ID常量
         */
        public static final String APP_ID = "app_id";
        /**
         * 应用IP状态启用 0
         */
        public static final Integer APP_IP_STATUS_ENABLE_VALUE = 0;
    }

    /**
     * 应用授权字典
     */
    public static class AppAuth {
        private AppAuth() {
        }

        /**
         * 状态
         */
        public static final String STATUS = "status";
        /**
         * 启用
         */
        public static final Integer STATUS_ENABLE = 1;
        /**
         * 禁用
         */
        public static final Integer STATUS_UNABLE = 2;
        /**
         * 逻辑删除 正常状态
         */
        public static final String DEL_FLAG_NORMAL = "0";
        /**
         * 逻辑删除 删除
         */
        public static final String DEL_FLAG_DELETED = "1";
    }

    /***
     * 服务字典
     */
    public static class Serv {
        private Serv() {
        }

        /**
         * 已发布
         */
        public static final String STATUS_ONLINE = "1";
        /**
         * 待发布
         */
        public static final String STATUS_NOT_LINE = "2";
        /**
         * 已下线
         */
        public static final String STATUS_OFFLINE = "3";
    }

    /**
     * 接口字典
     */
    public static class ServiceApi {
        private ServiceApi() {
        }

        public static final String SERVICE_API_ID = "service_api_id";
        public static final String API_ID = "api_id";
        /**
         * del_status列名
         */
        public static final String DEL_STATUS_COLUMN_NAME = "del_status";
        /**
         * id列名
         */
        public static final String ID_COLUMN_NAME = "id";
        /**
         * 系统配置上线下线服务开关名称
         */
        public static final String ON_OFF_NAME = "ON_OFF";
        /**
         * 接口基础信息修改
         */
        public static final String SERVICE_API_UPDATE_BASE_INFO = "SERVICEAPI_UPDATE_BASEINFO";
        /**
         * 状态
         */
        public static final String STATUS = "status";
        /**
         * 已发布
         */
        public static final String STATUS_ONLINE = "1";
        /**
         * 数据协议，restful
         */
        public static final String INNER_AGREEMENT_RESTFUL = "0";
        /**
         * 数据协议，webservice
         */
        public static final String INNER_AGREEMENT_WS = "1";
        /**
         * 数据协议，webservice[SOAP]
         */
        public static final String INNER_AGREEMENT_WS_SOAP = "2";
        /**
         * 服务状态-待发布
         */
        public static final String STATUS_RELEASED = "待发布";
        /**
         * 服务状态-已发布
         */
        public static final String STATUS_PUBLISHED = "已发布";
        /**
         * 接口返回结果加密
         */
        public static final String ENCRYPTION = "1";
        /**
         * 加密
         */
        public static final String IS_ENCRYPTION = "isEncryption";
        /**
         * null值
         */
        public static final String STR_NULL_VALUE = "null";
        /**
         * 特殊处理用于sql 用于列表排序 --> 接口类型名称
         */
        public static final String API_TYPE_NAME = "apiTypeName";
        /**
         * 特殊处理用于sql 用于列表排序 --> 查询语句中的条件
         */
        public static final String SORT_CONDITION = "SA.ServiceApiDTO_";
        /**
         * 特殊处理用于sql 用于列表排序 --> 查询语句中的条件 -> 根据类型名称排序
         */
        public static final String SORT_API_TYPE = "TY.name";
        public static final String BLACK_LIST_KEY = "gateway_service_api_blacklist_start_key";
        public static final String WHITE_LIST_KEY = "gateway_service_api_whitelist_start_key";
        public static final Integer IP_LENGTH = 4;

        /**
         * 服务编排接口所属服务 gateway-combinationd 的服务code
         */
        public static final String GATEWAY_COMBINATIONED_SERVICE_CODE = "S1424542444023844864";
        /**
         * 接口code的前缀
         */
        public static final String PREFIX = "API";

        /**
         * 接口状态-未发布
         */
        public static final Integer STATUS_NO_PUBLISH = 0;

    }

    /**
     * 菜单字典
     */
    public static class Menu {
        private Menu() {
        }

        /**
         * 字段父ID名称
         */
        public static final String PARENT_ID = "parent_id";
        /**
         * 菜单类型-菜单
         */
        public static final String TYPE_MENU = "0";
        /**
         * 菜单类型-按钮
         */
        public static final String TYPE_BTN = "1";
    }

    /**
     * 限流字典
     */
    public static class AppTrafficFlow {
        private AppTrafficFlow() {
        }

        /**
         * 状态正常
         */
        public static final String STATUS_NORMAL = "0";
        /**
         * 逻辑删除 正常
         */
        public static final String DEL_FLAG_NORMAL = "0";
        /**
         * 逻辑删除 删除
         */
        public static final String DEL_FLAG_DELETED = "1";
    }

    /**
     * 删除标记
     */
    public static final String DEL_FLAG = "del_flag";
    /**
     * t_user locked字段-正常
     */
    public static final Integer STATUS_NORMAL = 0;
    /**
     * 删除标志-正常
     */
    public static final String DEL_NORMAL = "0";
    /**
     * 删除标志-已删除
     */
    public static final String DEL_DEL = "1";
    /**
     * 编码
     */
    public static final String UTF8 = "UTF-8";

    /**
     * 编码
     */
    public static final String UTF8_LOW = "utf-8";

    /**
     * 菜单
     */
    public static final String MENU = "0";
    /**
     * 接口信息Redis保存的key
     */
    public static final String SERVICE_API_KEY = "service_api_key";
    /**
     * 节点监控信息Redis保存的key
     */
    public static final String NODE_MONITOR_KEY = "gateway:node_monitor_key";
    /**
     * 登录时RAS公钥秘钥信息在Redis保存的key
     */
    public static final String LOGIN_RSA_INFO = "gateway:login:rsa";
    /**
     * 新增数据源时RAS公钥秘钥信息在Redis保存的key
     */
    public static final String DATASOURCE_RSA_INFO = "gateway:datasource:rsa";

    /**
     * 新增数据源时RAS公钥秘钥信息在Redis保存的key
     */
    public static final String GATEWAY_RSA_INFO = "gateway:config:rsa";
    /**
     * 默认密码加密RSA公钥秘钥信息在Redis保存的key
     */
    //public static final String DEFAULT_PASSWORD_RSA_INFO = "gateway:default:password:rsa";
    /**
     * 网关路由规则id前缀
     */
    public static final String ROUTE_PREFIX = "rule";
    /**
     * 服务状态-待发布
     */
    public static final String SERVICE_STATUS_TO_BEON_LINE = "0";
    /**
     * 服务状态-已发布
     */
    public static final String SERVICE_STATUS_ONLINE = "1";
    /**
     * 服务状态-离线
     */
    public static final String SERVICE_STATUS_OFFLINE = "2";
    /**
     * 超级管理员角色
     */
    public static final String SYS_ADMIN_ROLE = "ROLE_ADMIN";
    /**
     * 用户默认角色
     */
    public static final String SYS_DEFAULT_ROLE = "ROLE_DEFAULT";
    /**
     * 系统初始化参数标识
     */
    public static final Integer SYS_INIT_FLAG = 0;
    /**
     * 系统初始化参数-角色
     */
    public static final String SYS_INIT_FLAG_INDEX = "sys_role";
    /**
     * 系统初始化数据-菜单
     */
    public static final String SYS_INIT_MENU = "sys_menu";
    /**
     * 网关限流单位【秒】
     * 分钟
     */
    public static final Long GATEWAY_LIMIT_UNIT_SEC = 1L;
    /**
     * 网关限流单位【秒】
     * 分钟
     */
    public static final Long GATEWAY_LIMIT_UNIT_MIN = 60L;
    /**
     * 网关限流单位【秒】
     * 小时
     */
    public static final Long GATEWAY_LIMIT_UNIT_HOUR = 3600L;
    /**
     * 网关限流单位【秒】
     * 天
     */
    public static final Long GATEWAY_LIMIT_UNIT_DAY = 86400L;
    /**
     * 用户日志类型-登陆
     */
    public static final String USER_LOG_LOGIN = "LOGIN";
    /**
     * 用户日志类型-操作
     */
    public static final String USER_LOG_OPERATION = "OPERATION";
    /**
     * 用户日志类型-远程订阅
     */
    public static final String USER_LOG_REMOTE_SUBSCRIBE = "REMOTE_SUBSCRIBE";
    /**
     * 用户日志类型-状态推送
     */
    public static final String USER_LOG_STATUS_PUSH = "STATUS_PUSH";
    /**
     * 默认国家组件(国家共享平台授权组件)的组件code
     */
    public static final String NATIONAL_PLATFORM_AUTH_PLUGIN_CODE = "NationalPlatformAuth";
    /**
     * 共享组件code
     */
    public static final String SHARED_PLATFORM_AUTH_PLUGIN_CODE = "AicShareCenterPlatformAuth";

    /**
     * 国家政务服务平台数据共享服务系统组件code
     */
    public static final String NATIONAL_PLATFORM_DATA_SHARE_AUTH_PLUGIN_CODE = "NationalPlatformDataShareAuth";
    /**
     * 默认国家组件(国家共享平台授权组件)的appKey
     */
    public static final String NATIONAL_PLATFORM_CONFIG_APP_KEY = "nationdept";

    /**
     * 默认服务路由响应信息Key
     */
    public static final String VIP_SERVICE_ROUTE_RESPONSE_CONFIG_KEY = "vip_service_route_response_config";


    /**
     * 接口响应平均时间统计信息key
     */
    public static final String SERVICE_API_AVG_RESPONSE_TIME_DO_KEY = "service_api_avg_response_time_do_key";

    /**
     * 国家组件配置维度参数
     */
    public static class NationalPluginConfig {
        private NationalPluginConfig() {
        }

        /**
         * 应用维度
         */
        public static final String APP_CONFIG_APP_KEY = "nationalApp";
        public static final String APP_CONFIG_RID = "nationalApp";
        public static final String APP_CONFIG_SID = "nationalApp";
    }

    /**
     * 系统初始化参数-系统配置
     */
    public static final String SYS_CONFIG = "sys_config";
    /**
     * 超级管理员ID
     */
    public static final int ROLE_ADMIN_ID = 1;
    /**
     * 系统角色--0
     */
    public static final String SYS_ROLE = "0";
    /**
     * 普通角色
     */
    public static final String COMMON_ROLE = "1";
    /**
     * 系统配置code字段名
     */
    public static final String SYS_CONFIG_CODE = "code";
    /**
     * 系统配置CODE值
     */
    public static final String SYS_CONFIG_CODE_VALUE = "DEFAULT_PASS";
    /**
     * 系统默认密码
     */
    public static final String DEFAULT_PASS = "zdww@2020";
    /**
     * 正常请求返回codeint
     */
    public static final int SYS_NORMAL_CODE = 200;
    /**
     * 差异变化 -1为为改变
     */
    public static final long GATEWAY_CHANGE = -1;
    /**
     * 用户表  表字段名
     */
    public static final String USER_NAME = "USER_NAME";

    /***
     * 黑白名单字典
     */
    public static class BlackWhiteList {
        private BlackWhiteList() {
        }

        /**
         * 数据库-表字段名-状态
         */
        public static final String STATUS = "status";
        //白名单
        public static final String WHITE_IP_LIST_KEY = "whiteIpList";
        public static final String WHITE_DEPTMENT_LIST_KEY = "whiteDeptmentList";
        //黑名单
        public static final String BLACK_IP_LIST_KEY = "blackIpList";
        public static final String BLACK_DEPTMENT_LIST_KEY = "blackDeptmentList";
        /**
         * 状态 0:启用
         */
        public static final String STATUS_ON = "0";
        /**
         * 状态 1:禁用
         */
        public static final String STATUS_OFF = "1";
        /**
         * 删除标识：0未删除
         */
        public static final String DEL_NORMAL = "0";
        /**
         * 删除标识：1已删除
         */
        public static final String DEL_DEL = "1";
        /**
         * 白名单
         */
        public static final String TYPE_WHITE_LIST = "1";
        /**
         * 是否是部门数据 0是  1否
         */
        public static final String WHITE_LIST_IS_DEPT_TYPE = "0";
        public static final String WHITE_LIST_NOT_DEPT_TYPE = "1";
        /**
         * 黑名单
         */
        public static final String TYPE_BLACK_LIST = "2";
        /**
         * 数据库-表字段名-接口id
         */
        public static final String API_ID = "api_id";
        /**
         * 数据库-表字段名-类型
         */
        public static final String TYPE = "type";
        /**
         * 数据库-表字段名-IP
         */
        public static final String IP = "ip";
        /**
         * 数据库-表字段名-IP_SEGMENT_END
         */
        public static final String IP_SEGMENT_END = "ip_segment_end";
        /**
         * 部门code
         */
        public static final String DEPT_CODE = "dept_code";
        /**
         * id
         */
        public static final String ID = "id";
    }

    /**
     * 系统code
     */
    public enum SysCode {
        /**
         * 成功
         */
        OK("0", "成功"),
        /**
         * 请求参数错误
         */
        REQ_PARAM_ERROR("1", "请求参数错误"),
        /**
         * 应用不存在
         */
        APP_NOT_EXSIT("-2", "应用不存在"),
        /**
         * IP没有权限
         */
        IP_NO_AUTH("-4", "IP没有权限"),
        /**
         * 签名参数sig校验失败
         */
        SIGN_CHECK_FAIL("-5", "签名参数sig校验失败"),
        /**
         * 请求没有带appguid
         */
        APP_GUID_IS_NOT_EXSIT("-8", "请求中没有appguid"),
        /**
         * 访问频率超限
         */
        ACCESS_FREQUENCY_OVERRUN("-6", "访问频率超限"),
        /**
         *
         */
        INIT_CMPT_JAR_INFO_CALLBACK_FAIL("-7", "网关初始化jar包后的回调函数调用失败"),
        /**
         * rtime超时，与当前时间间隔不能超过10分钟
         */
        R_TIME_IS_EXPIRE("-19", "rtime超时，与当前时间间隔不能超过10分钟"),
        /**
         * 应用调用的API未经用户授权
         */
        API_NOT_AUTH("-20", "应用调用的API未经用户授权"),
        /**
         * refresh_token已失效
         */
        REFRESH_TOKEN_IS_EXPIRE("-21", "refresh_token已失效"),
        /**
         * access_token已失效
         */
        ACCESS_TOKEN_IS_EXPIRE("-22", "access_token已失效"),
        /**
         * 请求失败：国家共享平台鉴权获取密钥超时
         */
        NATION_PLAT_CONNECT_TIMEOUT("-30", "请求失败：国家共享平台鉴权获取密钥超时"),
        /**
         * 国家共享平台鉴权获取密钥参数校验失败
         */
        NATION_PLAT_SECRET_ERROR("-31", "请求失败：国家共享平台鉴权获取密钥参数校验失败"),
        /**
         * 国家共享平台鉴权获取密钥参调用失败
         */
        NATION_PLAT_CALL_SECRET_ERROR("-311", "请求失败：国家共享平台鉴权获取密钥参调用失败"),
        /**
         * 国家共享平台鉴权获取密钥参调用失败
         */
        NATION_PLAT_CALL_SECRET_SUCCESS_BUT_FORMAT_RESPONSE_ERROR("-312", "国家共享数据交换平台获取密钥接口调用失败【调用成功，返回结果解析异常】"),
        /**
         * 国家共享平台鉴权获取密钥参调用失败
         */
        NATION_PLAT_CALL_SECRET_SUCCESS_BUT_RESPONSE_ERROR("-313", "国家共享数据交换平台获取密钥接口调用失败【调用成功，返回结果异常】"),
        /**
         * 国家共享平台鉴权组件管理没有配置对应的参数
         */
        NATION_PLAT_CONFIG_FAIL("-32", "请求失败：国家共享平台鉴权组件管理没有配置对应的参数"),
        /**
         * 国家共享平台鉴权组件配置没有配置对应的参数
         */
        NATION_PLAT_SERVICE_CONFIG_FAIL("-33", "请求失败：国家共享平台鉴权组件配置没有配置对应的参数"),
        /**
         * 国家共享平台鉴权组件封装xml参数失败
         */
        NATION_PLAT_PARAM_XML_FORMAT_FAIL("-34", "请求失败：国家共享平台鉴权组件封装xml参数失败"),
        /**
         * 国家共享平台授权失败
         */
        NATION_PLAT("-35", "请求失败：国家共享平台授权失败"),
        /**
         * 聚合平台鉴权获取密钥超时
         */
        GATEWAY_PLAT_CONNECT_TIMEOUT("-36", "请求失败：聚合平台鉴权获取密钥超时"),
        /**
         * 聚合平台鉴权组件配置没有配置对应的参数
         */
        GATEWAY_PLAT_SERVICE_CONFIG_FAIL("-37", "请求失败：聚合平台鉴权组件配置没有配置对应的参数"),
        /**
         * 聚合平台鉴权组件管理没有配置对应的参数
         */
        GATEWAY_PLAT_CONFIG_FAIL("-38", "请求失败：聚合平台鉴权组件管理没有配置对应的参数"),
        /**
         * 聚合平台鉴权获取密钥参数校验失败
         */
        GATEWAY_PLAT_SECRET_ERROR("-39", "请求失败：聚合平台鉴权获取密钥参数校验失败"),
        /**
         * 聚合平台鉴权失败
         */
        GATEWAY_PLAT("-40", "请求失败：聚合平台鉴权失败"),
        SERVICE_NOT_VISIT("-52", "接口未被订阅，不允许访问"),
        /**
         * token已失效
         */
        EXPIRED_TOKEN("-41", "请求失败：token已失效"),
        /**
         * 无效token
         */
        INVALID_TOKEN("-42", "请求失败：无效token"),
        /**
         * 授权参数解析失败
         */
        AUTH_PARAM("-43", "请求失败：授权参数解析失败"),
        /**
         * 找不到请求路径
         */
        NO_KNOW_REQ("-44", "请求失败：找不到请求路径"),
        /**
         * 请求ip为黑名单
         */
        BLACK_LIST("-45", "请求失败：请求ip为黑名单"),
        /**
         * 请求ip不在应用的绑定ip范围内
         */
        IP_BIND("-46", "请求失败：请求ip不在应用的绑定ip范围内"),
        /**
         * 未备案ip，请确保ip已在管理端备案
         */
        IP_BIND_NO_BANGDING("-47", "请求失败：未备案ip，请确保ip已在管理端备案"),
        /**
         * 接口尚未发布
         */
        SERVICE_NOT_PUBLISH("-48", "请求失败：接口尚未发布"),
        /**
         * 应用没有授权
         */
        AUTH("-49", "请求失败：应用没有授权"),
        /**
         * 国家共享平台鉴权密钥失效，正在刷新中，请30秒后重试
         */
        NATION_PLAT_SIGN_REFRESH("-50", "请求失败：国家共享平台鉴权密钥失效，正在刷新中，请30秒后重试"),
        /**
         * 应用不存在或被禁用，请联系管理员启用后重试
         */
        APP_ENABLE("-51", "请求失败：应用不存在或被禁用，请联系管理员启用后重试"),

        APP_EXPIRED("-52", "请求失败：应用已到期"),
        /**
         * 组件阻断
         */
        CMPT_ERROR("-60", "请求失败：组件阻断"),
        /**
         * 政务服务平台共享资源服务中心授权失败
         */
        AIC_SHARE_CENTER("-97", "请求失败：政务服务平台共享资源服务中心授权失败"),
        /**
         * 政务服务平台共享资源服务中心鉴权组件未配置
         */
        AIC_SHARE_CENTER_PLUGIN_NOT_CONFIG("-98", "请求失败：政务服务平台共享资源服务中心鉴权组件未配置"),
        /**
         * 政务服务平台共享资源服务中心鉴权组件管理没有配置对应的参数
         */
        AIC_SHARE_CENTER_CONFIG_FAIL("-99", "请求失败：政务服务平台共享资源服务中心鉴权组件管理没有配置对应的参数"),
        /**
         * 政务服务平台共享资源服务中心鉴权组件配置没有配置对应的参数
         */
        AIC_SHARE_CENTER_SERVICE_CONFIG_FAIL("-100", "请求失败：政务服务平台共享资源服务中心鉴权组件配置没有配置对应的参数"),
        /**
         * 政务服务平台共享资源服务中心鉴权组件封装参数失败
         */
        AIC_SHARE_CENTER_PARAM_FORMAT_FAIL("-101", "请求失败：政务服务平台共享资源服务中心鉴权组件封装参数失败"),
        /**
         * 调用失败或请求超时
         */
        CALL_FAIL_OR_TIME_OUT("2010", "调用失败或请求超时"),
        /**
         * 密钥解析失败【时间戳超时】
         */
        LOGIN_SIGN_TIMESTAMP_TIMEOUT("11001", "登录失败：密钥解析失败【时间戳超时】"),
        /**
         * 密钥解析失败【密钥为空】
         */
        LOGIN_SIGN_IS_NULL("11002", "登录失败：密钥解析失败【密钥为空】"),
        /**
         * 密钥解析失败
         */
        LOGIN_SIGN_DECODE_FAIL("11003", "登录失败：密钥解析失败"),
        /**
         * 验证码不能为空
         */
        LOGIN_CODE_IS_NULL("11004", "登录失败：验证码不能为空"),
        /**
         * 随机串不能为空
         */
        LOGIN_RANDOM_STR_IS_NULL("11005", "登录失败：随机串不能为空"),
        /**
         * 验证码已过期，请重新输入
         */
        LOGIN_CODE_IS_EXPIRE("11006", "登录失败：验证码已过期，请重新输入"),
        /**
         * 验证码错误，请重新输入
         */
        LOGIN_CODE_IS_ERROR("11007", "登录失败：验证码错误，请重新输入"),
        /**
         * 密钥解析失败
         */
        LOGIN_SIGN_RSA_PUBLICKEY_INVALID("11008", "登录失败：安全组件已过期，请刷新页面重新登录！"),

        /**
         * 用户名或密码为空
         */
        LOGIN_USERNAME_PWD_IS_NULL("11009", "登录失败：用户名或密码为空！"),
        /**
         * 用户不存在
         */
        LOGIN_USER_NOT_EXSIT("11010", "登录失败：用户不存在！"),

        /**
         * 用户名或密码不正确
         */
        LOGIN_USER_PWD_INVALID("11011", "登录失败：用户名或密码不正确！"),
        /**
         * 系统内部异常
         */
        LOGIN_ROLE_IP_IN_BLACK_LIST("110082", "登录失败：当前IP和角色在黑名单中"),
        SYS_ERROR("10014", "系统内部异常"),
        /**
         * 核心网关内部异常
         */
        GATEWAY_ERROR("10000", "核心网关内部异常"),
        /**
         * 真实服务器报错
         */
        REAL_SERVER_ERROR("12000", "真实服务器报错"),
        /**
         * 访问真实接口超时
         */
        REAL_SERVER_TIMEOUT("12001", "访问真实接口超时"),
        /**
         * 访问频率超限【接口熔断】
         */
        ACCESS_FREQUENCY_OVERRUN_SERVER("12100", "访问频率超限【接口熔断】"),
        /**
         * 访问频率超限【每分钟】
         */
        ACCESS_FREQUENCY_OVERRUN_MIN("12101", "访问频率超限【每分钟】"),
        /**
         * 访问频率超限【每小时】
         */
        ACCESS_FREQUENCY_OVERRUN_HOUR("12102", "访问频率超限【每小时】"),
        /**
         * 访问频率超限【每天】
         */
        ACCESS_FREQUENCY_OVERRUN_DAY("12103", "访问频率超限【每天】"),
        /**
         * 访问频率超限【访问总量】
         */
        ACCESS_FREQUENCY_OVERRUN_TOTAL("12104", "访问频率超限【访问总量】"),
        /**
         * 该接口未在该时间开放
         */
        SERVICE_API_CLOSED("12105", "该接口未在该时间开放"),
        /**
         * 不存在该接口限流配置信息
         */
        SERVICE_API_NOT_KOWN("12106", "不存在该接口限流配置信息"),
        /**
         * 服务路由策略报错
         */
        SERVICE_ROUTE_NOT_MATCH_INSTANCE("12107", "服务路由策略未匹配到对应的实例"),
        /**
         * 政务服务平台共享资源服务中心密钥请求成功
         */
        AIC_SHARE_CENTER_SECRET_OK("10", "政务服务平台共享资源服务中心密钥请求成功"),
        /**
         * 政务服务平台共享资源服务中心鉴权获取密钥超时
         */
        AIC_SHARE_CENTER_CONNECT_TIMEOUT("-300", "请求失败：政务服务平台共享资源服务中心鉴权获取密钥超时"),
        /**
         * 政务服务平台共享资源服务中心鉴权获取密钥参数校验失败
         */
        AIC_SHARE_CENTER_SECRET_ERROR("-301", "请求失败：政务服务平台共享资源服务中心鉴权获取密钥参数校验失败"),

        /**
         * 数据适配根据规则CODE找不到对应配置
         */
        RESPONSE_WRAPPER_CONFIG_NOT_FOUND_ERROR("-302", "数据适配根据配置规则CODE找不到对应的配置"),

        /**
         * 数据适配根据规则CODE找不到对应配置
         */
        RESPONSE_WRAPPER_UN_PACKING_ERROR("-303", "数据适配根据配置规则CODE出参拆包失败"),

        SERVICE_API_NOT_EXIST("3000", "核心网关组件请求失败：请求接口不存在"),
        REQUEST_IP_NOT_FIND("-305", "请求失败：获取请求ip失败"),
        NATION_PLAT_XML_HEADER_IS_NULL("-306", "请求失败：国家组件挂载的XML_HEADER配置信息为空"),

        /**
         * 国家共享平台鉴权组件配置没有配置对应的参数
         */
        NATION_PLAT_GET_TOKEN_INFO_FAIL("-304", "获取国家接口TOKEN信息为空,可能是国家共享平台鉴权组件配置没有配置对应的参数或是访问国家秘钥信息接口失败"),

        NATION_PLAT_DATA_SHARE("-102", "请求失败：国家政务服务平台数据共享服务系统授权失败"),
        NATION_PLAT_DATA_SHARE_PLUGIN_NOT_CONFIG("-103", "请求失败：国家政务服务平台数据共享服务系统鉴权组件未配置"),
        NATION_PLAT_DATA_SHARE_CONFIG_FAIL("-104", "请求失败：国家政务服务平台数据共享服务系统鉴权组件管理没有配置对应的参数"),
        NATION_PLAT_DATA_SHARE_SERVICE_CONFIG_FAIL("-105", "请求失败：国家政务服务平台数据共享服务系统鉴权组件配置没有配置对应的参数"),
        NATION_PLAT_DATA_SHARE_PARAM_FORMAT_FAIL("-106", "请求失败：国家政务服务平台数据共享服务系统鉴权组件封装参数失败"),
        NATION_PLAT_DATA_SHARE_PARAM_XML_FORMAT_FAIL("-107", "请求失败：国家政务服务平台数据共享服务系统鉴权组件封装xml参数失败"),
        NATION_PLAT_DATA_SHARE_SECRET_OK("0", "国家政务服务平台数据共享服务系统密钥请求成功"),
        NATION_PLAT_DATA_SHARE_CONNECT_TIMEOUT("-311", "请求失败：国家政务服务平台数据共享服务系统鉴权获取密钥超时"),
        NATION_PLAT_DATA_SHARE_SECRET_FORMAT_ERROR("-313", "请求失败：国家政务服务平台数据共享服务系统获取密钥接口调用成功，返回结果解析异常"),
        NATION_PLAT_DATA_SHARE_SECRET_ERROR("-312", "请求失败：国家政务服务平台数据共享服务系统鉴权获取密钥参数校验失败"),
        PWD_UPDATE_ERROR_RE_PWD_IS_NOT_SAME("700", "新密码与确认密码不相同！"),
        PWD_UPDATE_ERROR_PWD_IS_SAME("701", "新密码不能与旧密码相同！"),
        PWD_UPDATE_ERROR_OLD_PWD_IS_ERROR("702", "旧密码错误！"),
        PARAM_IS_INCOMPLETE("800", "参数不完整！"),
        GATEWAY_TOKEN_NOT_EXIST("900", "非法访问:缺少授权参数！"),
        GATEWAY_TOKEN_IS_INVALID("901", "非法访问:无效授权参数！"),
        /**
         * 调用省级或者平级接口缺少AppGuid
         */
        PROVINCE_AUTH_LACK_APP_GUID("-431", "请求失败：缺少app_guid参数"),
        /**
         * 获取省级TOKEN参数缺失client_id
         */
        PROVINCE_TOKEN_CLIENT_ID_LACK_OR_NOT_CONFIG("-432", "请求失败： client_id参数缺失或未配置"),

        /**
         * 获取省级TOKEN参数缺失client_secret
         */
        PROVINCE_TOKEN_CLIENT_SECRET_LACK_OR_NOT_CONFIG("-433", "请求失败： client_secret参数缺失或未配置"),
        /**
         * 获取省级TOKEN  URL缺失
         */
        PROVINCE_TOKEN_URL_LACK_OR_NOT_CONFIG("-436", "请求失败： URL参数缺失或未配置"),
        /**
         * 缺少appguid
         */
        LACK_OF_APP_GUID("-438", "请求失败: appguid参数缺失"),
        /**
         * 省级授权获取密钥超时
         */
        PROVINCE_AUTH_CONNECT_TIMEOUT("-439", "请求失败：省级授权获取密钥超时"),
        /**
         * 省级授权获取密钥参数校验失败
         */
        PROVINCE_AUTH_SECRET_ERROR("-440", "请求失败：省级授权获取密钥参数校验失败"),
        /**
         * 省级授权获取密钥参数解析失败
         */
        PROVINCE_AUTH_PARAM_PARSE_ERROR("-441", "解析失败：省级授权获取密钥参数解析失败"),
        /**
         * 省级授权获取密钥参数解析失败
         */
        PROVINCE_AUTH_RESULT_ERROR("-442", "请求失败：省级授权接口处理失败, 返回结果异常"),
        /**
         * 缺少appguid
         */
        LACK_OF_PLUGIN_CONFIG_TEMP("-443", "请求失败: 组件配置参数缺失"),
        /**
         * 调用省级或者平级接口缺少AppGuid
         */
        PROVINCE_AUTH_PARAM_LACK("-444", "请求失败：省级授权参数缺失");
        /**
         * code
         */
        private final String code;
        /**
         * name
         */
        private final String name;

        SysCode(String code, String name) {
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

    public enum NationPlatCode {
        /**
         * 获取服务授权秘钥（appsecret）太频繁，请稍后再试！
         */
        NATION_PLAT_NO_REPEAT_REFRESH_APP_SECRET("21012", "获取服务授权秘钥（appsecret）太频繁，请稍后再试！");

        /**
         * code
         */
        private final String code;
        /**
         * name
         */
        private final String name;

        NationPlatCode(String code, String name) {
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

    /**
     * 核心网关gateway-proxy组件相关参数
     */
    public enum GatewayProxyCode {

        REQUEST_CONTEXT_LACK_OF_DATA(300, "核心网关组件请求失败：请求上下文信息requestContext缺少参数"),
        WHITE_COMPONENT_NOT_DATA(301, "网关组件【白名单】基础配置数据为空"),
        BLACK_COMPONENT_NOT_DATA(302, "网关组件【黑名单】基础配置数据为空"),
        APP_LIST_NOT_DATA(303, "系统应用信息不存在"),
        REQUEST_CONTEXT_LACK_OF_REQ_CLIENT_ID(304, "缺少REQ_CLIENT_ID"),
        REQUEST_CONTEXT_LACK_OF_REQ_API_ID(305, "缺少REQ_API_ID"),
        REQUEST_CONTEXT_LACK_OF_GATEWAY_ADDR(306, "缺少Gateway_ADDR"),
        CUSTOM_PLUGIN_LOST(307, "自定义组件信息缺失"),

        SERVICE_API_NOT_EXIST(3000, "核心网关组件请求失败：请求接口不存在");

        /**
         * code
         */
        private final Integer code;
        /**
         * name
         */
        private final String name;

        GatewayProxyCode(Integer code, String name) {
            this.code = code;
            this.name = name;
        }

        public Integer getCode() {
            return code;
        }

        public String getName() {
            return name;
        }
    }

    /**
     * 国家共享平台密钥信息key
     * key:
     */
    public static final String NATIONAL_PLAT_AUTH = "national_plat_auth";
    /**
     * 国家共享平台密钥信息key,部门维度
     * key:
     */
    public static final String NATIONAL_PLAT_DEPT_AUTH = "national_plat_dept_auth";
    /**
     * 国家共享平台密钥信息key,应用维度
     * key:
     */
    public static final String NATIONAL_PLAT_APP_AUTH = "national_plat_app_auth";
    /**
     * 聚合平台鉴权密钥信息key
     * key:
     */
    public static final String GATEWAY_PLAT_AUTH = "gateway_plat_auth";
    /**
     * app对应的access_token
     * key:app的client_id
     * value:access_token
     */
    public static final String APP_TO_ACCESS = "gateway:token:app_to_access:";
    /**
     * app对应的refresh_token
     * key:app的client_id
     * value:refresh_token
     */
    public static final String APP_TO_REFRESH = "gateway:token:app_to_refresh:";
    /**
     * app对应的access_token
     * key:access_token
     * value:app的client_id
     */
    public static final String ACCESS_TO_APP = "gateway:token:access_to_app:";
    /**
     * app对应的refresh_token
     * key:refresh_token
     * value:app的client_id
     */
    public static final String REFRESH_TO_APP = "gateway:token:refresh_to_app:";
    /**
     * 共享资源平台密钥信息key
     * key:
     */
    public static final String AIC_SC_NATIONAL_PLAT_AUTH = "aic_sc_national_plat_auth";
    /**
     * 共享资源平台密钥信息key,部门维度
     * key:
     */
    public static final String AIC_SC_NATIONAL_PLAT_DEPT_AUTH = "aic_sc_national_plat_dept_auth";

    /**
     * 国家政务服务平台数据共享服务系统密钥信息key
     * key:
     */
    public static final String DATA_SHARE_NATIONAL_PLAT_AUTH = "data_share_national_plat_auth";

    /**
     * 国家政务服务平台数据共享服务系统密钥信息key,部门维度
     * key:
     */
    public static final String DATA_SHARE_NATIONAL_PLAT_DEPT_AUTH = "data_share_national_plat_dept_auth";
    /**
     * 获取token
     */
    public static final String AQUIRE_ACCESS_TOKEN = "access_token";
    /**
     * 刷新token
     */
    public static final String AQUIRE_REFRESH_TOKEN = "refresh_token";
    /**
     * 过期时间
     */
    public static final String EXPIRE_TIME = "expires_in";
    public static final String SCOPE = "scope";
    /**
     * token类型
     */
    public static final String AQUIRE_TOKEN_TYPE = "token_type";

    public static class PluginConstant {
        private PluginConstant() {
        }

        /**
         * 组件启用
         */
        public static final Integer PLUGIN_UNLOCK = 0;
        /**
         * 组件禁用
         */
        public static final Integer PLUGIN_LOCK = 1;
        /**
         * redis 组件 键名
         */
        public static final String PLUGIN = "plugin";
        /**
         * 组件默认类型 普通
         */
        public static final Integer PLUGIN_TYPE_DEFAULT = 0;
        /**
         * 组件类型 jar
         */
        public static final Integer PLUGIN_TYPE_JAR = 1;
        /**
         * 自定义组件默认上传中
         */
        public static final Integer UNAVAILABLE = 0;
        /**
         * 组件进度最终　默认为就绪
         */
        public static final Integer AVAILABLE = 2;
        /**
         * 配置后生效
         */
        public static final Integer AVAILABLE_CONFIG = 0;
    }

    public static class PluginConfigConstant {
        private PluginConfigConstant() {
        }

        /**
         * 数据库 用于排序字段
         */
        public static final String PLUGIN_CONTION = "SA.TPluginApiConfig_";
        /**
         * 数据库 用于排序字段
         */
        public static final String NATIONAL_PLUGIN_CONTION = "SA.TNationalPluginConfig_";
        /**
         * 数据库 用于排序字段
         */
        public static final String SHARED_PLUGIN_CONTION = "a.TNationalPluginConfig_";
        /**
         * 默认生效状态　未生效
         */
        public static final Integer DEFAULT_EFFECTIVE = 1;
        /**
         * 组件生效
         */
        public static final Integer ACTIVE_EFFECTIVE = 0;
    }

    /**
     * 系统配置字典值
     */
    public static class SysConfig {
        private SysConfig() {
        }

        /**
         * 默认的系统配置分组集合
         */
        protected static final List<Map<String, String>> DEFAULT_SYS_CONFIG_GROUP_LIST = new ArrayList<>();
        /**
         * 默认的系统配置分组key
         */
        public static final String DEFAULT_SYS_CONFIG_GROUP_KEY = "0";
        /**
         * 默认的系统配置分组value
         */
        public static final String DEFAULT_SYS_CONFIG_GROUP_VALUE = "分组配置";
        /**
         * 默认的系统配置分组基础key
         */
        public static final String DEFAULT_SYS_CONFIG_GROUP_BASIS_KEY = "-1";
        /**
         * 默认的系统配置分组基础value
         */
        public static final String DEFAULT_SYS_CONFIG_GROUP_BASIS_VALUE = "默认分组";
        /**
         * 登录login titel的code
         */
        public static final String LOGIN_TITEL = "LOGIN_TITEL";
        /**
         * 登录login titel的code 的默认值
         */
        public static final String LOGIN_TITEL_DEFALUE = "服务聚合平台";
        /**
         * 登录login 标签页标题code
         */
        public static final String LOGIN_TAB_TITEL = "LOTAB_TITEL";
        /**
         * 登录login 标签页标题code 的默认值
         */
        public static final String LOGIN_TAB_TITEL_DEFALUE = "系统登录";
        /**
         * 首页登录方式的code
         */
        public static final String SYS_LOGIN_MODE = "SYS_LOGIN_MODE";
        /**
         * 首页登录方式的默认值
         */
        public static final String LOGIN_MODE_DEFAULT_VALUE = "GSWW";
        /**
         * 国家接口restful地址
         */
        public static final String NATIONAL_SERVICE_API_RF_URI = "NATIONAL_SERVICE_API_RF_URI";
        /**
         * 国家接口webservice地址
         */
        public static final String NATIONAL_SERVICE_API_WS_URI = "NATIONAL_SERVICE_API_WS_URI";
        /**
         * 响应超时时间阈值
         */
        public static final String RESPONSE_TIMEOUT_THRESHOLD = "RESPONSE_TIMEOUT_THRESHOLD";
        /**
         * stats系统配置code
         */
        public static final String STATS_DATABASE_SYS_CONFIG_CODE = "STATS_DATABASE";
        /**
         * system系统配置code
         */
        public static final String SYSTEM_DATABASE_SYS_CONFIG_CODE = "SYSTEM_DATABASE";
        /**
         * 省级授权参数 clientId
         */
        public static final String PROVINCE_CLIENT_ID = "client_id";
        /**
         * 省级授权参数 clientSecret
         */
        public static final String PROVINCE_CLIENT_SECRET = "client_secret";
        /**
         * 省级授权TOKEN Url
         */
        public static final String PROVINCE_TOKEN_URL = "url";

        /**
         * 用户密码-有效时间【单位:天】
         */
        //public static final String PWD_INDATE = "PWD_INDATE";
        /**
         * 系统默认密码
         */
        public static final String DEFAULT_PASS = "DEFAULT_PASS";
    }

    /**
     * 系统状态
     */
    public enum SysStatus {
        /**
         * 启用
         */
        ON("0", "启用"),
        /**
         * 禁用
         */
        OFF("1", "禁用");

        /**
         * code
         */
        private final String code;
        /**
         * name
         */
        private final String name;

        SysStatus(String code, String name) {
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

    /***
     * 访问计数字典
     */
    public static class FrequencyStatistics {
        private FrequencyStatistics() {
        }

        /**
         * 星期日数字代表
         */
        public static final int SUNDAY_NUMBER = 1;
        /**
         * 一号数字代表
         */
        public static final int MONTH_FIRST_NUMBER = 1;
        /**
         * 日平均数量
         */
        public static final int DAY_AVE_NUMBER = 5;
        /**
         * 访问计数实时刷新key
         */
        public static final String REAL_TIME_REFRESH_NUM = "real_time_refresh_num";
        /**
         * 系统配置访问计数超时时长code
         */
        public static final String ACCESS_COUNT_TIMEOUT_NAME = "ACCESS_TIME";
        /**
         * 系统配置访问计数超时时长默认值
         */
        public static final int ACCESS_COUNT_TIMEOUT_VALUE_DEFAULT = 10;
        /**
         * 月份总数
         */
        public static final int MONTH_NUMBER = 12;
    }

    public static class DataInit {
        private DataInit() {
        }

        public static final String DEFAULT_CMPT_INFO = "execution(public void com.gsww.gateway.core.zuul.component.listerner.DateInitListener.initCmptJarInfo())";
        public static final String DEFAULT_GATEWAY_AUTH_INFO = "execution(public void com.gsww.gateway.core.zuul.module.nationalauth.scheduled.GatewayAuthInfoScheduled.refreshSecret())";
        public static final String DEFAULT_AUTH_INFO = "execution(public void com.gsww.gateway.core.zuul.module.nationalauth.scheduled.AuthInfoScheduled.refreshSecret())";
    }

    public static class DataSourceManager {
        private DataSourceManager() {
        }

        /**
         * 数据库默认排序字段
         */
        public static final String DEFAULT_ORDER_CONDITION = "TServiceApiLimit.update_time";
    }

    /**
     * auth2的部分redis信息前缀
     * password,client_credentials,refresh_token
     */
    public static class Auth2Prefix {
        private Auth2Prefix() {
        }

        public static final String GRANT_TYPE = "grant_type";
        public static final String GRANT_TYPE_CLIENT_CREDENTIALS = "client_credentials";
        public static final String GRANT_TYPE_REFRESH_TOKEN = "refresh_token";
        public static final String REFRESH_TO_ACCESS = "refresh_to_access:";
    }

    /**
     * 字符串true
     */
    public static final String STRING_TRUE = "true";
    /**
     * 缓存response
     */
    public static final String CACH_RESPONSE = "cach_response";

    /**
     * 字符串false
     */
    public static final String STRING_FALSE = "false";

    /**
     * 分组管理
     */
    public static class GroupManager {
        private GroupManager() {
        }

        /**
         * 数据库排序字段
         */
        public static final String DEFAULT_SORT_CONDITION = "TServiceApiGroup.";
        /**
         * redis 键名
         */
        public static final String SERVICE_GROUP = "service_group";
        /**
         * 应用不存在
         */
        public static final String NOT_APP = "null";
    }

    /**
     * 用户在管理台登录方式key
     */
    public static final String USER_LOGIN_TYPE = "loginType";
    /**
     * 用户通过短信验证方式登录key
     */
    public static final String USER_SMS_CODE = "smsCode";

    /**
     * 用户在管理台登录方式
     */
    public enum UserLoginType {
        /**
         * 密码明文
         */
        PASSWORD_CLEARTEXT("0", "密码明文"),
        /**
         * 密码密文
         */
        PASSWORD_CIPHER_TEXT("1", "密码密文"),
        /**
         * 短信验证码
         */
        SMS("2", "短信验证码");
        private final String code;
        private final String name;

        UserLoginType(String code, String name) {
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

    /**
     * 通用操作
     */
    public static class CommStatus {
        private CommStatus() {
        }

        /**
         * 启用
         */
        public static final Integer ENABLE = 0;
        /**
         * 禁用
         */
        public static final Integer DISABLE = 1;
    }

    /**
     * 用户相关
     */
    public static class UserConstant {
        private UserConstant() {
        }

        /**
         * 用户系统角色-超级管理员
         */
        public static final String SYS_ROLE_ADMIN = "1";
        /**
         * 用户系统角色-业务管理员
         */
        public static final String SYS_ROLE_BIZ_ADMIN = "2";
        /**
         * 用户系统角色-普通用户
         */
        public static final String SYS_ROLE_COMMON = "3";
    }

    /**
     * 网关监控
     */
    public static class GateWayMonitor {
        private GateWayMonitor() {
        }

        /**
         * 监控默认参数
         */
        public static final String DEFAULT_DATA = "0";
        /**
         * 默认执行脚本指令
         */
        public static final String DEFAULT_COMMAND = "bash ";
        /**
         * 启动/重启gatewaycore节点
         */
        public static final String MONITOR_ENABLE = "restart ";
        /**
         * 停止gatewaycore节点
         */
        public static final String MONITOR_DISABLE = "stop ";
        /**
         * 默认启用状态-网关监控
         */
        public static final Integer START_STATUS = 0;
        /**
         * 网关监控误差 单位MS
         */
        public static final Integer ERROR_VALUE = 200;
        /**
         * 网关默认开关
         */
        public static final String OPEN = "true";
        /**
         * 网关默认开关-code
         */
        public static final String OPEN_CODE = "GATEWAY_MONITOR_WARNING";
        /**
         * 线程运行状态－开始
         */
        public static final String CURRENT_STATUS_OPEN = "运行中";
        /**
         * 线程运行状态-关闭
         */
        public static final String CURRENT_STATUS_CLOSE = "已关闭";
    }

    public static class DeptApiParam {
        private DeptApiParam() {
        }

        public static final String ENABLED_DEPT_PARAM = "1";
        public static final String NOT_ENABLED_DEPT_PARAM = "0";
        public static final Integer HEADER = 2;
        public static final Integer PARAM = 1;
        public static final String REQUIRED = "0";
        public static final String CHINESE_CHAR = "[\u4e00-\u9fa5]";
        public static final String NBSP = "\u00A0|\u0020|\u3000";
        public static final char AND = '&';
    }

    public static class DateInit {
        private DateInit() {
        }

        public static final String DEFAULT_TRAFFIC_FLOW_INFO = "execution(public * com.gsww.gateway.system.dao.impl.TrafficFlowRedisDaoImpl.batchSaveTrafficFlow(..))";
        public static final String DEFAULT_APP_AUTH_INFO = "execution(public * com.gsww.gateway.system.dao.impl.AuthorizationRedisDaoImpl.batchSaveAppAuthData(..))";
        public static final String DEFAULT_APP_INFO = "execution(public * com.gsww.gateway.system.dao.impl.AppRedisDaoimpl.saveAppList(..))";
    }


    /**
     * 授权回收Code标识
     */
    public static final String AUTHORIZED_RECOVERY = "AUTHORIZED_RECOVERY";

    /**
     * 国家共享平台授权配置 固定值
     */
    public static class UseDeptConfig {
        private UseDeptConfig() {
        }

        /**
         * app_key
         */
        public static final String APP_KEY = "nationdept";
        /**
         * sid
         */
        public static final String S_ID = "nationdept";
        /**
         * rid
         */
        public static final String R_ID = "nationdept";
    }

    /**
     * 资源共享中心平台授权配置 固定值
     */
    public static class AicScUseDeptConfig {
        private AicScUseDeptConfig() {
        }

        /**
         * app_key
         */
        public static final String APP_KEY = "aicScDept";
        /**
         * user_name
         */
        public static final String USER_NAME = "aicScDept";
        /**
         * pass_word
         */
        public static final String PASS_WORD = "aicScDept";
    }

    /**
     * 国家政务服务平台数据共享服务系统组件配置 固定值
     */
    public static class NdsUseDeptConfig {

        private NdsUseDeptConfig() {
        }

        /**
         * app_key
         */
        public static final String APP_KEY = "nationalDataShareDept";

        /**
         * user_name
         */
        public static final String S_ID = "nationalDataShareDept";

        /**
         * pass_word
         */
        public static final String R_ID = "nationalDataShareDept";

    }

    public static class NationalPlatAuth {
        private NationalPlatAuth() {
        }

        public static final String REPEAT_REFRESH_KEY = "national_plat_auth_repeat_refresh_key";
        public static final int DEFAULT_REPEAT_REFRESH_EXPIRE = 30;
        public static final int SIX_HUNDRED_REPEAT_REFRESH_EXPIRE = 600;
    }

    public static class CombinationApi {
        private CombinationApi() {
        }

        public static final String COMBINATION_API_NAME = "编排接口";
    }


    public static class SystemConfigCode {
        private SystemConfigCode() {
        }

        public static final String URL_NATIONAL_CONFIG = "URL_NATIONAL_CONFIG";
    }

    public static class NationalPlatDataShareAuth {
        private NationalPlatDataShareAuth() {
        }

        public static final String NATIONAL_PLAT_DATA_SHARE_AUTH_REPEAT_REFRESH_KEY = "national_plat_data_share_auth_repeat_refresh_key";

        public static final int DEFAULT_REPEAT_REFRESH_EXPIRE = 60;

    }

    /**
     * access_token过期时间30分钟
     */
    public static final long APP_EXPIRED_TIME_ACCESS_TO_APP = 1800000;
    /**
     * access_token过期时间30分钟
     */
    public static final long APP_EXPIRED_TIME_REFRESH_TO_APP = 86400000;

    public static final String DELETE_FLAG = "DELETE";

    public static final String DELETE_ALL_FLAG = "DELETE_ALL";

    public static final String UPDATE_FLAG = "UPDATE";

    /**
     * GZIP
     */
    public static final String GZIP_STR = "GZIP";

    public static class VipRouteConfigConstant {
        public VipRouteConfigConstant() {
        }

        public static final String UPDATE_TIME = "update_time";
        public static final String VIP_ROUTE_CONFIG_NAME = "vip_route_config_name";
        public static final String ID = "id";

        public static final String DEFAULT_RESPONSE_TIME_POLICY_CODE = "RESPONSE_TIME";
    }

    public static final String HTTP_PREFIX = "http://";

    public static class TransformerConstant {
        private TransformerConstant() {

        }

        /**
         * 接口数据适配
         */
        public static final String APP_STATS_FLAG = "1";

        /**
         * 应用数据适配
         */
        public static final String API_STATS_FLAG = "0";

        /**
         * 正常、未删除
         */
        public static final String NORMAL_FLAG = "0";
    }

    public static class BlackListManageConstant {
        private BlackListManageConstant() {

        }

        /**
         * 正常、未删除
         */
        public static final String NORMAL_FLAG = "0";

        /**
         * 删除
         */
        public static final String DELETE_FLAG = "1";
        /**
         * 角色Id
         */
        public static final String ROLE_ID = "role_id";
        /**
         * ip地址
         */
        public static final String IP_ADDRESS = "ip_address";

        /**
         * 删除标志 字段属性
         */
        public static final String DELETE_FLAG_FIELD = "delete_flag";
    }

    /**
     * 安全管理
     */
    public static class SecurityManageConstant {
        private SecurityManageConstant() {

        }

        /**
         * 服务状态：已发布
         */
        public static final int SERVICE_STATUS_PUBLISH = 1;

        /**
         * 服务状态：未发布
         */
        public static final int SERVICE_STATUS_UNPUBLISH = 2;

        /**
         * 服务状态：未发布
         */
        public static final int SERVICE_STATUS_OFFLINE = 3;


        /**
         * 网关实例Redis保存的key
         */
        public static final String GATEWAY_INS_KEY = "gateway:gateway_ins_key:";

    }

    /**
     * 用户组绑定
     */
    public static class UserGroupBindConstant {
        private UserGroupBindConstant() {

        }

        public static final String USER_BIND_REDIS_KEY_PRIFIX = "gateway:sys:userGroupBinding:";
    }

    /**
     * 网关监控
     */
    public static class SystemWarn {
        private SystemWarn() {
        }

        /**
         * 默认启用状态-网关监控
         */
        public static final Integer STATE_ENABLE = 1;
        /**
         * 默认启用状态-网关监控
         */
        public static final Integer STATE_DISABLE = 2;
    }

    /**
     * 服务配置Redis保存的key
     */
    public static final String SERVICE_CONFIG_KEY = "gateway:service_config_key:";

    /**
     * 网关配置Redis保存的key
     */
    public static final String GATEWAY_CONFIG_KEY = "gateway:gateway_config_key:";

    /**
     * 网关申请记录Redis保存的key
     */
    public static final String SERVICE_APPLY_RECORD_KEY = "gateway:service_apply_record_key:";


    /**
     * 网关监控
     */
    public static class GatewayExpand {
        private GatewayExpand() {
        }

        /**
         * 网关扩容jar包推送目录路径
         */
        public static final String GATEWAY_EXPAND_JAR_PATH = "GATEWAY_EXPAND_JAR_PATH";


        /**
         * 网关扩容jar包system本地存放地址
         */
        public static final String GATEWAY_EXPAND_JAR_LOCAL_STORE_PATH = "GATEWAY_EXPAND_JAR_LOCAL_STORE_PATH";

        /**
         * 网关扩容jar包nacos注册地址
         */
        public static final String GATEWAY_EXPAND_JAR_NACOS_ADDRESS = "GATEWAY_EXPAND_JAR_NACOS_ADDRESS";


        /**
         * 网关扩容jar包nacos配置中心地址
         */
        public static final String GATEWAY_EXPAND_JAR_NACOS_CONFIG_ADDRESS = "GATEWAY_EXPAND_JAR_NACOS_CONFIG_ADDRESS";


        /**
         * 网关扩容nginx所在服务器用户名
         */
        public static final String NGINX_SERVER_USER_NAME = "NGINX_SERVER_USERNAME";


        /**
         * 网关扩容nginx所在服务器密码
         */
        public static final String NGINX_SERVER_PASS_WORD = "NGINX_SERVER_PASSWORD";


        /**
         * 网关扩容nginx所在服务器IP地址
         */
        public static final String NGINX_SERVER_IP_ADDRESS = "NGINX_SERVER_IP_ADDRESS";

        /**
         * 网关扩容nginx所在服务器端口号
         */
        public static final String NGINX_SERVER_PORT = "NGINX_SERVER_PORT";


        /**
         * 网关扩容nginx启动脚本路径
         */
        public static final String NGINX_SERVER_START_SHELL_PATH = "NGINX_SERVER_START_SHELL_PATH";


        /**
         * 网关扩容nginx启动配置
         */
        public static final String NGINX_SERVER_CONFIG_PATH = "NGINX_SERVER_CONFIG_PATH";
    }


    /**
     * 服务字典
     */
    public static class ServiceEntity {
        private ServiceEntity() {
        }

        /**
         * 服务code前缀
         */
        public static final String PREFIX = "S";

        /**
         * 逻辑删除 正常
         */
        public static final String DEL_FLAG_NORMAL = "0";
        /**
         * 逻辑删除 删除
         */
        public static final String DEL_FLAG_DELETED = "1";

        /**
         * 服务状态 1.已发布
         */
        public static final String SERVICE_STATUS_PUBLISHED = "1";

        /**
         * 服务状态 2.未发布
         */
        public static final String SERVICE_STATUS_NO_PUBLISH = "2";

        /**
         * 服务状态 3.已下线
         */
        public static final String SERVICE_STATUS_OFFLINE = "3";

        /**
         * 定义nacos下拉的服务id的前缀
         */
        public static final String NACOS_ID = "nacos_";

        /**
         * 定义nacos下拉的服务创建者
         */
        public static final String CREATE_AT_NACOS = "nacos";

        /**
         * 定义服务注册类型是平台注册
         */
        public static final String WEB_TYPE = "1";

        /**
         * 定义服务注册类型是客户端注册
         */
        public static final String CLIENT_TYPE = "2";

        /**
         * 定义服务路径前缀
         */
        public static final String PATH_PRE = "/service/";

    }

    /**
     * 服务类型字典
     */
    public static class ServiceType {
        private ServiceType() {
        }

        /**
         * 服务code前缀
         */
        public static final String PREFIX = "ST";

        /**
         * 逻辑删除 正常
         */
        public static final String DEL_FLAG_NORMAL = "0";
        /**
         * 逻辑删除 删除
         */
        public static final String DEL_FLAG_DELETED = "1";

    }


    /**
     * 系统用户相关
     */
    public static class SysUser {
        private SysUser() {
        }

        /**
         * 用户访问携带的token 的key值
         */
        public static final String USER_TOKEN_HEADER_KEY = "szsnUsertoken";

        /**
         * 用户访问携带的token经过网关解析后的key[将token解析为username]
         */
        public static final String USER_NAME_HEADER_KEY = "szsnUsername";
        /**
         * 用于token在redis中的前缀,username为key
         * 形如gateway:userToken:username:zs
         */
        public static final String USER_TOKEN_REDIS_PREFIX_USERNAME = "gateway:userToken:username:";
        /**
         * 用于token在redis中的前缀,token为key
         * 形如gateway:userToken:token:xxxxxxxx
         */
        public static final String USER_TOKEN_REDIS_PREFIX_TOKEN = "gateway:userToken:token:";

        /**
         * 用户id
         */
        public static final String PLAT_USER_ID = "szsnPlatUserid";

        /**
         * 用户名
         */
        public static final String PLAT_USER_NAME = "szsnPlatUsername";

        /**
         * 用户所在机构集合
         */
        public static final String PLAT_USER_GROUP_LIST = "szsnPlatGroupList";

        /**
         * 用户id
         */
        public static final String PLAT_USER_GROUP_ID = "szsnPlatGroupid";

        /**
         * 用户id
         */
        public static final String PLAT_USER_GROUP_NAME = "szsnPlatGroupname";
    }


    /**
     * 服务分组字典
     */
    public static class ServiceGroup {
        private ServiceGroup() {
        }

        /**
         * 服务code前缀
         */
        public static final String PREFIX = "SG";

        /**
         * 逻辑删除 正常
         */
        public static final String DEL_FLAG_NORMAL = "0";
        /**
         * 逻辑删除 删除
         */
        public static final String DEL_FLAG_DELETED = "1";

    }

    /**
     * 服务实例字典
     */
    public static class ServiceIns {
        private ServiceIns() {
        }

        /**
         * 服务code前缀
         */
        public static final String PREFIX = "SIG";

        /**
         * 逻辑删除 正常
         */
        public static final String DEL_FLAG_NORMAL = "0";
        /**
         * 逻辑删除 删除
         */
        public static final String DEL_FLAG_DELETED = "1";

        /**
         * 是否启用 1启用
         */
        public static final String INS_STATUS_ON = "1";

        /**
         * 是否启用 0停用
         */
        public static final String INS_STATUS_OFF = "0";


        /**
         * 定义nacos下拉的实例id的前缀
         */
        public static final String NACOS_ID = "nacos_";

        /**
         * 定义nacos下拉的实例创建者
         */
        public static final String CREATE_AT_NACOS = "nacos";

        /**
         * 定义实例注册类型是客户端注册
         */
        public static final String CLIENT_TYPE = "2";

    }

    /**
     * 服务Redis保存的key
     */
    public static final String SERVICE_KEY = "gateway:service_key";

    /**
     * 服务实例Redis保存的key
     */
    public static final String SERVICE_INS_KEY = "gateway:serviceIns";

    /**
     * 应用的服务授权Redis保存的key
     */
    public static final String APP_AUTH_KEY = "gateway:app:auth";


    /**
     * 告警配置启用状态
     */
    public static final String SYSTEM_WARN_STARTED = "1";

    /**
     * 告警配置启用状态
     */
    public static final String SYSTEM_WARN_SHUTDOWN = "0";

    /**
     * 默认ip
     */
    public static final String DEFAULT_IP = "0.0.0.0";

    /**
     * 服务申请状态：申请中
     */
    public static final String SERVICE_APPLYING = "1";

    /**
     * 服务申请状态：同意
     */
    public static final String SERVICE_APPLY_APPROVED = "2";

    /**
     * 服务申请状态：驳回
     */
    public static final String SERVICE_APPLY_REJECT = "3";

    /**
     * 服务申请状态：驳回
     */
    public static final String SERVICE_APPLY_CANCEL = "4";

}
