package com.zdww.agro.manager.service.impl.sys;

import com.zdww.agro.manager.mapper.SysAreaMapper;
import com.zdww.agro.manager.mapper.SysPlatformInfoMapper;
import com.zdww.agro.manager.model.SysArea;
import com.zdww.agro.manager.model.SysPlatformInfo;
import com.zdww.agro.manager.service.SysPlatformInfoService;
import com.zdww.agro.manager.utils.UUIDTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import tk.mybatis.mapper.entity.Example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author xioali
 */
@Service(value = "sysPlatformInfoServiceImpl")
public class SysPlatformInfoServiceImpl implements SysPlatformInfoService {
    @Autowired
    private SysPlatformInfoMapper sysPlatformInfoMapper;
    @Autowired
    private SysAreaMapper sysAreaMapper;

    @Override
    public List<SysPlatformInfo> getAll() {
        Example example = new Example(SysPlatformInfo.class);
        Example.Criteria criteria = example.createCriteria();
        return sysPlatformInfoMapper.selectByExample(example);
    }

    @Override
    public List<String> getPlatfromIdList(String platformArea) {
        return sysPlatformInfoMapper.getPlatfromIdList(platformArea);
    }

    @Override
    public List<Map<String, Object>> getApplicationCategory(List<String> platIdList, String platformId, String platFormType, String jhlogotp, String wjhlogotp, String areaCode,String accountId) {
        return sysPlatformInfoMapper.getApplicationCategory(platIdList, platformId, platFormType, jhlogotp, wjhlogotp, areaCode,accountId);
    }

    @Override
    public List<Map<String, Object>> getApplicationType(List<String> platIdList, String platformId, String platFormType, String areaCode,String accountId) {
        return sysPlatformInfoMapper.getApplicationType(platIdList, platformId, platFormType, areaCode,accountId);
    }

    @Override
    public List<Map<String, Object>> getFunctions(List<String> platIdList, String platformId, String platFormType, String areaCode, String paraCode,String accountId,Integer pageSize,Integer page) {
        return sysPlatformInfoMapper.getFunctions(platIdList, platformId, platFormType, areaCode, paraCode,accountId,pageSize,page);
    }

    @Override
    public int deletePlatform(String id) {
        return sysPlatformInfoMapper.deletePlatform(id);
    }

    @Override
    public SysPlatformInfo getPlatformById(String id) {
        return sysPlatformInfoMapper.findByKey(id);
    }

    @Override
    public SysPlatformInfo getPlatformInfoByCode(String platformArea, String paraCode) {
        return sysPlatformInfoMapper.getPlatformInfoByCode(platformArea, paraCode);
    }

    @Override
    public SysArea getPlatformAreaByCode(String code) {
        SysArea param = new SysArea();
        if (!StringUtils.isEmpty(code)) {
            param.setAreaCode(code);
            return sysAreaMapper.selectOne(param);
        }
        return null;
    }

    @Override
    public List<SysPlatformInfo> getPlatformTree(String parentId) {
        List<SysPlatformInfo> platformInfoList = new ArrayList<SysPlatformInfo>();
        Example example = new Example(SysPlatformInfo.class);

        if (!StringUtils.isEmpty(parentId)) {
            example.createCriteria().andEqualTo("parentId", parentId);
        } else {
            example.createCriteria().andIsNull("parentId");
        }
        example.orderBy("orderNum");
        platformInfoList = sysPlatformInfoMapper.selectByExample(example);
        return platformInfoList;
    }

    @Override
    public List<SysArea> getAreaChildren(String parentId) {
        List<SysArea> areaList = null;
        Example example = new Example(SysArea.class);

        if (!StringUtils.isEmpty(parentId)) {
            example.createCriteria().andEqualTo("parentAreaCode", parentId);
        } else {
            example.createCriteria().andEqualTo("parentAreaCode", "00000");
        }
        example.orderBy("areaCode");
        areaList = sysAreaMapper.selectByExample(example);
        return areaList;
    }

    @Override
    public Integer updatePlatform(SysPlatformInfo sysPlatformInfo) {
        Example example = new Example(SysPlatformInfo.class);
        example.createCriteria().andEqualTo("platformId", sysPlatformInfo.getPlatformId());
        return sysPlatformInfoMapper.updateByExampleSelective(sysPlatformInfo, example);
    }

    @Override
    public SysPlatformInfo insertPlatform(SysPlatformInfo sysPlatformInfo) {
        String id = UUIDTool.getUUID();
        sysPlatformInfo.setPlatformId(id);
        int result = sysPlatformInfoMapper.insert(sysPlatformInfo);
        if (result > 0) {
            return sysPlatformInfo;
        } else {
            return null;
        }
    }

    @Override
    public List<Map<String, Object>> getPlatformList(String platformId, int pageSize, int start) throws Exception {
        return sysPlatformInfoMapper.getPlatformList(platformId, pageSize, start);
    }

    @Override
    public SysPlatformInfo getPlatformByAreaCodeAndPlatformType(String areaCode, String platformType) throws Exception {
        return sysPlatformInfoMapper.findByAreaCodeAndPlatformType(areaCode, platformType);
    }

    @Override
    public Integer getPlatformSize(String platformId) throws Exception {
        return sysPlatformInfoMapper.getPlatformSize(platformId);
    }

    @Override
    public List<Map<String, Object>> getIndexPlatInfoList(List<String> platIdList, String platformArea, String paraCode,String accountId) throws Exception {
        return sysPlatformInfoMapper.getIndexPlatInfoList(platIdList, platformArea, paraCode,accountId);
    }

    @Override
    public List<SysPlatformInfo> getPlatformByParams(String platformId, List<String> platIdList, String areaCode, String platformType,String accountId) throws Exception {
        return sysPlatformInfoMapper.getPlatformByParams(platformId, platIdList, areaCode, platformType,accountId);
    }

    @Override
    public List<String> getPlatIdList(String userAcctId) throws Exception {
        return sysPlatformInfoMapper.getPlatIdList(userAcctId);
    }

    @Override
    public List<Map<String, Object>> getTree(String category) throws Exception {
        return sysPlatformInfoMapper.getTree(category);
    }

    @Override
    public List<Map<String, Object>> getAreaTree() throws Exception {
        return sysPlatformInfoMapper.getAreaTree();
    }

    @Override
    public boolean hasRelate(String platId) throws Exception {
        int result = sysPlatformInfoMapper.hasRelate(platId);
        if (result > 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isUnique(String id, String name, String parentId) throws Exception {
        if (id == null || name == null || parentId == null) {
            throw new Exception();
        }
        int result = sysPlatformInfoMapper.isUnique(id, name,parentId);
        if (result == 0) {
            return true;
        }
        return false;
    }
}
