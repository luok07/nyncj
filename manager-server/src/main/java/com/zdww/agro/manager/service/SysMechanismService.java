package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysMechanismEntity;
import com.zdww.agro.manager.model.SysMechanismMiddleEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 目录机构service接口
 *
 * @author lixr
 */
public interface SysMechanismService {

    /**
     * 获取多个机构信息
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getMechanismList(String appCode) throws Exception;

    /**
     * 获取单个机构信息
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    Map<String, Object> getMechanismOne(String mechanismCode) throws Exception;
    /**
     * 通过父级机构Code获取机构树
     * @param parentMechanismCode
     * @return
     * @throws Exception
     */
    List<SysMechanismEntity> getMechanismTree(String parentMechanismCode) throws Exception;

    /**
     * 新增机构信息
     * @param mechanismEntity
     * @throws Exception
     */
    void insertMechanism(SysMechanismEntity mechanismEntity) throws Exception;

    /**
     * 通过机构id查询机构信息
     * @param mechanismId
     * @return
     * @throws Exception
     */
    SysMechanismEntity getMechanismById(String mechanismId) throws Exception;

    /**
     * 通过机构id查询机构信息
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    String getMechanismByCode(String mechanismCode) throws Exception;

    /**
     * 删除机构信息
     * @param mechanismId
     * @return
     * @throws Exception
     */
    Integer deleteMechanism(String mechanismId) throws Exception;

    /**
     * 更新机构信息
     * @param mechanismEntity
     * @return
     * @throws Exception
     */
    Integer updateMechanism(SysMechanismEntity mechanismEntity) throws Exception;

    SysMechanismEntity getRootNode(String appCode) throws Exception;

    List<Map<String, Object>> getChildrenMechanism(String parentMechanismCode,String appCode) throws Exception;

    /**
     * 获取机构树数据
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getTree(String mechanismCode,String appCode) throws Exception;

    /**
     * 获取机构中所有应用
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getAppOfMechanism() throws Exception;

    /**
     * 根据类型获取机构树数据
     * @param mechanismCode
     * @param mechanismType
     * @param areaCode
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getTreeByType(String mechanismCode, String mechanismType, String areaCode) throws Exception;

    /**
     * 判断机构名称是否唯一
     * @param mechanismCode
     * @param mechanismName
     * @return
     * @throws Exception
     */
    boolean isUnique(String mechanismCode, String mechanismName) throws Exception;

    /**
     * 通过机构名称查询机构信息
     * @param mechanismName
     * @return
     * @throws Exception
     */
    SysMechanismEntity getMechanismByMechanismName(String mechanismName) throws Exception;
    /**
     * 通过机构编码查询父级机构
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getParentByCode(String mechanismCode) throws Exception;

    /**
     * 通过父编码获取最大的子编码
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public String getMaxCode(String mechanismCode)throws Exception;

    /**
     * 获取所有的临时表数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAllMechanismMiddleData()throws Exception;

    /**
     * 删除所有临时表数据
     * @throws Exception
     */
    public void deleteAllMechanismMiddleData() throws Exception;

    /**
     * 删除所有表数据
     * @throws Exception
     */
    public void deleteAllMechanismData() throws Exception;

    /**
     * 查出所有的同步状态为0的数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getMechanismBySyncSign()throws Exception;

    /**
     * 向临时表sys_mechanism_middle添加数据
     * @param mechanismMiddleEntity
     * @throws Exception
     */
    public void addMechanismMiddle(SysMechanismMiddleEntity mechanismMiddleEntity) throws Exception;

    /**
     * 将sys_mechanism中数据同步标识改为1
     * @param mechanismId
     * @return
     * @throws Exception
     */
    public Integer updateMechanismSyncSign(String mechanismId) throws Exception;

    /**
     * 通过机构名称查询机构临时表信息
     * @param mechanismName
     * @return
     * @throws Exception
     */
    public String getMechanismMiddleByMechanismName(String mechanismName) throws Exception;

    /**
     * 删除临时表机构信息
     * @param mechanismId
     * @return
     * @throws Exception
     */
    Integer deleteMechanismMiddle(String mechanismId) throws Exception;

    /**
     * 根据mechanismCode获取机构表数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getMechanismDataByMechanismCode(String mechanismCode)throws Exception;

    /**
     * 删除sys_mechanism中数据
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public Integer updateMechanismState(String mechanismCode) throws Exception;

    /**
     * 更新sys_mechanism数据
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public Integer updateMechanismData(String mechanismCode, String mechanismName, String parentMechanismCode, String mechanismType) throws Exception;

    /**
     * 根据mechanismCode获取机构表数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getMechanismByVagueMechanismName(String mechanismName)throws Exception;

    /**
     * 从测试数据库test中机构信息中间表t_org_view获取数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getMechanismByTempView()throws Exception;

    /**
     * 更新测试数据库test中机构信息中间表t_org_view的数据
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public void updateTempViewMechanism(String mechanismCode) throws Exception;

    /**
     * 通过机构编码查询机构临时表信息
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public String getMechanismMiddleByMechanismCode(String mechanismCode) throws Exception;

    /**
     * 删除临时表sys_mechanism_middle_oa机构信息
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    Integer deleteMechanismMiddleOa(String mechanismCode) throws Exception;

    /**
     * 删除临时表sys_mechanism_middle_yqgx机构信息
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    Integer deleteMechanismMiddleYqgx(String mechanismCode) throws Exception;


    List<Map<String,Object>> getAppMechanismTree(String appCode) throws Exception;

    Map<String,Object> getRootMap(String appCode) throws Exception;


    List<Map<String,Object>> getSyncMechanismList(String appCode,String createDate) throws Exception;

    Map<String,Object> getSyncMechanismOne(String appCode,String mechanismCode) throws Exception;

    void insertSyncMechanism(Map<String,Object> paraMap) throws Exception;

    void updateSyncMechanism(Map<String,Object> paraMap) throws Exception;

    List<SysMechanismEntity> getMechanismByUserId(String userAcctId) throws Exception;

    List<Map<String,Object>> getUserRoleTree(String appCode) throws Exception;

    List<String> getMechanismCodeByUserId(String userAcctId) throws Exception;

    Map<String,Object> getMechanismByDeptIdAndAppCode(String deptId,String appCode) throws Exception;

    List<Map<String,Object>> getSyncMechanismByUserId(String userAcctId,String appCode) throws Exception;

    List<Map<String,Object>> getRootMechanism(String appCode)throws Exception;

    List<Map<String,Object>> getMechanismByAppCode(String appCode)throws Exception;

    List<String> getAppCodeByMechanismId(String[] mechanismIds)throws Exception;

    String getCodeByMechanismType(String appCode,String code)throws Exception;

    List<Map<String, Object>> getSubDeptList(String appCode,String parentMechanismCode,String mechanismType)throws Exception;


    List<Map<String, Object>> getSubTreeByType(String appCode,String mechanismCode, String mechanismType, String regionLevel)throws Exception;

}
