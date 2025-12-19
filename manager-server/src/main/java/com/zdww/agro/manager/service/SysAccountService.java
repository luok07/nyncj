package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysAccount;
import com.zdww.agro.manager.model.SysAccountMappings;
import com.zdww.agro.manager.model.SysAccountMiddle;
import com.zdww.agro.manager.model.SysRole;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * 账号管理模块service接口
 *
 * @author lixr
 */

@Transactional
public interface SysAccountService {

    /**
     * 获取用户信息
     * @param loginAccount
     * @return
     */
    public Map<String, Object> getSysAccountByLoginAccount(String loginAccount);
    /**
     * 通过账号与应用编码获取同步用户信息
     * @param loginAccount
     * @return
     */
    Map<String, Object> getAccountByloginAccountAndAppCode(String loginAccount,String appCode);
    /**
     * 用户登陆
     * @param loginName
     * @return
     */
    public Map<String, Object> getSysAccountByLoginName(String loginName);

    /**
     * 通过loginAccount查询同步用户
     * @param loginAccount
     * @return
     */
    Map<String, Object> getSysAccountMiddleByLoginAccount(String loginAccount);

    /**
     * 获取用户账户列表
     * @param loginAccount
     * @param pageSize
     * @param start
     * @param mechanismId
     * @return
     * @throws Exception
     */
    public List<SysAccount> accountList(String loginAccount, int pageSize, int start, String  userState,String userName) throws Exception;

    SysAccount getAccountOne(String loginAccount,String userAcctId,String userName) throws Exception;
    /**
     * 获取用户账户列表总量
     * @param loginAccount
     * @param mechanismId
     * @return
     * @throws Exception
     */
    public Integer accountSize(String loginAccount, String mechanismId, List<String> roleList,String userState,String applicationName) throws Exception;

    /**
     * 查询用户角色列表
     * @param userAcctId
     * @return
     * @throws Exception
     */
    public List<SysRole> findAccountRoleList(String userAcctId) throws Exception;

    /**
     * 获取图片id
     * @throws Exception
     */
    public String getPicId(String userAcctId) throws Exception;

    /**
     * 用户表存入图片id
     * @throws Exception
     */
    public void putPicId(String id,String userAcctId) throws Exception;

    /**
     * 修改密码
     * @param newPwd
     * @param userAcctId
     * @throws Exception
     */
    public void editPassword(String newPwd, String userAcctId) throws Exception;


    void syncPasswordEdit(String newPwd, String userAcctId) throws Exception;
    /**
     * 修改密码
     * @param phone
     * @throws Exception
     */
    public Map<String, Object> findAccountByPhone(String phone) throws Exception;
    /**
     * 修改密码
     * @param email
     * @throws Exception
     */
    public List<Map<String, Object>> findAccountByEmail(String email) throws Exception;

    /**
     * 密码重置
     * @param dataMap
     * @throws Exception
     */
    public void resetPassword(Map dataMap) throws Exception;

    public void updateSyncSign(String syncSign, List<String> userAcctIds)throws Exception;

    /**
     * 通过账户id查询账号信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    public SysAccount findByUserAcctId(String userAcctId) throws Exception;

    /**
     * 启用账户信息
     * @param userAcctId
     * @throws Exception
     */
    public void startAccount(String userAcctId) throws Exception;

    /**
     * 停用账户信息
     * @param userAcctId
     * @throws Exception
     */
    public void stopAccount(String userAcctId) throws Exception;

    /**
     * 删除账号信息
     * @param sysAccount
     * @throws Exception
     */
    public void deleteAccount(SysAccount sysAccount) throws Exception;

    /**
     * 根据userAcctId删除账号信息
     * @param userAcctId
     * @throws Exception
     */
    public void deleteByUserAcctId(String userAcctId) throws Exception;

    /**
     * 新增账户信息
     * @param sysAccount
     * @throws Exception
     */
    public void addAccount(SysAccount sysAccount) throws Exception;

    /**
     * 删除用户角色中间表数据
     * @param getUserAcctId
     * @throws Exception
     */
    public void deleteAccountRole(String getUserAcctId) throws Exception;

    /**
     * 删除用户机构关系表数据
     * @param userAcctId
     * @throws Exception
     */
    void deleteAcctMechanism(String userAcctId) throws Exception;

