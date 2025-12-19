package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.*;
import com.zdww.agro.manager.model.*;
import com.zdww.agro.manager.service.SysAccountService;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

/**
 * 账号管理模块service接口实现类
 *
 * @author lixr
 */
@Transactional
@Service("sysAccountServiceImpl")
public class SysAccountServiceImpl implements SysAccountService {
    Logger logger = LoggerFactory.getLogger(SysAccountServiceImpl.class);
    @Autowired
    private SysAccountDao sysAccountDao;

    @Autowired
    private SysRoleAcctRelDao sysRoleAcctRelDao;

    @Autowired
    private SysRoleDao sysRoleDao;

    @Autowired
    private SysAccountMappingsDao sysAccountMappingsDao;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    @Autowired
    private SysAccountMiddleDao sysAccountMiddleDao;

    @Override
    public Map<String, Object> getSysAccountByLoginAccount(String loginAccount) {
        return sysAccountDao.getSysAccountByLoginAccount(loginAccount);
    }

    @Override
    public Map<String, Object> getAccountByloginAccountAndAppCode(String loginAccount, String appCode) {
        return sysAccountDao.getAccountByloginAccountAndAppCode(loginAccount,appCode);
    }

    @Override
    public Map<String, Object> getSysAccountByLoginName(String loginName) {
        return sysAccountDao.getSysAccountByLoginName(loginName);
    }

    @Override
    public Map<String, Object> getSysAccountMiddleByLoginAccount(String loginAccount) {
        return sysAccountDao.getSysAccountMiddleByLoginAccount(loginAccount);
    }

    @Override
    public List<SysAccount> accountList(String loginAccount, int pageSize, int start, String userState,String userName) throws Exception {
        return sysAccountDao.accountList(loginAccount, pageSize, start, userState,userName);
    }

    @Override
    public SysAccount getAccountOne(String loginAccount, String userAcctId, String userName) throws Exception {
        return sysAccountDao.getAccountOne(loginAccount,userAcctId,userName);
    }

    @Override
    public Integer accountSize(String loginAccount, String mechanismId,List<String> roleList,String userState,String applicationName) throws Exception {
        return sysAccountDao.accountSize(loginAccount, mechanismId,roleList,userState,applicationName);
    }

    @Override
    public List<SysRole> findAccountRoleList(String userAcctId) throws Exception {
        List<SysRole> roleList = new ArrayList<SysRole>();
        List<SysRoleAcctRel> roleAcctRelList = sysRoleAcctRelDao.findByUserAcctId(userAcctId);
        if (roleAcctRelList.size() > 0) {
            for (SysRoleAcctRel sysRoleAcctRel : roleAcctRelList) {
                SysRole sysRole = sysRoleDao.findByRoleId(sysRoleAcctRel.getRoleId());
                roleList.add(sysRole);
            }
        }
        return roleList;
    }

    @Override
    public String getPicId(String userAcctId) throws Exception{
        return sysAccountDao.getPicId(userAcctId);
    }

    @Override
    public void putPicId(String id,String userAcctId) throws Exception{
        sysAccountDao.putPicId(id,userAcctId);
    }

    @Override
    public void editPassword(String newPwd, String userAcctId) throws Exception {
        String userPwd=Base64.getEncoder().encodeToString(newPwd.getBytes());
        newPwd = "{bcrypt}"+new BCryptPasswordEncoder().encode(newPwd);
        sysAccountDao.editPassword(newPwd, userAcctId,userPwd);
    }

    @Override
    public void syncPasswordEdit(String newPwd, String userAcctId) throws Exception {
        String userPwd=Base64.getEncoder().encodeToString(newPwd.getBytes());
        newPwd = "{bcrypt}"+new BCryptPasswordEncoder().encode(newPwd);
        sysAccountDao.syncPasswordEdit(newPwd, userAcctId,userPwd);
    }

    @Override
    public Map<String, Object> findAccountByPhone(String phone) throws Exception {
        return sysAccountDao.findAccountByPhone(phone);
    }

    @Override
    public List<Map<String, Object>> findAccountByEmail(String email) throws Exception {
        return sysAccountDao.findAccountByEmail(email);
    }

    @Override
    public void resetPassword(Map dataMap) throws Exception {
        sysAccountDao.resetPassword(dataMap);
    }

