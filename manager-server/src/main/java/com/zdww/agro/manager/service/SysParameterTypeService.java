package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysParameterType;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/3/21.
 * @author yj
 */
public interface SysParameterTypeService {

    /**
     * 获取SysParameterType列表信息
     * @param appCode
     *
     * @author lixr 修改
     * @return
     */
    List<SysParameterType> getAllParameterType(String paraTypeName,String appCode,int pageSize,int start);

    /**
     * 获取单个列表信息
     * @param paraTypeId
     * @param paraTypeName
     *
     * @author lixr 修改
     * @return
     */
    List<SysParameterType> getParameterTypeOne(String paraTypeId,String paraTypeName);

    /**
     * 根据paraTypeId查找列表信息
     * @param paraTypeId
     * @return
     * @throws Exception
     */
    public SysParameterType findByParaTypeId(String paraTypeId) throws Exception;
    /**
     * 获取SysParameterType列表的总量
     * @param pageSize
     * @param start
     * @param paraTypeName
     * @return
     */
    List<SysParameterType> sysParameterTypesList(Integer pageSize, Integer start, String paraTypeName);

    /**
     * 获取列表总量
     * @param pageSize
     * @param start
     * @param paraTypeName
     * @return
     */
    Integer sysParameterTypeSize(int pageSize, int start, String paraTypeName);

    /**
     * 新建参数类型
     * @param SysParameterTypeEntity
     */
    public void insertSysParameterType(SysParameterType SysParameterTypeEntity);

    /**
     * 更新参数类型信息
     * @param SysParameterTypeEntity
     */
    public void updateSysParameterType(SysParameterType SysParameterTypeEntity);

    /**
     * 删除数类型信息
     * @param groupId
     */
    public void deleteSysParameterTypes(List<String> groupId);

    /**
     * 重复名称验证
     * @param paraTypeId
     * @param paraTypeName
     * @return
     * @throws Exception
     */
    public String checkParaTypeName(String paraTypeId, String paraTypeName) throws Exception;

    /**
     * 获取所有参数
     * @param paraName
     * @param page
     * @param pageSize
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getSysParameters(String paraName,Integer page, Integer pageSize)throws Exception;


    /***********************************************第三方接口******************************************/

    /**
     * 获取参数类型列表
     * @param appCode
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAllParameterSyncType(String appCode,String createDate)throws Exception;

    /**
     * 获取单个参数类型列表
     * @param appCode
     * @return
     * @throws Exception
     */
    public Map<String,Object> getOneParameterSyncType(String appCode,String paraTypeName)throws Exception;


    /**
     * 删除参数类型校验
     * @param paraTypeId
     * @return
     * @throws Exception
     */
    public int findParameterByParaTypeId(String paraTypeId)throws Exception;

    /**
     * 删除参数类型
     * @param paraTypeId
     * @return
     * @throws Exception
     */
    public void deleteSyncSysParameterType(String paraTypeId)throws Exception;


}