    /**
     * 保存用户角色信息
     * @param userAcctId
     * @param roleId
     * @throws Exception
     */
    public void saveUserRole(String roleAcctId, String userAcctId, String roleId) throws Exception;

    /**
     * 保存用户机构信息
     * @param acctMechanismId
     * @param userAcctId
     * @param mechanismId
     * @throws Exception
     */
    void saveUserMechanism(String acctMechanismId, String userAcctId, String mechanismId) throws Exception;

    /**
     * 更新账户信息
     * @param sysAccount
     * @throws Exception
     */
    public void updateAccount(SysAccount sysAccount) throws Exception;

    /**
     * 获取用户权限数
     * @param loginAccount
     * @param platId
     * @return
     * @throws Exception
     */
    public List<String> getPlatId(String loginAccount, String platId) throws Exception;

    /**
     * 根据机构主键查询用户信息
     * @param mechanismId
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> findByMechanismId(String mechanismId) throws Exception;

    /**
     * 检测用户账号是否重复
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public Integer checkLoginAccount(String loginAccount)throws Exception;


    /**
     * 获取即将到期的临时账号的信息
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getTemporaryAccountList(String userId, String userState)throws Exception;

    /**
     * 获取所有的临时表sys_account_middle_oa数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAllAccountMiddleOaData()throws Exception;

    /**
     * 获取所有的临时表sys_account_middle_cw数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAllAccountMiddleCwData()throws Exception;

    /**
     * 获取所有的临时表sys_mechanism_middle_yqgx数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAllAccountMiddleYqgxData()throws Exception;

    /**
     * 获取所有的临时表sys_mechanism_middle_dsj数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAllAccountMiddleDsjData()throws Exception;

    /**
     * 删除sys_account_middle_oa表数据
     * @throws Exception
     */
    public void deleteAllAccountMiddleOaData() throws Exception;

    /**
     * 删除sys_account_middle_cw表数据
     * @throws Exception
     */
    public void deleteAllAccountMiddleCwData() throws Exception;

    /**
     * 删除sys_account_middle_yqgx表数据
     * @throws Exception
     */
    public void deleteAllAccountMiddleYqgxData() throws Exception;

    /**
     * 删除sys_account_middle_yqgx表数据
     * @throws Exception
     */
    public void deleteAllAccountMiddleDsjData() throws Exception;

    /**
     * 删除所有数据
     * @throws Exception
     */
    public void deleteAllAccountData() throws Exception;

    /**
     * 查出所有的同步状态为0的数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAccountBySyncSign()throws Exception;

    /* *//**
     * 向临时表sys_account_middle添加数据
     * @param sysAccountMiddle
     * @throws Exception
     *//*
    public void addAccountMiddle( SysAccountMiddle sysAccountMiddle) throws Exception;*/

    /**
     * 获取用户登陆状态
     * @param loginName
     * @return
     * @throws Exception
     */
    public String getUserLogonStatus(String loginName)throws Exception;

    /**
     * 修改用户登陆状态
     * @param status
     * @param loginName
     * @throws Exception
     */
    public void updateLogonStatus(String status, String loginName)throws Exception;

    /**
     * 获取用户账号
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getUserLoginAccount(String loginAccount)throws Exception;

    /**
     * 向临时表sys_account_middle_oa添加数据
     * @param accountList
     * @throws Exception
     */
    public boolean addAccountMiddleOa(List<Map<String, Object>> accountList) throws Exception;

    /**
     * 向临时表sys_account_middle_oa添加数据
     * @param accountList
     * @throws Exception
     */
    public boolean addAccountMiddleCw(List<Map<String, Object>> accountList) throws Exception;

    /**
     * 向临时表sys_mechanism_middle_yqgx添加数据
     * @param accountList
     * @throws Exception
     */
    public boolean addAccountMiddleYqgx(List<Map<String, Object>> accountList) throws Exception;

    /**
     * 向临时表sys_mechanism_middle_dsj添加数据
     * @param accountList
     * @throws Exception
     */
    public boolean addAccountMiddleDsj(List<Map<String, Object>> accountList) throws Exception;