    @Override
    public void updateSyncSign(String syncSign, List<String> userAcctIds) throws Exception {
        sysAccountDao.updateSyncSign(syncSign,userAcctIds);
    }

    @Override
    public SysAccount findByUserAcctId(String userAcctId) throws Exception {
        return sysAccountDao.findByUserAcctId(userAcctId);
    }

    @Override
    public void startAccount(String userAcctId) throws Exception {
        sysAccountDao.startAccount(userAcctId);
    }

    @Override
    public void stopAccount(String userAcctId) throws Exception {
        sysAccountDao.stopAccount(userAcctId);
    }

    @Override
    public void deleteAccount(SysAccount sysAccount) throws Exception {
        //先删除用户角色表中的数据
        List<SysRoleAcctRel> list = sysRoleAcctRelDao.findByUserAcctId(sysAccount.getUserAcctId());
        if(list.size() > 0){
            for (SysRoleAcctRel sysRoleAcctRel : list) {
                sysRoleAcctRelDao.deleteRoleAcct(sysRoleAcctRel.getRoleAcctId());
            }
        }
        // 删除用户信息
        sysAccountDao.deleteAccount(sysAccount);
    }

    @Override
    public void deleteByUserAcctId(String userAcctId) throws Exception {
        sysAccountDao.deleteByUserAcctId(userAcctId);
    }

    @Override
    public void addAccount(SysAccount sysAccount) throws Exception {
        sysAccountDao.addAccount(sysAccount);
    }

    @Override
    public void deleteAccountRole(String getUserAcctId) throws Exception {
        if (getUserAcctId != null) {
            //先删除用户角色表中的数据
            List<SysRoleAcctRel> list = sysRoleAcctRelDao.findByUserAcctId(getUserAcctId);
            if(list.size() > 0){
                for (SysRoleAcctRel sysRoleAcctRel : list) {
                    sysRoleAcctRelDao.deleteRoleAcct(sysRoleAcctRel.getRoleAcctId());
                }
            }
        }
    }

    @Override
    public void deleteAcctMechanism(String userAcctId) throws Exception {
        sysAccountDao.deleteAcctMechanism(userAcctId);
    }

    @Override
    public void saveUserRole(String roleAcctId,String userAcctId, String roleId) throws Exception {
        sysRoleAcctRelDao.saveUserRole(roleAcctId,userAcctId, roleId);
    }

    @Override
    public void saveUserMechanism(String acctMechanismId, String userAcctId, String mechanismId) throws Exception {
        sysRoleAcctRelDao.saveUserMechanism(acctMechanismId,userAcctId,mechanismId);
    }

    @Override
    public void updateAccount(SysAccount sysAccount) throws Exception {
        sysAccountDao.updateAccount(sysAccount);
    }

    @Override
    public List<String> getPlatId(String loginAccount, String platId) throws Exception {
        return sysAccountDao.getPlatId(loginAccount,platId);
    }

    @Override
    public List<Map<String, Object>> findByMechanismId(String mechanismId) throws Exception {
        return sysAccountDao.findByMechanismId(mechanismId);
    }

