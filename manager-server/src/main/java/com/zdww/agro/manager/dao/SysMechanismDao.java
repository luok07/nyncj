package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysMechanismEntity;
import com.zdww.agro.manager.model.SysMechanismMiddleEntity;
import com.zdww.agro.manager.model.SysAccountMiddle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

/**
 * 目录机构Dao接口
 *
 * @author lixr
 */
@Mapper
public interface SysMechanismDao {

    List<Map<String, Object>> getMechanismList(@Param("appCode")String appCode) throws Exception;


    Map<String, Object> getMechanismOne(@Param("mechanismCode") String mechanismCode) throws Exception;
    /**
     * 通过父级机构Code获取机构树
     * @param parentMechanismCode
     * @return
     * @throws Exception
     */
    public List<SysMechanismEntity> getMechanismTree(@Param("parentMechanismCode") String parentMechanismCode) throws Exception;

    /**
     * 新增机构信息
     * @param mechanismEntity
     * @throws Exception
     */
    public void insertMechanism(@Param("mechanismEntity") SysMechanismEntity mechanismEntity) throws Exception;

    /**
     * 通过机构id查询机构信息
     * @param mechanismId
     * @return
     * @throws Exception
     */
    public SysMechanismEntity getMechanismById(@Param("mechanismId") String mechanismId) throws Exception;

    /**
     * 通过机构id查询机构信息
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public String getMechanismByCode(@Param("mechanismCode") String mechanismCode) throws Exception;

    /**
     * 删除机构信息
     * @param mechanismId
     * @return
     * @throws Exception
     */
    public Integer deleteMechanism(@Param("mechanismId") String mechanismId) throws Exception;

    /**
     * 更新机构信息
     * @param mechanismEntity
     * @return
     * @throws Exception
     */
    public Integer updateMechanism(@Param("mechanismEntity") SysMechanismEntity mechanismEntity) throws Exception;

    SysMechanismEntity getRootNode(@Param("appCode") String appCode) throws Exception;

    List<Map<String, Object>> getChildrenMechanism(@Param("parentMechanismCode") String parentMechanismCode,@Param("appCode") String appCode) throws Exception;

    /**
     * 获取机构树数据
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getTree(@Param("mechanismCode") String mechanismCode,@Param("appCode")String appCode) throws Exception;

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
    public List<Map<String, Object>> getTreeByType(@Param("mechanismCode") String mechanismCode, @Param("mechanismType") String mechanismType,
                                                   @Param("areaCode") String areaCode) throws Exception;

    /**
     * 采集平台省级账号获取组织机构
     * @param mechanismCode
     * @param mechanismType
     * @param areaCode
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getTreeByTypeSh(@Param("mechanismCode") String mechanismCode, @Param("mechanismType") String mechanismType,
                                                     @Param("areaCode") String areaCode) throws Exception;

    /**
     * 判断机构名称是否唯一
     * @param mechanismCode
     * @param mechanismName
     * @return
     * @throws Exception
     */
    public Integer isUnique(@Param("mechanismCode") String mechanismCode, @Param("mechanismName") String mechanismName) throws Exception;

    /**
     * 通过机构名称查询机构信息
     * @param mechanismName
     * @return
     * @throws Exception
     */
    public SysMechanismEntity getMechanismByMechanismName(@Param("mechanismName") String mechanismName) throws Exception;
    /**
     * 通过机构编码查询父级机构
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> selectParentByMechanismCode(@Param("mechanismCode") String mechanismCode)throws Exception;

    /**
     * 通过父编码获取最大的子编码
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public String getMaxCode(@Param("mechanismCode") String mechanismCode)throws Exception;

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
    public void addMechanismMiddle(@Param("mechanismMiddleEntity") SysMechanismMiddleEntity mechanismMiddleEntity) throws Exception;

    /**
     * 将sys_mechanism中数据同步标识改为1
     * @param mechanismId
     * @return
     * @throws Exception
     */
    public Integer updateMechanismSyncSign(@Param("mechanismId") String mechanismId) throws Exception;

    /**
     * 通过机构名称查询机构临时表信息
     * @param mechanismName
     * @return
     * @throws Exception
     */
    public String getMechanismMiddleByMechanismName(@Param("mechanismName") String mechanismName) throws Exception;

