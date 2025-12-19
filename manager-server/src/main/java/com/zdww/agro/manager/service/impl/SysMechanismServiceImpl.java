package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SysMechanismDao;
import com.zdww.agro.manager.model.SysMechanismEntity;
import com.zdww.agro.manager.model.SysMechanismMiddleEntity;
import com.zdww.agro.manager.service.SysMechanismService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 目录机构service实现类
 *
 * @author lixr
 */
@Service(value = "mechanismServiceImpl")
public class SysMechanismServiceImpl implements SysMechanismService {
    @Autowired
    private SysMechanismDao mechanismDao;

    @Override
    public List<Map<String, Object>> getMechanismList(String appCode) throws Exception {
        return mechanismDao.getMechanismList(appCode);
    }

    @Override
    public Map<String, Object> getMechanismOne(String mechanismCode) throws Exception {
        return mechanismDao.getMechanismOne(mechanismCode);
    }
    @Override
    public List<SysMechanismEntity> getMechanismTree(String parentMechanismCode) throws Exception {
        return mechanismDao.getMechanismTree(parentMechanismCode);
    }

    @Override
    public void insertMechanism(SysMechanismEntity mechanismEntity) throws Exception {
        mechanismDao.insertMechanism(mechanismEntity);
    }

    @Override
    public SysMechanismEntity getMechanismById(String mechanismId) throws Exception {
        return mechanismDao.getMechanismById(mechanismId);
    }

    @Override
    public String getMechanismByCode(String mechanismCode) throws Exception {
        return mechanismDao.getMechanismByCode(mechanismCode);
    }

    @Override
    public Integer deleteMechanism(String mechanismId) throws Exception {
        return mechanismDao.deleteMechanism(mechanismId);
    }

    @Override
    public Integer updateMechanism(SysMechanismEntity mechanismEntity) throws Exception {
        return mechanismDao.updateMechanism(mechanismEntity);
    }

    @Override
    public SysMechanismEntity getRootNode(String appCode) throws Exception {
        return mechanismDao.getRootNode(appCode);
    }

    @Override
    public List<Map<String, Object>> getChildrenMechanism(String parentMechanismCode,String appCode) throws Exception {
        return mechanismDao.getChildrenMechanism(parentMechanismCode,appCode);
    }

    @Override
    public List<Map<String, Object>> getTree(String mechanismCode,String appCode) throws Exception {
        return mechanismDao.getTree(mechanismCode,appCode);
    }

    @Override
    public List<Map<String, Object>> getAppOfMechanism() throws Exception {
        return mechanismDao.getAppOfMechanism();
    }

    @Override
    public List<Map<String, Object>> getTreeByType(String mechanismCode, String mechanismType, String areaCode) throws Exception {
        //机构列表
        List<Map<String, Object>> deptList = null;
        /*if(mechanismCode.length() == 10 && "140000".equals(areaCode)){
            deptList = mechanismDao.getTreeByTypeSh(mechanismCode, mechanismType, areaCode);
        }else{
            deptList = mechanismDao.getTreeByType(mechanismCode, mechanismType, areaCode);
        }*/
        deptList = mechanismDao.getTreeByTypeSh(mechanismCode, mechanismType, areaCode);
        return deptList;
    }

    @Override
    public boolean isUnique(String mechanismCode, String mechanismName) throws Exception {
        Integer unique = mechanismDao.isUnique(mechanismCode, mechanismName);
        if (unique == 0) {
            return true;
        }
        return false;
    }

    @Override
    public SysMechanismEntity getMechanismByMechanismName(String mechanismName) throws Exception {
        return mechanismDao.getMechanismByMechanismName(mechanismName);
    }

    @Override
    public List<Map<String, Object>> getParentByCode(String mechanismCode) throws Exception {
        return mechanismDao.selectParentByMechanismCode(mechanismCode);
    }

    @Override
    public String getMaxCode(String mechanismCode) throws Exception {
        return mechanismDao.getMaxCode(mechanismCode);
    }

    @Override
    public List<Map<String, Object>> getAllMechanismMiddleData() throws Exception {
        return mechanismDao.getAllMechanismMiddleData();
    }

    @Override
    public void deleteAllMechanismMiddleData() throws Exception {
        mechanismDao.deleteAllMechanismMiddleData();
    }

    @Override
    public void deleteAllMechanismData() throws Exception {

    }

    @Override
    public List<Map<String, Object>> getMechanismBySyncSign() throws Exception {
        return mechanismDao.getMechanismBySyncSign();
    }

    @Override
    public void addMechanismMiddle(SysMechanismMiddleEntity mechanismMiddleEntity) throws Exception {
        mechanismDao.addMechanismMiddle(mechanismMiddleEntity);
    }

    @Override
    public Integer updateMechanismSyncSign(String mechanismId) throws Exception {
        return mechanismDao.updateMechanismSyncSign(mechanismId);
    }

    @Override
    public String getMechanismMiddleByMechanismName(String mechanismName) throws Exception {
        return mechanismDao.getMechanismMiddleByMechanismName(mechanismName);
    }