    /**
     * 将sys_account中数据同步标识改为1
     * @param userAcctId
     * @return
     * @throws Exception
     */
    public Integer updateAccountSyncSign(String userAcctId) throws Exception;

    /**
     * 通过机构名称查询机构临时表sys_account_middle_oa信息
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getAccountMiddleOaByLoginAccount(String loginAccount) throws Exception;

    /**
     * 通过机构名称查询机构临时表sys_account_middle_yqgx信息
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getAccountMiddleYqgxByLoginAccount(String loginAccount) throws Exception;

    /**
     * 通过机构名称查询机构临时表sys_account_middle_Cw信息
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getAccountMiddleCwByLoginAccount(String loginAccount) throws Exception;

    /** 通过机构名称查询机构临时表sys_account_middle_dsj信息
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getAccountMiddleDsjByLoginAccount(String loginAccount) throws Exception;

    /**
     * 删除临时表sys_account_middle_oa信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    Integer deleteAccountMiddleOa(String userAcctId) throws Exception;

    /**
     * 删除临时表sys_account_middle_yqgx信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    Integer deleteAccountMiddleYqgx(String userAcctId) throws Exception;

    /**
     * 删除临时表sys_account_middle_yqgx信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    Integer deleteAccountMiddleCw(String userAcctId) throws Exception;

    /**  删除临时表sys_account_middle_dsj信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    Integer deleteAccountMiddleDsj(String userAcctId) throws Exception;

    /**
     *
     * @param sysAccountMappings
     * @return
     * @author 张鑫周
     * @creed: Talk is cheap,show me the code
     * @date 2019/10/28 15:28
     */
    void addSysAccountMappings(SysAccountMappings sysAccountMappings) throws Exception;

    List<Map<String,Object>> selectAccountMapping(String userAcctId)  throws Exception;

    void deleteAccountMappings(String userAcctId)throws Exception;

    /**
     * 获取第三方用户登陆账号
     * @param loginAccount
     * @param thirdUrl
     * @return
     * @throws Exception
     */
    public Map<String,Object> getThridAccountInfo(String loginAccount, String thirdUrl)throws Exception;

    /**
     * 获取机构列表
     */
    public List<Map<String,Object>> selectMachineInfo()throws Exception;

    /**
     * 根据条件获取人数
     */
    public Integer selectManyByWhere(String whereWords)throws Exception;

    /**年龄
     * @param large 小于这个值
     * @param small 大于这个值
     */
    public Integer selectAge(String small, String large)throws Exception;

    /**工作时间
     * @param large 小于这个值
     */
    public Integer selectManyByYear(String large)throws Exception;

    /**最早工作年龄
     */
    public String  selectMinYear()throws Exception;

    /**
     * 获取最大的用户唯一标识码
     * @return
     * @throws Exception
     */
    public String getMaxUserCode() throws Exception;

    /**
     * 删除sys_account中数据
     * @param userIdentityCode
     * @return
     * @throws Exception
     */
    public Integer updateAccountState(String userIdentityCode) throws Exception;

    /**
     * 更新sys_account数据
     * @param mapData
     * @return
     * @throws Exception
     */
    public Integer updateAccountData(Map<String, Object> mapData) throws Exception;

    /**
     * 从测试数据库ykchr中人事系统中间表t_hr_view获取数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getSysAccountByTempView()throws Exception;

    /**
     * 更新测试数据库ykchr中人事系统中间表t_hr_view的标识字段
     * @param userIdentityCode
     * @return
     * @throws Exception
     */
    public void updateTempViewAccountData(String userIdentityCode) throws Exception;

    /**
     * 更新测试数据库test中人事系统中间表t_hr_view的账号信息
     * @param userCode
     * @return
     * @throws Exception
     */
    public void updateTempViewDataLoginAccount(String loginAccount, String userCode) throws Exception;

    /**
     * 通过职工编号查询机构临时表信息
     * @param userCode
     * @return
     * @throws Exception
     */
    public String getAccountMiddleByUserCode(String userCode) throws Exception;

    /**
     * 测试取到的最大UserCode是否重复
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getMaxUsersByUserCode(String userCode) throws Exception;

    /**
     * 获取账号信息为空的账户列表
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<SysAccount> queryAccountByNllLoginAccount(int pageSize, int start) throws Exception;

    /**
     * 获取账号信息为空的账户列表总量
     * @return
     * @throws Exception
     */
    public Integer accountByNllLoginAccountSize() throws Exception;

