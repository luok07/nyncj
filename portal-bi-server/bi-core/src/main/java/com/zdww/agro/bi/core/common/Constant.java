package com.zdww.agro.bi.core.common;

import java.util.HashSet;
import java.util.Set;

public class Constant {

    public static final int BYTE_BUFFER = 1024;
    public static final int ZERO = 0;
    public static final int TWO = 2;
    public static final int FOUR = 4;
    public static final int SIX = 6;
    public static final double D_ZERO = 0.0;
    public static final String NULL = null;
    public static final String NULL_STR = "";


    //public  static Set<String> methodUrlSet = new HashSet<>();

    /**
     * 用户注册默认角色
     */
    public static final int DEFAULT_REGISTER_ROLE = 5;

    public static final int BUFFER_MULTIPLE = 10;

    //验证码过期时间
    public static final Long PASS_TIME =  50000 * 60 *1000L;

    //根菜单节点
    public static final String ROOT_MENU = "0";

    //菜单类型，1：菜单  2：按钮操作
    public static final int TYPE_MENU = 1;

    //菜单类型，1：菜单  2：按钮操作
    public static final int TYPE_BUTTON = 2;

    public static final boolean isPass=false;

    //启用
    public static final int ENABLE = 1;
    //禁用
    public static final int DISABLE = 0;


    //默认密码未修改
    public static final int DEFAULT_PASSWORD_SATUS = 0;

    public static final String DEFAULT_PD = "8b23e2b110d2dcc4b24918547fb424bc";
    //封存操作
    public static final int SEALUP_OPERATION = 1;

    //用户类型 2:单位联络员 3:体检人员
    public static final int BAOJIAN_USER_TYPE = -2;
    public static final String ORG_USER_TYPE = "2";
    public static final int PHYS_USER_TYPE = 3;

    //状态：0：待启用，1：启用，2：停用(页面做停用操作)，3：锁定(输入密码错误次数过多)，4：删除
    public static final String USER_STATUS_WAIT_TO_ENABLE = "0";
    public static final String USER_STATUS_ENABLE = "1";
    public static final String USER_STATUS_DISABLE = "2";
    public static final String USER_STATUS_LOCKED = "3";
    public static final String USER_STATUS_DELETE = "4";

    public static final int USER_LOCK_TIMES_MIN = 0;
    public static final int USER_LOCK_TIMES = 3;

    //用户档案管理审批状态：变动类型（1：新增；2：修改；3：禁用；4：启用）
    public static final int USER_INFO_MODIFY_TYPE_ADD = 1;
    public static final int USER_INFO_MODIFY_TYPE_EDIT = 2;
    public static final int USER_INFO_MODIFY_TYPE_SEALUP = 3;
    public static final int USER_INFO_MODIFY_TYPE_SEALUP_REALSE = 4;

    //审批状态（0：待审批；1：审批通过；2：审批未通过）
    public static final int USER_INFO_CONFIRM_STATUS_WAIT = 0;
    public static final int USER_INFO_CONFIRM_STATUS_PASS = 1;
    public static final int USER_INFO_CONFIRM_STATUS_FAIL = 2;

    public static final String SAVE_SUCCESS = "保存成功";
    public static final String SAVE_FAIL = "保存失败";

    public static class FilePostFix{
        public static final String ZIP_FILE =".zip";

        protected static final String [] IMAGES ={"jpg", "jpeg", "JPG", "JPEG", "png"};
        protected static final String [] ZIP ={"ZIP","zip","rar","RAR"};
        protected static final String [] VIDEO ={"mp4","MP4","mpg","mpe","mpa","m15","m1v", "mp2","rmvb"};
        protected static final String [] APK ={"apk","exe"};
        protected static final String [] OFFICE ={"xls","xlsx","docx","doc","ppt","pptx"};

    }
    public class FileType{
        public static final int FILE_IMG = 1;
        public static final int FILE_ZIP = 2;
        public static final int FILE_VEDIO= 3;
        public static final int FILE_APK = 4;
        public static final int FIVE_OFFICE = 5;
        public static final String FILE_IMG_DIR= "/img/";
        public static final String FILE_ZIP_DIR= "/zip/";
        public static final String FILE_VEDIO_DIR= "/video/";
        public static final String FILE_APK_DIR= "/apk/";
        public static final String FIVE_OFFICE_DIR= "/office/";
    }

    public class RoleType{
        //超级管理员
        public static final String SYS_ASMIN_ROLE= "sysadmin";
        //管理员
        public static final String ADMIN= "admin";
        //普通用户
        public static final String USER= "user";
    }

    public static final String TOKEN_PRE = "token_";
    public static final String PUBLIC_USER_ACCOUNT_TMP = "publicUserAccountTmp";
    public static final String STATUS = "status";
    public static final String MSG = "msg";
    public static final String RESULT = "result";

    public static final String RESULT_STATUS_FAIL = "0";
    public static final String RESULT_STATUS_SUCC = "200";

    public static final int USER_TYPE_PROVINCE = 1;
    public static final int USER_TYPE_CITY = 2;
    public static final int USER_TYPE_COUNTY = 3;
    public static final int USER_TYPE_ORG = 4;
    public static final int USER_TYPE_DEFAULT= 10;

    public static final String OPERATION_TYPE_LOGIN = "登陆";
    public static final String OPERATION_TYPE_LOGOUT = "登出";
    public static final String OPERATION_TYPE_ADD = "新增";
    public static final String OPERATION_TYPE_UPDATE = "修改";
    public static final String OPERATION_TYPE_DELETE = "删除";
    public static final String OPERATION_TYPE_RESET = "重置";

    public static final String DEVICE_TYPE_WEB = "web端";
    public static final String DEVICE_TYPE_MOBILE = "移动端";
    public static final String COLON = ":";

    public static final String BIRTH_RELATION_BOTH = "1";
    public static final String BIRTH_RELATION_SINGLE= "2";
    public static final String BIRTH_RELATION_NON = "3";


    public static final Long SY_INTERVAL_TIME = 10L;


    public static final String HY_TYPE_FIRST = "1";
    public static final String HY_TYPE_SECOND = "2";
    public static final String HY_TYPE_AGAINT = "3";

}