    /**
     * 删除临时表机构信息
     * @param mechanismId
     * @return
     * @throws Exception
     */
    Integer deleteMechanismMiddle(@Param("mechanismId") String mechanismId) throws Exception;

    /**
     * 根据mechanismCode获取机构表数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getMechanismDataByMechanismCode(@Param("mechanismCode") String mechanismCode)throws Exception;

    /**
     * 删除sys_mechanism中数据
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public Integer updateMechanismState(@Param("mechanismCode") String mechanismCode) throws Exception;

    /**
     * 更新sys_mechanism数据
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public Integer updateMechanismData(@Param("mechanismCode") String mechanismCode, @Param("mechanismName") String mechanismName,
                                       @Param("parentMechanismCode") String parentMechanismCode, @Param("mechanismType") String mechanismType) throws Exception;

    /**
     * 根据mechanismCode获取机构表数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getMechanismByVagueMechanismName(@Param("mechanismName") String mechanismName)throws Exception;

    /**
     * 从测试数据库test中机构信息中间表t_org_view获取数据
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getMechanismByTempView()throws Exception;

    /**
     * 更新测试数据库test中机构信息中间表t_org_view的数据
     * @param userCode
     * @return
     * @throws Exception
     */
    public void updateTempViewMechanism(@Param("mechanismCode") String mechanismCode) throws Exception;

    /**
     * 通过机构编码查询机构临时表信息
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    public String getMechanismMiddleByMechanismCode(@Param("mechanismCode") String mechanismCode) throws Exception;

    /**
     * 删除临时表sys_mechanism_middle_oa机构信息
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    Integer deleteMechanismMiddleOa(@Param("mechanismCode") String mechanismCode) throws Exception;

    /**
     * 删除临时表sys_mechanism_middle_yqgx机构信息
     * @param mechanismCode
     * @return
     * @throws Exception
     */
    Integer deleteMechanismMiddleYqgx(@Param("mechanismCode") String mechanismCode) throws Exception;

    List<Map<String,Object>> getAppMechanismTree(@Param("appCode") String appCode) throws Exception;

    Map<String,Object> getRootMap(@Param("appCode") String appCode) throws Exception;


    List<String> getMechanismCodeByUserId(@Param("userAcctId") String userAcctId) throws Exception;


    List<Map<String,Object>> getSyncMechanismList(@Param("appCode") String appCode,@Param("createDate") String createDate) throws Exception;

    Map<String,Object> getSyncMechanismOne(@Param("appCode") String appCode,@Param("mechanismCode") String mechanismCode) throws Exception;

    void insertSyncMechanism(@Param("paraMap") Map<String, Object> paraMap) throws Exception;

    void updateSyncMechanism(@Param("paraMap") Map<String, Object> paraMap) throws Exception;

    List<SysMechanismEntity> getMechanismByUserId(@Param("userAcctId") String userAcctId) throws Exception;

    List<Map<String, Object>> getUserRoleTree(@Param("appCode") String appCode) throws Exception;

    Map<String, Object> getMechanismByDeptIdAndAppCode(@Param("deptId") String deptId,@Param("appCode") String appCode) throws Exception;

    List<Map<String, Object>> getSyncMechanismByUserId(@Param("userAcctId") String userAcctId,@Param("appCode") String appCode)throws Exception;

    List<Map<String, Object>> getRootMechanism(@Param("appCode") String appCode)throws Exception;

    List<Map<String, Object>> getMechanismByAppCode(@Param("appCode") String appCode)throws Exception;

    List<String> getAppCodeByMechanismId(@Param("mechanismIds") String[] mechanismIds)throws Exception;

    String getCodeByMechanismType(@Param("appCode") String appCode,@Param("code") String code)throws Exception;

    List<Map<String, Object>> getSubDeptList(@Param("appCode") String appCode,@Param("parentMechanismCode")String parentMechanismCode, @Param("mechanismType")String mechanismType)throws Exception;


    List<Map<String, Object>> getSubTreeByType(@Param("appCode") String appCode,@Param("mechanismCode") String mechanismCode,@Param("mechanismType") String mechanismType,@Param("regionLevel") String regionLevel)throws Exception;
}
