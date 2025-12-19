package com.zdww.agro.manager.remoteHystrix;

import com.alibaba.fastjson.JSONObject;
import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.SysAccountClient;
import com.zdww.agro.manager.dto.PageResult;
import com.zdww.agro.manager.dto.SysAccount;
import com.zdww.agro.manager.dto.SysRole;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/6/30 10:04
 **/
@Component
public class SysAccountRemoteHystrix implements SysAccountClient {
    static final ILogger logger = SLoggerFactory.getLogger(SysAccountRemoteHystrix.class);


    @Override
    public PageResult accountList(String loginAccount, int pageSize, int page, String mechanismId, List<String> roleIds, String userState) {
        PageResult pageResult = new PageResult();
        logger.info("出错了，熔断......");
        return pageResult;
    }

    @Override
    public String passwordEdit(String newPassword, String userAcctId) {
        logger.info("出错了，熔断......");
        return null;
    }

    @Override
    public String resetPassword(List<String> groupId) {
        String message = "";
        logger.info("出错了，熔断......");
        return message;
    }

    @Override
    public String accountStart(List<String> groupId) {
        StringBuffer msg = new StringBuffer();
        logger.info("出错了，熔断......");
        return msg.toString();
    }

    @Override
    public String accountStop(List<String> groupId) {
        StringBuffer msg = new StringBuffer();
        logger.info("出错了，熔断......");
        return msg.toString();
    }

    @Override
    public String accountDelete(List<String> groupId) {
        String msg = "";
        logger.info("出错了，熔断......");
        return msg;
    }

    @Override
    public List<SysRole> roleList() {
        List<SysRole> roleList = null;
        logger.info("出错了，熔断......");
        return roleList;
    }

    @Override
    public SysAccount accountAdd(SysAccount sysAccount, String roleId) {
        SysAccount sysaccount = new SysAccount();
        logger.info("出错了，熔断......");
        return sysaccount;
    }

    @Override
    public SysAccount accountUpdate(SysAccount sysAccount, String userAcctId, String roleId) {
        logger.info("出错了，熔断......");
        return sysAccount;
    }

    @Override
    public boolean checkPassword(String userAcctId, String oldPassword) {
        boolean flag = false;
        logger.info("出错了，熔断......");
        return flag;
    }

    @Override
    public PageResult troubleshooting(int pageSize, int page) {
        PageResult pageResult = new PageResult();
        logger.info("出错了，熔断......");
        return pageResult;
    }