    @Override
    public Integer checkLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.checkLoginAccount(loginAccount);
    }


    @Override
    public List<Map<String, Object>> getTemporaryAccountList(String userId,String userState) throws Exception {
        return  sysAccountDao.getTemporaryAccountList(userId,userState);
    }

    @Override
    public List<Map<String, Object>> getAllAccountMiddleOaData() throws Exception {
        return sysAccountDao.getAllAccountMiddleOaData();
    }

    @Override
    public List<Map<String, Object>> getAllAccountMiddleCwData() throws Exception {
        return sysAccountDao.getAllAccountMiddleCwData();
    }

    @Override
    public List<Map<String, Object>> getAllAccountMiddleYqgxData() throws Exception {
        return sysAccountDao.getAllAccountMiddleYqgxData();
    }

    @Override
    public List<Map<String, Object>> getAllAccountMiddleDsjData() throws Exception {
        return sysAccountDao.getAllAccountMiddleDsjData();
    }

    @Override
    public void deleteAllAccountMiddleOaData() throws Exception {
        sysAccountDao.deleteAllAccountMiddleOaData();
    }

    @Override
    public void deleteAllAccountMiddleCwData() throws Exception {
        sysAccountDao.deleteAllAccountMiddleCwData();
    }

    @Override
    public void deleteAllAccountMiddleYqgxData() throws Exception {
        sysAccountDao.deleteAllAccountMiddleYqgxData();
    }

    @Override
    public void deleteAllAccountMiddleDsjData() throws Exception {
        sysAccountDao.deleteAllAccountMiddleDsjData();
    }

    @Override
    public void deleteAllAccountData() throws Exception {
        sysAccountDao.deleteAllAccountData();
    }

    @Override
    public List<Map<String, Object>> getAccountBySyncSign() throws Exception {
        return sysAccountDao.getAccountBySyncSign();
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,isolation = Isolation.DEFAULT,timeout=36000,rollbackFor=Exception.class)
    public boolean addAccountMiddleOa(List<Map<String,Object>> accountList) {
        boolean flag = false;
        try(SqlSession sqlSession = sqlSessionFactory.openSession(false)){
            //由于数据库对于插入字段的限制，在这里对批量插入的数据进行分批处理
            int batchCount = 30;//每批commit的个数
            int batchLastIndex = batchCount - 1;// 每批最后一个的下标
            for (int index = 0; index <= accountList.size() - 1;) {
                if (batchLastIndex > accountList.size() - 1) {
                    batchLastIndex = accountList.size() - 1;
                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleOa", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleYqgx", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.commit();
                    break;// 数据插入完毕,退出循环
                } else {
                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleOa", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleYqgx", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.commit();
                    index = batchLastIndex + 1;// 设置下一批下标
                    batchLastIndex = index + (batchCount - 1);
                }
            }

            sqlSession.commit();
            flag = true;
//                sysAccountDao.addAccountMiddle(accountList);
        } catch(Exception e) {
            logger.error("数据插入异常");
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        } finally{
            sqlSessionFactory.openSession().close();
        }
        return flag;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,isolation = Isolation.DEFAULT,timeout=36000,rollbackFor=Exception.class)
    public boolean addAccountMiddleCw(List<Map<String,Object>> accountList) {
        boolean flag = false;
        try(SqlSession sqlSession = sqlSessionFactory.openSession(false)){
            //由于数据库对于插入字段的限制，在这里对批量插入的数据进行分批处理
            int batchCount = 30;//每批commit的个数
            int batchLastIndex = batchCount - 1;// 每批最后一个的下标
            for (int index = 0; index <= accountList.size() - 1;) {
                if (batchLastIndex > accountList.size() - 1) {
                    batchLastIndex = accountList.size() - 1;
                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleCw", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.commit();
                    break;// 数据插入完毕,退出循环
                } else {
                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleCw", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.commit();
                    index = batchLastIndex + 1;// 设置下一批下标
                    batchLastIndex = index + (batchCount - 1);
                }
            }

            sqlSession.commit();
            flag = true;
//                sysAccountDao.addAccountMiddle(accountList);
        } catch(Exception e) {
            logger.error("数据插入异常");
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        } finally{
            sqlSessionFactory.openSession().close();
        }
        return flag;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,isolation = Isolation.DEFAULT,timeout=36000,rollbackFor=Exception.class)
    public boolean addAccountMiddleYqgx(List<Map<String,Object>> accountList) {
        boolean flag = false;
        try(SqlSession sqlSession = sqlSessionFactory.openSession(false)){
            //由于数据库对于插入字段的限制，在这里对批量插入的数据进行分批处理
            int batchCount = 30;//每批commit的个数
            int batchLastIndex = batchCount - 1;// 每批最后一个的下标
            for (int index = 0; index <= accountList.size() - 1;) {
                if (batchLastIndex > accountList.size() - 1) {
                    batchLastIndex = accountList.size() - 1;
                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleYqgx", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.commit();
                    break;// 数据插入完毕,退出循环
                } else {
                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleYqgx", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.commit();
                    index = batchLastIndex + 1;// 设置下一批下标
                    batchLastIndex = index + (batchCount - 1);
                }
            }

            sqlSession.commit();
            flag = true;
//                sysAccountDao.addAccountMiddle(accountList);
        } catch(Exception e) {
            logger.error("数据插入异常");
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        } finally{
            sqlSessionFactory.openSession().close();
        }
        return flag;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,isolation = Isolation.DEFAULT,timeout=36000,rollbackFor=Exception.class)
    public boolean addAccountMiddleDsj(List<Map<String, Object>> accountList) throws Exception {
        boolean flag = false;
        try(SqlSession sqlSession = sqlSessionFactory.openSession(false)){
            //由于数据库对于插入字段的限制，在这里对批量插入的数据进行分批处理
            int batchCount = 30;//每批commit的个数
            int batchLastIndex = batchCount - 1;// 每批最后一个的下标
            for (int index = 0; index <= accountList.size() - 1;) {
                if (batchLastIndex > accountList.size() - 1) {
                    batchLastIndex = accountList.size() - 1;
                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleDsj", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.commit();
                    break;// 数据插入完毕,退出循环
                } else {
                    sqlSession.insert("com.zdww.agro.manager.dao.sys.SysAccountDao.addAccountMiddleDsj", accountList.subList(index, batchLastIndex + 1));
//                    sqlSession.commit();
                    index = batchLastIndex + 1;// 设置下一批下标
                    batchLastIndex = index + (batchCount - 1);
                }
            }

            sqlSession.commit();
            flag = true;
//                sysAccountDao.addAccountMiddle(accountList);
        } catch(Exception e) {
            logger.error("数据插入异常");
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        } finally{
            sqlSessionFactory.openSession().close();
        }
        return flag;
    }


    @Override
    public String getUserLogonStatus(String loginName) throws Exception {
        return sysAccountDao.getUserLogonStatus(loginName);
    }

    @Override
    public void updateLogonStatus(String status, String loginName) throws Exception {
        sysAccountDao.updateLogonStatus(status,loginName);
    }

    @Override
    public String getUserLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.getUserLoginAccount(loginAccount);
    }

    @Override
    public Integer updateAccountSyncSign(String userAcctId) throws Exception {
        return sysAccountDao.updateAccountSyncSign(userAcctId);
    }

    @Override
    public String getAccountMiddleOaByLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.getAccountMiddleOaByLoginAccount(loginAccount);
    }

    @Override
    public String getAccountMiddleYqgxByLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.getAccountMiddleYqgxByLoginAccount(loginAccount);
    }

    @Override
    public String getAccountMiddleCwByLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.getAccountMiddleCwByLoginAccount(loginAccount);
    }

    @Override
    public String getAccountMiddleDsjByLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.getAccountMiddleDsjByLoginAccount(loginAccount);
    }
    @Override
    public Integer deleteAccountMiddleOa(String userAcctId) throws Exception {
        return sysAccountDao.deleteAccountMiddleOa(userAcctId);
    }

    @Override
    public Integer deleteAccountMiddleYqgx(String userAcctId) throws Exception {
        return sysAccountDao.deleteAccountMiddleYqgx(userAcctId);
    }

    @Override
    public Integer deleteAccountMiddleCw(String userAcctId) throws Exception {
        return sysAccountDao.deleteAccountMiddleCw(userAcctId);
    }

    @Override
    public Integer deleteAccountMiddleDsj(String userAcctId) throws Exception {
        return sysAccountDao.deleteAccountMiddleDsj(userAcctId);
    }

    @Override
    public void addSysAccountMappings(SysAccountMappings sysAccountMappings) throws Exception {
        sysAccountMappingsDao.addAccountMapping(sysAccountMappings);
    }

    @Override
    public List<Map<String, Object>> selectAccountMapping(String userAcctId) throws Exception {
        return sysAccountMappingsDao.selectAccountMapping(userAcctId);
    }

    @Override
    public void deleteAccountMappings(String userAcctId) throws Exception {
        sysAccountMappingsDao.deleteAccountMapping(userAcctId);
    }


    @Override
    public Map<String,Object> getThridAccountInfo(String loginAccount, String thirdUrl) throws Exception {
        return sysAccountDao.getThridAccountInfo(loginAccount,thirdUrl);
    }

    @Override
    public List<Map<String, Object>> selectMachineInfo() throws Exception {
        return sysAccountDao.selectMachineInfo();
    }

    @Override
    public Integer selectManyByWhere(String whereWords) throws Exception {
        return sysAccountDao.selectManyByWhere(whereWords);
    }

    @Override
    public Integer selectAge(String small, String large) throws Exception {
        return sysAccountDao.selectAge(small,large);
    }

    @Override
    public Integer selectManyByYear(String large)throws Exception{
        return sysAccountDao.selectManyByYear(large);
    };
    @Override
    public String   selectMinYear()throws Exception{
        return sysAccountDao.selectMinYear();
    }

    @Override
    public String getMaxUserCode() throws Exception {
        return sysAccountDao.getMaxUserCode();
    }

    @Override
    public Integer updateAccountState(String userIdentityCode) throws Exception {
        return sysAccountDao.updateAccountState(userIdentityCode);
    }

    @Override
    public Integer updateAccountData(Map<String, Object> mapData) throws Exception {
        return sysAccountDao.updateAccountData(mapData);
    }

    @Override
    public List<Map<String, Object>> getSysAccountByTempView() throws Exception {
        return sysAccountDao.getSysAccountByTempView();
    }

    @Override
    public void updateTempViewAccountData(String userIdentityCode) throws Exception {
        sysAccountDao.updateTempViewAccountData(userIdentityCode);
    }

    @Override
    public void updateTempViewDataLoginAccount(String loginAccount, String userCode) throws Exception {
        sysAccountDao.updateTempViewDataLoginAccount(loginAccount,userCode);
    }

    @Override
    public String getAccountMiddleByUserCode(String userCode) throws Exception {
        return sysAccountDao.getAccountMiddleByUserCode(userCode);
    }

    @Override
    public List<Map<String,Object>> getMaxUsersByUserCode(String userCode) throws Exception {
        return sysAccountDao.getMaxUsersByUserCode(userCode);
    }

    @Override
    public List<SysAccount> queryAccountByNllLoginAccount(int pageSize, int start) throws Exception {
        return sysAccountDao.queryAccountByNllLoginAccount(pageSize, start);
    }

    @Override
    public Integer accountByNllLoginAccountSize() throws Exception {
        return sysAccountDao.accountByNllLoginAccountSize();
    }

    @Override
    public List<Map<String, Object>> getRepeatAccount() throws Exception {
        return sysAccountDao.getRepeatAccount();
    }

    @Override
    public String getMechanismIdByFictitiousLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.getMechanismIdByFictitiousLoginAccount(loginAccount);
    }

    @Override
    public String getMechanismIdByRealLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.getMechanismIdByRealLoginAccount(loginAccount);
    }

    @Override
    public void updateMechanismId(String repeatMechanismId, String realMechanismId, String loginAccount) throws Exception {
        sysAccountDao.updateMechanismId(repeatMechanismId, realMechanismId, loginAccount);
    }

    @Override
    public void deleteFictitiousLoginAccount(String loginAccount) throws Exception {
        sysAccountDao.deleteFictitiousLoginAccount(loginAccount);
    }
    @Override
    public  List<String> findByLoginAccount(String userIdentityCode) throws Exception {
        return sysAccountDao.findByLoginAccount(userIdentityCode);
    }

    @Override
    public void deleteAccountByLoginAccount(String userIdentityCode) throws Exception {
        sysAccountDao.deleteAccountByLoginAccount(userIdentityCode);

    }
    @Override
    public List<String> findRepeatByLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.findRepeatByLoginAccount(loginAccount);
    }

    @Override
    public List<Map<String, Object>> getApplicationAcct() throws Exception {
        return sysAccountDao.getApplicationAcct();
    }

    @Override
    public List<SysAccountMiddle> getMiddleAccount(int start, int pageSize, String loginAccount, String appCode) throws Exception {
        return sysAccountMiddleDao.getMiddleAccount(start,pageSize,loginAccount,appCode);
    }

    @Override
    public void saveBindAccount(String acctRelId, String userAcctId, String syncAcctId) throws Exception {
        sysAccountDao.saveBindAccount(acctRelId,userAcctId,syncAcctId);
    }

    @Override
    public List<Map<String, Object>> getBindAccount(String userAcctId) throws Exception {
        return sysAccountDao.getBindAccount(userAcctId);
    }

    @Override
    public List<Map<String, Object>> getApplicationInfoList() throws Exception {
        return sysAccountDao.getApplicationInfoList();
    }

    @Override
    public List<Map<String, Object>> getAccountList(String appCode, String mechanismId, String roleId,String createDate) throws Exception {
        return sysAccountDao.getAccountList(appCode,mechanismId,roleId,createDate);
    }

    @Override
    public List<Map<String, Object>> getSyncAccountList(String appCode,String createDate) throws Exception {
        return sysAccountDao.getSyncAccountList(appCode,createDate);
    }

    @Override
    public List<Map<String, Object>> getAccountByAppCodeAndCreateDate(String appCode, String createDate) throws Exception {
        return sysAccountDao.getAccountByAppCodeAndCreateDate(appCode,createDate);
    }

    @Override
    public Map<String, Object> getSyncAccountOne(String appCode, String loginAccount) throws Exception {
        return sysAccountDao.getSyncAccountOne(appCode,loginAccount);
    }

    @Override
    public void deleteUser(String appCode, String loginAccount) throws Exception {
        sysAccountDao.deleteUser(appCode, loginAccount);
    }

    @Override
    public Map<String, Object> getAppInfoByAppName(String appName) throws Exception {
        return sysAccountDao.getAppInfoByAppName(appName);
    }

    @Override
    public List<Map<String, Object>> getUserTypeList(String userTypeId) throws Exception {
        return sysAccountDao.getUserTypeList(userTypeId);
    }

    @Override
    public String getUserTypeId() throws Exception {
        return sysAccountDao.getUserTypeId();
    }

    @Override
    public Map<String, Object> getAccount(String userAcctId) throws Exception {
        return sysAccountDao.getAccount(userAcctId);
    }

    @Override
    public void EditAccount(SysAccount sysAccount) throws Exception {
        sysAccountDao.EditAccount(sysAccount);
    }

    @Override
    public void insertAccountMiddle(Map<String, Object> map) throws Exception {
        sysAccountDao.insertAccountMiddle(map);
    }

    @Override
    public void updateMiddleAccount(Map<String, Object> map) throws Exception {
        sysAccountDao.updateMiddleAccount(map);
    }

    @Override
    public int getNeedNotfiy(String appCode) throws Exception {
        return sysAccountDao.getNeedNotfiy(appCode);
    }

    @Override
    public String getNotfiyUrl(String appCode) throws Exception {
        return sysAccountDao.getNotfiyUrl(appCode);
    }

    @Override
    public Map<String, Object> getSysAccount(String loginAccount, String phone, String emailAddress) {
        return sysAccountDao.getSysAccount(loginAccount, phone, emailAddress);
    }

    @Override
    public void updateAvatarId(String userAcctId, String avatarId) {
        sysAccountDao.updateAvatarId(userAcctId, avatarId);
    }

    @Override
    public String checkPwd(String userAcctId) {
        return sysAccountDao.checkPwd(userAcctId);
    }

    @Override
    public String getSyncAccountPwd(String userAcctId) throws Exception {
        return sysAccountDao.getSyncAccountPwd(userAcctId);
    }

    @Override
    public Map<String, Object> getByAccountAndCode(String loginAccount, String appCode) throws Exception {
        return sysAccountMiddleDao.getByAccountAndCode(loginAccount, appCode);
    }

    @Override
    public List<Map<String, Object>> findSyncByAppCode(String appCode) throws Exception {
        return sysAccountMiddleDao.findSyncByAppCode(appCode);
    }

    @Override
    public Map<String, Object> findBySyncAcctId(String syncAcctId) throws Exception {
        return sysAccountMiddleDao.findSyncById(syncAcctId);
    }

    @Override
    public List<Map<String, Object>> findBindSyncAcct(String userAcctId) throws Exception {
        return sysAccountMiddleDao.findBindSyncAcct(userAcctId);
    }

    @Override
    public SysAccountMiddle getAccountMiddle(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getAccountMiddle(userAcctId);
    }

    @Override
    public Map<String, Object> getAcctMiddle(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getAcctMiddle(userAcctId);
    }

    @Override
    public List<Map<String, Object>> getMiddleApplication(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getMiddleApplication(userAcctId);
    }

    @Override
    public List<Map<String, Object>> getAppByUserAcctId(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getAppByUserAcctId(userAcctId);
    }

    @Override
    public List<Map<String, Object>> getAccountOfApplication() throws Exception {
        return sysAccountMiddleDao.getAccountOfApplication();
    }

    @Override
    public Map<String, Object> getSyncAccountInfo(String appCode, String loginAccount) throws Exception {
        return sysAccountMiddleDao.getSyncAccountInfo(appCode,loginAccount);
    }

    @Override
    public Map<String, Object> getByUserIdAndAppCode(String userId, String appCode) throws Exception {
        return sysAccountMiddleDao.getByUserIdAndAppCode(userId,appCode);
    }

    @Override
    public Map<String, Object> getUserInfoOfBind(String userAcctId, String appCode) throws Exception {
        return sysAccountMiddleDao.getUserInfoOfBind(userAcctId,appCode);
    }

    @Override
    public void updateSyncPersonal(SysAccountMiddle sysAccountMiddle) throws Exception {
        sysAccountMiddleDao.updateSyncPersonal(sysAccountMiddle);
    }

    @Override
    public void saveUserAreaRel(String uuid, String userAcctId, String areaId) throws Exception {
        sysAccountMiddleDao.saveUserAreaRel(uuid,userAcctId,areaId);
    }

    @Override
    public void deleteUserAreaRel(String userAcctId) throws Exception {
        sysAccountMiddleDao.deleteUserAreaRel(userAcctId);
    }

    @Override
    public List<Map<String, Object>> getMechanismByUserId(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getMechanismByUserId(userAcctId);
    }

    @Override
    public Map<String, Object> getAreaByUserId(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getAreaByUserId(userAcctId);
    }

    @Override
    public List<String> getAppCodeByUserId(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getAppCodeByUserId(userAcctId);
    }

    @Override
    public Map<String, Object> getBindUser(String userAcctId, String syncUserId) throws Exception {
        return sysAccountMiddleDao.getBindUser(userAcctId,syncUserId);
    }

    @Override
    public int getBindUserByAppCode(String appCode,String userAcctId) throws Exception {
        return sysAccountMiddleDao.getBindUserByAppCode(appCode,userAcctId);
    }

    @Override
    public List<String> getRoleIdByUserId(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getRoleIdByUserId(userAcctId);
    }

    @Override
    public List<String> getMechanismIdByUserId(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getMechanismIdByUserId(userAcctId);
    }

    @Override
    public void updateIsCovert(String userAcctId) throws Exception {
        sysAccountMiddleDao.updateIsCovert(userAcctId);
    }

    @Override
    public void resetPwd(String userAcctId,String pwd) throws Exception {
        sysAccountMiddleDao.resetPwd(userAcctId,pwd);
    }

    @Override
    public String getAreaCodeByUserId(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getAreaCodeByUserId(userAcctId);
    }

    @Override
    public String getAppOfMechanism(String userAcctId) throws Exception {
        return sysAccountMiddleDao.getAppOfMechanism(userAcctId);
    }

    @Override
    public int isUserExistInApp(String appCode, String loginAccount) throws Exception {
        return sysAccountMiddleDao.isUserExistInApp(appCode,loginAccount);
    }

    @Override
    public int existInBind(String appCode, String loginAccount) throws Exception {
        return sysAccountMiddleDao.existInBind(appCode,loginAccount);
    }

    @Override
    public int isOldUser(String loginAccount, String year) throws Exception {
        return sysAccountMiddleDao.isOldUser(loginAccount,year);
    }

    @Override
    public List<Map<String, Object>> getUserByAppCode(String appCode) throws Exception {
        return sysAccountMiddleDao.getUserByAppCode(appCode);
    }

    @Override
    public Map<String, Object> getUserInfoByLoginAccount(String loginAccount) throws Exception {
        return sysAccountDao.getUserInfoByLoginAccount(loginAccount);
    }

    @Override
    public void insertAccount(Map<String, Object> map) throws Exception {
        sysAccountDao.insertAccount(map);
    }

    @Override
    public Map<String, Object> getSysAccountByUserAcctId(String userAcctId) {
        return sysAccountDao.getSysAccountByUserAcctId(userAcctId);
    }

    @Override
    public void updatePasswordByLoginAccount(String mobile, String pwd) {
        sysAccountDao.updatePasswordByLoginAccount(mobile,pwd);
    }

    @Override
    public void updatePasswordByPhone(String mobile, String pwd) {
        sysAccountDao.updatePasswordByPhone(mobile,pwd);
    }

    @Override
    public List<Map<String, String>> getUserNamesByUserIds(List<String> userIds) {
        return sysAccountDao.getUserNamesByUserIds(userIds);
    }

    @Override
    public Map<String, String> getUserInfoByNameAndPhone(String userName, String phone) {
        return sysAccountDao.getUserInfoByNameAndPhone(userName, phone);
    }

    @Override
    public List<Map<String, String>> getAccountMechanismRel(String userAcctId, String mechanismId) {
        return sysAccountDao.getAccountMechanismRel(userAcctId, mechanismId);
    }

    @Override
    public void updateAccountById(Map<String, Object> map) {
        sysAccountDao.updateAccountById(map);
    }
}
