package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysParameter;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/3/22.
 * @author yj
 */
public interface SysParameterService {

    /**
     * 获取SysParameter列表信息
     * @param paraTypeId
     * @return
     */
    public List<SysParameter> getAllParameter(String paraTypeId,int pageSize,int start);

    /**
     * 获取SysParameter列表的总量
     * @param pageSize
     * @param start
     * @param paraName
     * @param paraTypeId
     * @return
     */
    public List<SysParameter> sysParametersList(int pageSize, int start, String paraName, String paraTypeId);

    /**
     * 通过code获取参数
     * @param paraTypeId
     * @param paraId
     * @param code
     * @return
     */
    public SysParameter getParameterByCode(String paraTypeId, String paraId, String code);

    /**
     * 根据paraId查找列表信息
     * @param paraId
     * @return
     * @throws Exception
     */
    public SysParameter findByParaId(String paraId) throws Exception;
    /**
     * 根据SysParameterType的id获取SysParameter列表的总量
     *
     * @param pageSize
     * @param start
     * @param paraTypeId
     * @return
     */
    public List<SysParameter> sysParametersListById(int pageSize, int start, String paraTypeId);

    /**
     * 根据SysParameterType的id获取SysParameter列表的总量
     * 张鑫周
     * @param paraTypeId
     * @return
     */
    public List<Map<String,Object>> sysParametersListByIdMap(String paraTypeId);

    /**
     * 根据SysParameterType的id获取SysParameter列表的总量
     * 张鑫周
     * @param paraTypeId
     * @return
     */
    public List<Map<String,Object>> sysParametersListByIdMapForDegree(String paraTypeId);

    /**
     * 获取列表总量
     * @param pageSize
     * @param start
     * @param paraName
     * @param paraTypeId
     * @return
     */
    public Integer sysParameterSize(int pageSize, int start, String paraName, String paraTypeId);

    /**
     * 根据SysParameterType的id获取列表总量
     *
     * @param pageSize
     * @param start
     * @param paraTypeId
     * @return
     */
    public Integer sysParameterSizeById(int pageSize, int start, String paraTypeId);

    /**
     * 新建参数信息
     *
     * @param sysParameter
     */
    public void insertSysParameter(SysParameter sysParameter);

    /**
     * 更新参数信息
     *
     * @param sysParameter
     */
    public void updateSysParameter(SysParameter sysParameter);

    /**
     * 删除参数信息
     *
     * @param groupId
     */
    public void deleteSysParameters(List<String> groupId);

    /**
     * 通过参数名查询参数
     * @param paraName
     * @return
     * @throws Exception
     */
    public SysParameter findByParaName(String paraName) throws Exception;

    /**
     * 获取表字段类型参数
     * @return
     * @throws Exception
     */
    List<Map<String, Object>> getFieldTypeList(String paraTypeName) throws Exception;
/**********************************************第三方接口********************************************/
    /**
     * 获取表字段类型参数
     * @return
     * @throws Exception
     */
    List<Map<String,Object>> getSyncAllParameter(String paraTypeId,String createDate) throws Exception;

    /**
     * 获取参数数量
     * @return
     * @throws Exception
     */
    int getParameter(String paraTypeId) throws Exception;

    /**
     * 删除参数信息
     *
     * @param paraId
     */
    public void deleteSyncPara(String paraId) throws Exception;

    /**
     * 获取单个参数信息
     *
     * @param paraId
     */
    public Map<String, Object> getOneParameterSync(String paraId) throws Exception;


}