    @Override
    public String getAuth(String loginAccount, String platId) {
        String result = "err";
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public Map<String, Object> getSysAccount(String userAcctId) {
        Map<String, Object> accountMap = new HashMap<>();
        logger.info("出错了,熔断......");
        return accountMap;
    }

    @Override
    public String getUserCode(String code) {
        String maxUserCode = "";
        logger.info("出错了，熔断......");
        return maxUserCode;
    }

    @Override
    public boolean checkLoginAccount(String loginAccount) {
        boolean flag = false;
        logger.info("出错了，熔断......");
        return flag;
    }

    @Override
    public Map<String, List<Map<String, Object>>> parameterGet() {
        Map<String, List<Map<String, Object>>> returnMap = new HashMap<>();
        logger.info("出错了，熔断......");
        return returnMap;
    }

    @Override
    public Map<String, Object> accountSync() {
        Map<String, Object> mapResult = new HashMap<>();
        logger.info("出错了，熔断......");
        return mapResult;
    }

    @Override
    public Map<String, Object> accountPush() {
        Map<String, Object> map = new HashMap<>();
        logger.info("出错了，熔断......");
        return map;
    }

    @Override
    public String accountObtain(String clientId) {
        logger.info("出错了，熔断......");
        return "";
    }

    @Override
    public String setLoginAccount(String loginAccount) {
        String flag = "false";
        logger.info("出错了，熔断......");
        return flag;
    }

    @Override
    public Map<String, List<Object>> eCharsGetForEmploy() {
        Map<String, List<Object>> eCharsMap = new HashMap<>();
        logger.info("出错了，熔断......");
        return eCharsMap;
    }

    @Override
    public Map<String, List<Object>> eCharsGetForDegree() {
        Map<String, List<Object>> eCharsMap = new HashMap<>();
        logger.info("出错了，熔断......");
        return eCharsMap;
    }

    @Override
    public Map<String, Object> eCharsGetForTechniclLevel() {
        Map<String, Object> mapList = new HashMap<>();
        logger.info("出错了，熔断......");
        return mapList;
    }

    @Override
    public Map<String, List<Object>> eCharsGetForTeachJob() {
        Map<String, List<Object>> eCharsMap = new HashMap<>();
        logger.info("出错了，熔断......");
        return eCharsMap;
    }

    @Override
    public Map<String, Object> eCharsGetForParty() {
        Map<String, Object> resultMap = new HashMap<>();
        logger.info("出错了，熔断......");
        return resultMap;
    }

    @Override
    public List<Map<String, Object>> eCharsGetForAge() {
        List<Map<String, Object>> ageManyList = new ArrayList<>();
        logger.info("出错了，熔断......");
        return ageManyList;
    }

    @Override
    public Map<String, List<Object>> peopleMany() {
        Map<String, List<Object>> resultMap = new HashMap<>();
        logger.info("出错了，熔断......");
        return resultMap;
    }

    @Override
    public Map<String, List<Object>> peopleManyChange() {
        Map<String, List<Object>> resultMap = new HashMap<>();
        logger.info("出错了，熔断......");
        return resultMap;
    }

    @Override
    public Map<String, Object> allPeopleMany() {
        Map map = new HashMap();
        logger.info("出错了，熔断......");
        return map;
    }

    @Override
    public String getUserLogonStatus(String loginName) {
        String isLoginOut = "false";
        logger.info("出错了，熔断......");
        return isLoginOut;
    }

    @Override
    public void updateLogonStatus(String status, String loginName) {
        logger.info("出错了，熔断......");
    }

    @Override
    public Map<String, Object> getThridAccountInfo(String loginAccout, String thirdUrl) {
        Map<String, Object> result = null;
        logger.info("出错了，熔断......");
        return result;
    }

    @Override
    public Map<String, Object> userGet(String loginName) {
        Map<String, Object> sysAccountMap = null;
        logger.info("出错了，熔断......");
        return sysAccountMap;
    }

    @Override
    public Map<String, Object> loginOut(HttpServletRequest request) {
        Map<String, Object> resMap = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return resMap;
    }

    @Override
    public void singleClose(String accountId) {
        logger.info("出错了，熔断......");
    }
    @Override
    public Map<String,Object> getAccountByloginAccount(String loginAccount){
        Map<String, Object> resMap = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return resMap;
    }

    @Override
    public Map<String, Object> getAccountByUserAcctId(String userAcctId) {
        Map<String, Object> resMap = new HashMap<>(16);
        logger.info("出错了，熔断......");
        return resMap;
    }

    @Override
    public Map<String, Object> getAccountByloginAccountAndAppCode(String loginAccount, String appCode) {
        return null;
    }

    @Override
    public Map<String, Object> findByloginAccount(String loginAccount) {
        return null;
    }

    @Override
    public List<Map<String, Object>> getApplicationInfoList() {
        return null;
    }

    @Override
    public List<String> getAuthrizeApplication(String userAcctId) {
        return null;
    }

    @Override
    public Map<String, Object> convert(String loginAccount, String appCode, String userType) {
        return null;
    }

    @Override
    public Map<String, Object> bindRel(String userAcctId, String syncUserAcctId) {
        return null;
    }

    @Override
    public List<Map<String, String>> getUserNamesByUserIds(List<String> userIds) {
        return null;
    }

    @Override
    public Map<String, Object> getUserInfoByNameAndPhone(String userName, String phone) {
        return null;
    }

    @Override
    public List<Map<String, String>> getAccountMechanismRel(String userAcctId, String mechanismId) {
        return null;
    }

    @Override
    public Map<String, Object> insertUsers(JSONObject paramsMap) {
        return null;
    }
}
