package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysAccount;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 账号管理模块Dao接口
 *
 * @author lixr
 */
@Mapper
public interface SysAccountDao {

    /**
     * 通过登录账号拿到用户信息
     * @param loginAccount
     * @return
     */
    public Map<String, Object> getSysAccountByLoginAccount(@Param("loginAccount") String loginAccount);

    /**
     * 通过账号与应用编码获取同步用户信息
     * @param loginAccount
     * @return
     */
    Map<String, Object> getAccountByloginAccountAndAppCode(@Param("loginAccount") String loginAccount,@Param("appCode") String appCode);
    /**
     * 通过登录名拿到用户信息
     * @param loginName
     * @return
     */
    public Map<String, Object> getSysAccountByLoginName(@Param("loginName") String loginName);
    /**
     * 通过loginAccount查询同步用户
     * @param loginAccount
     * @return
     */
    Map<String, Object> getSysAccountMiddleByLoginAccount(@Param("loginAccount") String loginAccount);

    /**
     * 获取用户账户列表
     * @param loginAccount
     * @param pageSize
     * @param start
     * @param mechanismId
     * @return
     * @throws Exception
     */
    public List<SysAccount> accountList(@Param("loginAccount") String loginAccount, @Param("pageSize") int pageSize, @Param("start") int start, @Param("userState") String userState,@Param("userName") String userName) throws Exception;


    SysAccount getAccountOne(@Param("loginAccount") String loginAccount,@Param("userAcctId") String userAcctId,@Param("userName") String userName) throws Exception;
    /**
     * 获取用户账户列表总量
     * @param loginAccount
     * @param mechanismId
     * @return
     * @throws Exception
     */
    public Integer accountSize(@Param("loginAccount") String loginAccount, @Param("mechanismId") String mechanismId, @Param("roleList") List<String> roleList,@Param("userState")String userState,@Param("applicationName") String applicationName) throws Exception;