    /**
     * 获取账号末尾为td账号
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getRepeatAccount() throws Exception;

    /**
     * 获取其中一个虚拟账号的机构主键
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getMechanismIdByFictitiousLoginAccount(String loginAccount) throws Exception;

    /**
     * 获取其中一个虚拟账号的机构主键
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getMechanismIdByRealLoginAccount(String loginAccount) throws Exception;

    /**
     * 合并机构主键
     * @param repeatMechanismId
     * @param realMechanismId
     * @param loginAccount
     * @throws Exception
     */
    public void updateMechanismId(String repeatMechanismId, String realMechanismId, String loginAccount)throws Exception;

    /**
     * 删除虚拟账号
     * @param loginAccount
     * @throws Exception
     */
    public void deleteFictitiousLoginAccount(String loginAccount) throws Exception;

    /**  查询loginAccount 是否已在sys_account中存在
     * @param userIdentityCode
     * @return
     * @throws Exception
     */
    public  List<String> findByLoginAccount(String userIdentityCode) throws Exception;

    /** 删除sysAccount中已存在的账号，再同步
     * @param userIdentityCode
     * @throws Exception
     */
    public void deleteAccountByLoginAccount(String userIdentityCode)throws Exception;

    /**  账号重复查询
     * @param loginAccount
     * @return
     * @throws Exception
     */
    List<String> findRepeatByLoginAccount(String loginAccount)throws Exception;

    /**
     * 获取各应用账号
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getApplicationAcct() throws Exception;

    /**
     * 获取同步账号列表
     * @param start
     * @param pageSize
     * @param loginAccount
     * @param appCode
     * @return
     * @throws Exception
     */
    List<SysAccountMiddle> getMiddleAccount(int start,int pageSize,String loginAccount,String appCode) throws Exception;

    /**
     * 绑定标准账号与同步账号
     * @param acctRelId
     * @param userAcctId
     * @param syncAcctId
     * @throws Exception
     */
    void saveBindAccount(String acctRelId,String userAcctId,String syncAcctId) throws Exception;

    /**
     * 查询绑定的账号
     * @param userAcctId
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getBindAccount(String userAcctId) throws Exception;

    /**
     * 查询应用信息
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getApplicationInfoList() throws Exception;

    List<Map<String,Object>> getAccountList(String appCode,String mechanismId,String roleId,String createDate) throws Exception;

    List<Map<String,Object>> getSyncAccountList(String appCode,String createDate) throws Exception;

    List<Map<String,Object>> getAccountByAppCodeAndCreateDate(String appCode,String createDate) throws Exception;

    Map<String,Object> getSyncAccountOne(String appCode,String loginAccount) throws Exception;

    void deleteUser(String appCode,String loginAccount) throws Exception;

    /**
     * 通过应用名称获取应用信息
     * @param appName
     * @return
     * @throws Exception
     */
    Map<String,Object> getAppInfoByAppName(String appName) throws Exception;

    /**
     * 查询用户类型
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getUserTypeList(String userTypeId) throws Exception;

    /**
     * 查询用户类型Id
     * @return
     * @throws Exception
     */
    String getUserTypeId() throws Exception;

    /**
     * 获取用户信息
     * @param userAcctId
     * @throws Exception
     */
    public Map<String,Object> getAccount (String userAcctId) throws Exception;

    /**
     * 编辑用户信息
     * @param sysAccount
     * @throws Exception
     */
    public void EditAccount (SysAccount sysAccount) throws Exception;

    /**
     * 同步用户插入同步表
     * @param map
     * @throws Exception
     */
    void insertAccountMiddle(Map<String,Object> map) throws Exception;

    /**
     * 更新同步用户信息
     * @param map
     * @throws Exception
     */
    void updateMiddleAccount(Map<String,Object> map) throws Exception;

    /**
     * 获取消息通知状态
     * @param appCode
     * @throws Exception
     */
    public int getNeedNotfiy(String appCode) throws Exception;