    @Override
    public Integer deleteMechanismMiddle(String mechanismId) throws Exception {
        return mechanismDao.deleteMechanismMiddle(mechanismId);
    }

    @Override
    public List<Map<String, Object>> getMechanismDataByMechanismCode(String mechanismCode) throws Exception {
        return mechanismDao.getMechanismDataByMechanismCode(mechanismCode);
    }

    @Override
    public Integer updateMechanismState(String mechanismCode) throws Exception {
        return mechanismDao.updateMechanismState(mechanismCode);
    }

    @Override
    public Integer updateMechanismData(String mechanismCode,String mechanismName,String parentMechanismCode,String mechanismType) throws Exception {
        return mechanismDao.updateMechanismData(mechanismCode,mechanismName,parentMechanismCode,mechanismType);
    }

    @Override
    public List<Map<String,Object>> getMechanismByVagueMechanismName(String mechanismName) throws Exception {
        return mechanismDao.getMechanismByVagueMechanismName(mechanismName);
    }

    @Override
    public List<Map<String, Object>> getMechanismByTempView() throws Exception {
        return mechanismDao.getMechanismByTempView();
    }

    @Override
    public void updateTempViewMechanism(String mechanismCode) throws Exception {
        mechanismDao.updateTempViewMechanism(mechanismCode);
    }

    @Override
    public String getMechanismMiddleByMechanismCode(String mechanismCode) throws Exception {
        return mechanismDao.getMechanismMiddleByMechanismCode(mechanismCode);
    }

    @Override
    public Integer deleteMechanismMiddleOa(String mechanismCode) throws Exception {
        return mechanismDao.deleteMechanismMiddleOa(mechanismCode);
    }

    @Override
    public Integer deleteMechanismMiddleYqgx(String mechanismCode) throws Exception {
        return mechanismDao.deleteMechanismMiddleYqgx(mechanismCode);
    }

    @Override
    public List<Map<String, Object>> getAppMechanismTree(String appCode) throws Exception {
        return mechanismDao.getAppMechanismTree(appCode);
    }

    @Override
    public Map<String, Object> getRootMap(String appCode) throws Exception {
        return mechanismDao.getRootMap(appCode);
    }

    @Override
    public List<Map<String, Object>> getSyncMechanismList(String appCode,String createDate) throws Exception {
        return mechanismDao.getSyncMechanismList(appCode,createDate);
    }

    @Override
    public Map<String, Object> getSyncMechanismOne(String appCode, String mechanismCode) throws Exception {
        return mechanismDao.getSyncMechanismOne(appCode,mechanismCode);
    }

    @Override
    public void insertSyncMechanism(Map<String, Object> paraMap) throws Exception {
        mechanismDao.insertSyncMechanism(paraMap);
    }

    @Override
    public void updateSyncMechanism(Map<String, Object> paraMap) throws Exception {
        mechanismDao.updateSyncMechanism(paraMap);
    }

    @Override
    public List<SysMechanismEntity> getMechanismByUserId(String userAcctId) throws Exception {
        return mechanismDao.getMechanismByUserId(userAcctId);
    }

    @Override
    public List<Map<String, Object>> getUserRoleTree(String appCode) throws Exception {
        return mechanismDao.getUserRoleTree(appCode);
    }

    @Override
    public List<String> getMechanismCodeByUserId(String userAcctId) throws Exception {
        return mechanismDao.getMechanismCodeByUserId(userAcctId);
    }

    @Override
    public Map<String, Object> getMechanismByDeptIdAndAppCode(String deptId, String appCode) throws Exception {
        return mechanismDao.getMechanismByDeptIdAndAppCode(deptId,appCode);
    }

    @Override
    public List<Map<String, Object>> getSyncMechanismByUserId(String userAcctId,String appCode) throws Exception {
        return mechanismDao.getSyncMechanismByUserId(userAcctId,appCode);
    }

    @Override
    public List<Map<String, Object>> getRootMechanism(String appCode) throws Exception {
        return mechanismDao.getRootMechanism(appCode);
    }

    @Override
    public List<Map<String, Object>> getMechanismByAppCode(String appCode) throws Exception {
        return mechanismDao.getMechanismByAppCode(appCode);
    }

    @Override
    public List<String> getAppCodeByMechanismId(String[] mechanismIds) throws Exception {
        return mechanismDao.getAppCodeByMechanismId(mechanismIds);
    }

    @Override
    public String getCodeByMechanismType(String appCode, String code) throws Exception {
        return mechanismDao.getCodeByMechanismType(appCode,code);
    }

    @Override
    public List<Map<String, Object>> getSubDeptList(String appCode,String parentMechanismCode, String mechanismType) throws Exception {
        return mechanismDao.getSubDeptList(appCode,parentMechanismCode,mechanismType);
    }

    @Override
    public List<Map<String, Object>> getSubTreeByType(String appCode, String mechanismCode, String mechanismType, String regionLevel) throws Exception {
        return mechanismDao.getSubTreeByType(appCode,mechanismCode,mechanismType,regionLevel);
    }
}