    /**
     * 获取图片id
     * @return
     * @throws Exception
     */
    public String getPicId(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 用户表存入图片id
     * @return
     * @throws Exception
     */
    public void putPicId(@Param("id") String id, @Param("userAcctId") String userAcctId) throws Exception;


    /**
     * 修改密码
     * @param newPwd
     * @param userAcctId
     * @throws Exception
     */
    public void editPassword(@Param("newPwd") String newPwd, @Param("userAcctId") String userAcctId, @Param("userPassword") String userPassword) throws Exception;

    /**
     * 修改同步账号密码
     * @param newPwd
     * @param userAcctId
     * @throws Exception
     */
    void syncPasswordEdit(@Param("newPwd") String newPwd, @Param("userAcctId") String userAcctId, @Param("userPassword") String userPassword) throws Exception;

    /**
     * 修改密码
     * @param newPwd
     * @param phone
     * @throws Exception
     */
    public Map<String, Object> findAccountByPhone(@Param("phone") String phone) throws Exception;
    /**
     * 修改密码
     * @param newPwd
     * @param email
     * @throws Exception
     */
    public List<Map<String, Object>> findAccountByEmail(@Param("email") String email) throws Exception;

    /**
     * 修改密码
     * @param dataMap
     * @throws Exception
     */
    public void resetPassword(@Param("dataMap") Map dataMap) throws Exception;

    /**
     * 通过账户id查询账号信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    public SysAccount findByUserAcctId(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 启用账户信息
     * @param userAcctId
     * @throws Exception
     */
    public void startAccount(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 停用账户信息
     * @param userAcctId
     * @throws Exception
     */
    public void stopAccount(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 删除账号信息
     * @param sysAccount
     * @throws Exception
     */
    public void deleteAccount(@Param("sysAccount") SysAccount sysAccount) throws Exception;

    /**
     * 根据userAcctId删除账号信息
     * @param userAcctId
     * @throws Exception
     */
    public void deleteByUserAcctId(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 新增账户信息
     * @param sysAccount
     * @throws Exception
     */
    public void addAccount(@Param("sysAccount") SysAccount sysAccount) throws Exception;

    /**
     * 更新账户信息
     * @param sysAccount
     * @throws Exception
     */
    public void updateAccount(@Param("sysAccount") SysAccount sysAccount) throws Exception;

    void deleteAcctMechanism(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 获取用户权限数
     * @param loginAccount
     * @param platId
     * @return
     * @throws Exception
     */
    public List<String> getPlatId(@Param("loginAccount") String loginAccount, @Param("platId") String platId) throws Exception;

    /**
     * 根据机构主键查询用户信息
     * @param mechanismId
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> findByMechanismId(@Param("mechanismId") String mechanismId) throws Exception;

    /**
     * 检测用户账号是否重复
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public Integer checkLoginAccount(@Param("loginAccount") String loginAccount)throws Exception;

    /**
     * 获取即将到期的临时账号的信息
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getTemporaryAccountList(@Param("userId") String userId, @Param("userState") String userState)throws Exception;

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
     * 删除sys_account_middle_dsj表数据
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

    public void updateSyncSign(@Param("syncSign") String syncSign, @Param("userAcctIds") List<String> userAcctIds)throws Exception;

    /**
     * 向临时表sys_account_middle_oa添加数据
     * @param accountList
     * @throws Exception
     */
    public void addAccountMiddleOa(@Param("list") List<Map<String, Object>> accountList) throws Exception;

    /**
     * 向临时表sys_account_middle_oa添加数据
     * @param accountList
     * @throws Exception
     */
    public void addAccountMiddleCw(@Param("list") List<Map<String, Object>> accountList) throws Exception;

    /**
     * 向临时表sys_mechanism_middle_yqgx添加数据
     * @param accountList
     * @throws Exception
     */
    public void addAccountMiddleYqgx(@Param("list") List<Map<String, Object>> accountList) throws Exception;

    /**
     * 向临时表sys_mechanism_middle_dsj添加数据
     * @param accountList
     * @throws Exception
     */
    public void addAccountMiddleDsj(@Param("list") List<Map<String, Object>> accountList) throws Exception;

    /**
     * 获取用户登陆状态
     * @param loginName
     * @return
     * @throws Exception
     */
    public String getUserLogonStatus(@Param("loginName") String loginName)throws Exception;

    /**
     * 修改用户登陆状态
     * @param status
     * @param loginName
     * @throws Exception
     */
    public void updateLogonStatus(@Param("status") String status, @Param("loginName") String loginName)throws Exception;

    /**
     * 获取用户账号
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getUserLoginAccount(@Param("loginAccount") String loginAccount)throws Exception;
    /**
     * 将sys_account中数据同步标识改为1
     * @param userAcctId
     * @return
     * @throws Exception
     */
    public Integer updateAccountSyncSign(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 通过机构名称查询机构临时表sys_account_middle_oa信息
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getAccountMiddleOaByLoginAccount(@Param("loginAccount") String loginAccount) throws Exception;

    /**
     * 通过机构名称查询机构临时表sys_account_middle_yqgx信息
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getAccountMiddleYqgxByLoginAccount(@Param("loginAccount") String loginAccount) throws Exception;

    /**
     * 通过机构名称查询机构临时表sys_account_middle_cw信息
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getAccountMiddleCwByLoginAccount(@Param("loginAccount") String loginAccount) throws Exception;

    /**  通过机构名称查询机构临时表sys_account_middle_dsj信息
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getAccountMiddleDsjByLoginAccount(@Param("loginAccount") String loginAccount) throws Exception;

    /**
     * 删除临时表sys_account_middle_oa信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    Integer deleteAccountMiddleOa(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 删除临时表sys_account_middle_yqgx信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    Integer deleteAccountMiddleYqgx(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 删除临时表sys_account_middle_cw信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    Integer deleteAccountMiddleCw(@Param("userAcctId") String userAcctId) throws Exception;


    /** 删除临时表sys_account_middle_dsj信息
     * @param userAcctId
     * @return
     * @throws Exception
     */
    Integer deleteAccountMiddleDsj(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 获取第三方用户登陆账号
     * @param loginAccount
     * @param thirdUrl
     * @return
     * @throws Exception
     */
    public Map<String,Object> getThridAccountInfo(@Param("loginAccount") String loginAccount, @Param("thirdUrl") String thirdUrl)throws Exception;
    /**
     * 获取机构列表
     */
    public List<Map<String,Object>> selectMachineInfo()throws Exception;
    /**
     * 根据条件获取人数
     */
    public Integer selectManyByWhere(@Param("whereWords") String whereWords)throws Exception;

    /**
     * 查年龄
     * @param large 小于这个值
     * @param small 大于这个值
     */
    public Integer selectAge(@Param("small") String small, @Param("large") String large)throws Exception;


    /**
     * 通过月份查工作时间
     * @param large 小于这个值
     */
    public Integer selectManyByYear(@Param("large") String large)throws Exception;



    /**
     * 通过最早的工作时间
     */
    public String selectMinYear()throws Exception;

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
    public Integer updateAccountState(@Param("userIdentityCode") String userIdentityCode) throws Exception;

    /**
     * 更新sys_account数据
     * @param mapData
     * @return
     * @throws Exception
     */
    public Integer updateAccountData(@Param("mapData") Map<String, Object> mapData) throws Exception;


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
    public void updateTempViewAccountData(@Param("userIdentityCode") String userIdentityCode) throws Exception;

    /**
     * 更新测试数据库test中人事系统中间表t_hr_view的账号信息
     * @param userCode
     * @return
     * @throws Exception
     */
    public void updateTempViewDataLoginAccount(@Param("loginAccount") String loginAccount, @Param("userCode") String userCode) throws Exception;

    /**
     * 通过职工编号查询机构临时表信息
     * @param userCode
     * @return
     * @throws Exception
     */
    public String getAccountMiddleByUserCode(@Param("userCode") String userCode) throws Exception;

    /**
     * 测试取到的最大UserCode是否重复
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getMaxUsersByUserCode(@Param("userCode") String userCode) throws Exception;

    /**
     * 获取账号信息为空的账户列表
     * @param pageSize
     * @param start
     * @return
     * @throws Exception
     */
    public List<SysAccount> queryAccountByNllLoginAccount(@Param("pageSize") int pageSize, @Param("start") int start) throws Exception;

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
    public String getMechanismIdByFictitiousLoginAccount(@Param("loginAccount") String loginAccount) throws Exception;

    /**
     * 获取其中一个真实账号的机构主键
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public String getMechanismIdByRealLoginAccount(@Param("loginAccount") String loginAccount) throws Exception;

    /**
     * 合并机构主键
     * @param repeatMechanismId
     * @param realMechanismId
     * @param loginAccount
     * @throws Exception
     */
    public void updateMechanismId(@Param("repeatMechanismId") String repeatMechanismId,
                                   @Param("realMechanismId") String realMechanismId,
                                   @Param("loginAccount") String loginAccount)throws Exception;

    /**
     * 删除虚拟账号
     * @param loginAccount
     * @throws Exception
     */
    public void deleteFictitiousLoginAccount(@Param("loginAccount") String loginAccount) throws Exception;

    /**  查询loginAccount 是否已在sys_account中存在
     * @param userIdentityCode
     * @return
     * @throws Exception
     */
    public  List<String> findByLoginAccount(@Param("userIdentityCode") String userIdentityCode ) throws Exception;

    /**
     * @param userIdentityCode
     * @throws Exception
     */
    public void deleteAccountByLoginAccount(@Param("userIdentityCode") String userIdentityCode) throws Exception;

    /**  账号重复查询
     * @param loginAccount
     * @return
     * @throws Exception
     */
    public List<String> findRepeatByLoginAccount(@Param("loginAccount") String loginAccount) throws Exception;

    /**
     * 获取各应用账号
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getApplicationAcct() throws Exception;


    /**
     * 绑定标准账号与同步账号
     * @param acctRelId
     * @param userAcctId
     * @param syncAcctId
     * @throws Exception
     */
    void saveBindAccount(@Param("acctRelId") String acctRelId, @Param("userAcctId") String userAcctId, @Param("syncAcctId") String syncAcctId) throws Exception;

    /**
     * 查询绑定的账号
     * @param userAcctId
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getBindAccount(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 查询应用信息
     * @throws Exception
     */
    List<Map<String, Object>> getApplicationInfoList() throws Exception;

    List<Map<String, Object>> getAccountList(@Param("appCode") String appCode,@Param("mechanismId") String mechanismId,@Param("roleId") String roleId,@Param("createDate") String createDate) throws Exception;

    List<Map<String, Object>> getSyncAccountList(@Param("appCode") String appCode,@Param("createDate") String createDate) throws Exception;

    List<Map<String, Object>> getAccountByAppCodeAndCreateDate(@Param("appCode") String appCode,@Param("createDate") String createDate)throws Exception;

    Map<String, Object> getSyncAccountOne(@Param("appCode") String appCode,@Param("loginAccount") String loginAccount) throws Exception;

   void deleteUser(@Param("appCode") String appCode,@Param("loginAccount") String loginAccount) throws Exception;

    /**
     * 通过应用名称获取应用信息
     * @param appName
     * @return
     * @throws Exception
     */
    Map<String, Object> getAppInfoByAppName(@Param("appName") String appName) throws Exception;
   /**
     * 查询用户类型
     * @throws Exception
     */
    List<Map<String, Object>> getUserTypeList(@Param("userTypeId") String userTypeId) throws Exception;
    /**
     * 查询用户类型Id
     * @throws Exception
     */
    String getUserTypeId() throws Exception;

    /**
     * 获取用户信息
     * @throws Exception
     */
    Map<String,Object> getAccount(@Param("userAcctId") String userAcctId) throws Exception;

    /**
     * 编辑用户信息
     * @throws Exception
     */
    void EditAccount(@Param("sysAccount") SysAccount sysAccount) throws Exception;

    void insertAccountMiddle(@Param("map") Map<String, Object> map) throws Exception;

    void updateMiddleAccount(@Param("map") Map<String, Object> map) throws Exception;

    int getNeedNotfiy(@Param("appCode") String appCode) throws Exception;

    String getNotfiyUrl(@Param("appCode") String appCode) throws Exception;

    /**
     * 修改密码-获取验证码校验
     * @param loginAccount
     * @param phone
     * @param emailAddress
     * @return
     */
    public Map<String, Object> getSysAccount(@Param("loginAccount") String loginAccount,
                                                        @Param("phone") String phone,
                                                        @Param("emailAddress") String emailAddress);

    /**
     * 修改用户头像id
     * @param userAcctId
     * @param avatarId
     * @return
     */
    public void updateAvatarId(@Param("userAcctId") String userAcctId,
                                             @Param("avatarId") String avatarId);

    /**
     * 获取密码
     * @param userAcctId
     * @return
     */
    public String checkPwd(@Param("userAcctId") String userAcctId);



    String getSyncAccountPwd(@Param("userAcctId") String userAcctId);


    Map<String, Object> getUserInfoByLoginAccount(@Param("loginAccount") String loginAccount);

    void insertAccount(@Param("map") Map<String, Object> map);



    Map<String, Object> getSysAccountByUserAcctId(@Param("userAcctId") String userAcctId);

    void updatePasswordByLoginAccount(@Param("mobile") String mobile,@Param("pwd") String pwd);


    void updatePasswordByPhone(@Param("mobile") String mobile,@Param("pwd") String pwd);

    List<Map<String, String>> getUserNamesByUserIds(@Param("userIds") List<String> userIds);

    Map<String, String> getUserInfoByNameAndPhone(@Param("userName") String userName, @Param("phone") String phone);

    List<Map<String,String>> getAccountMechanismRel(@Param("userAcctId") String userAcctId, @Param("mechanismId") String mechanismId);


    void updateAccountById(@Param("map") Map<String, Object> map);
}