    /**
     * 获取消息通知地址
     * @param appCode
     * @throws Exception
     */
    public String getNotfiyUrl(String appCode) throws Exception;

    /**
     * 修改密码-获取验证码校验
     * @param loginAccount
     * @param phone
     * @param emailAddress
     * @return
     */
    public Map<String, Object> getSysAccount(String loginAccount, String phone, String emailAddress);

    /**
     * 用户头像id
     * @param userAcctId
     * @param avatarId
     * @return
     */
    public void updateAvatarId(String userAcctId, String avatarId);

    /**
     * 检查弱密码
     * @param userAcctId
     * @throws Exception
     */
    public String checkPwd(String userAcctId) throws Exception;
    /**
     * 获取同步账号密码
     * @param userAcctId
     * @throws Exception
     */
    String getSyncAccountPwd(String userAcctId)throws Exception;

    /**
     * 查询业务的账号
     * @param loginAccount
     * @param appCode
     * @return
     * @throws Exception
     */
    Map<String,Object> getByAccountAndCode(String loginAccount, String appCode) throws Exception;

    /**
     * 查询业务的账号
     * @param appCode
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> findSyncByAppCode(String appCode) throws Exception;

    /**
     * 查询业务的账号
     * @param syncAcctId
     * @return
     * @throws Exception
     */
    Map<String, Object> findBySyncAcctId(String syncAcctId) throws Exception;

    /**
     * 查询业务的账号
     * @param userAcctId
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> findBindSyncAcct(String userAcctId) throws Exception;


    SysAccountMiddle getAccountMiddle(String userAcctId) throws Exception;

    Map<String, Object> getAcctMiddle(String userAcctId) throws Exception;

    List<Map<String, Object>> getMiddleApplication(String userAcctId) throws Exception;

    List<Map<String, Object>> getAppByUserAcctId(String userAcctId) throws Exception;

    List<Map<String, Object>> getAccountOfApplication() throws Exception;

    Map<String, Object> getSyncAccountInfo(String appCode,String loginAccount) throws Exception;

    Map<String, Object> getByUserIdAndAppCode(String userId,String appCode) throws Exception;

    Map<String, Object> getUserInfoOfBind(String userAcctId,String appCode)throws Exception;

    void updateSyncPersonal(SysAccountMiddle sysAccountMiddle)throws Exception;

    void saveUserAreaRel(String uuid,String userAcctId,String areaId)throws Exception;

    void deleteUserAreaRel(String userAcctId)throws Exception;

    List<Map<String, Object>> getMechanismByUserId(String userAcctId)throws Exception;

    Map<String, Object> getAreaByUserId(String userAcctId)throws Exception;

    List<String> getAppCodeByUserId(String userAcctId)throws Exception;

    Map<String, Object> getBindUser(String userAcctId,String syncUserId)throws Exception;

    int getBindUserByAppCode(String appCode,String userAcctId)throws Exception;

    List<String> getRoleIdByUserId(String userAcctId)throws Exception;

    List<String> getMechanismIdByUserId(String userAcctId)throws Exception;

    void updateIsCovert(String userAcctId)throws Exception;

    void resetPwd(String userAcctId,String pwd)throws Exception;

    String getAreaCodeByUserId(String userAcctId)throws Exception;

    String getAppOfMechanism(String userAcctId)throws Exception;

    int isUserExistInApp(String appCode,String loginAccount)throws Exception;

    int existInBind(String appCode,String loginAccount)throws Exception;

    int isOldUser(String loginAccount,String year)throws Exception;

    List<Map<String, Object>> getUserByAppCode(String appCode)throws Exception;

    Map<String, Object> getUserInfoByLoginAccount(String loginAccount)throws Exception;

    void insertAccount(Map<String,Object> map)throws Exception;

    Map<String, Object> getSysAccountByUserAcctId(String userAcctId);


    void updatePasswordByLoginAccount(String mobile,String pwd);

    void updatePasswordByPhone(String mobile,String pwd);

    List<Map<String, String>> getUserNamesByUserIds(List<String> userIds);

    Map<String, String> getUserInfoByNameAndPhone(String userName, String phone);

    List<Map<String,String>> getAccountMechanismRel(String userAcctId, String mechanismId);

    void updateAccountById(Map<String,Object> map);
}
