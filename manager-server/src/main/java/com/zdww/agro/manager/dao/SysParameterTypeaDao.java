package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysParameterType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/3/21.
 * @author yj
 */

@Mapper
public interface SysParameterTypeaDao {

    /**
     * 获取SysParameterType列表信息
     * @param appCode
     * @author lixr 修改
     * @return
     */
    public List<SysParameterType> getAllParameterType(@Param("paraTypeName") String paraTypeName,@Param("appCode") String appCode,@Param("pageSize") int pageSize,@Param("start") int start);

    /**
     * 获取SysParameterType列表信息
     * @param paraTypeId
     * @param paraTypeName
     * @author lixr 修改
     * @return
     */
    public List<SysParameterType> getParameterTypeOne(@Param("paraTypeId") String paraTypeId,@Param("paraTypeName") String paraTypeName);
    /**
     * 通过参数类型名称得到信息
     * @param paraTypeName
     * @return
     */
    public SysParameterType parameterTypeGet(@Param("paraTypeName") String paraTypeName);
    /**
     * 获取SysParameterType列表的总量
     * @param pageSize
     * @param start
     * @param paraTypeName
     * @return
     */
    public List<SysParameterType> sysParameterTypesList(@Param("pageSize") Integer pageSize, @Param("start") Integer start,
                                                        @Param("paraTypeName") String paraTypeName);

    /**
     * 根据paraTypeId查找列表信息
     * @param paraTypeId
     * @return
     * @throws Exception
     */
    public SysParameterType findByParaTypeId(@Param("paraTypeId") String paraTypeId) throws Exception;
    /**
     * 获取列表总量
     * @param paraTypeName
     * @param pageSize
     * @param start
     * @return
     */
    public Integer sysParameterTypeSize(@Param("paraTypeName")String paraTypeName,@Param("pageSize") int pageSize,@Param("start") int start);

    /**
     * 新建参数类型
     * @param SysParameterTypeEntity
     */
    public void insertSysParameterType(@Param("SysParameterTypeEntity") SysParameterType SysParameterTypeEntity);

    /**
     * 更新参数类型信息
     * @param SysParameterTypeEntity
     */
    public void updateSysParameterType(@Param("SysParameterTypeEntity") SysParameterType SysParameterTypeEntity);

    /**
     * 删除数类型信息
     * @param groupId
     */
    public void deleteSysParameterTypes(@Param("groupId") List<String> groupId);

    /**
     * 重复名称验证
     * @param paraTypeId
     * @param paraTypeName
     * @return
     * @throws Exception
     */
    public String checkParaTypeName(@Param("paraTypeId") String paraTypeId, @Param("paraTypeName") String paraTypeName) throws Exception;

    /**
     * 获取所有参数
     * @param paraName
     * @param page
     * @param pageSize
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getSysParameters(@Param("paraName") String paraName,@Param("page") Integer page,@Param("pageSize") Integer pageSize)throws Exception;



    /**************************************第三方接口******************************************/
    /**
     * 获取参数类型列表
     * @param appCode
     * @return
     * @throws Exception
     */
    public List<Map<String,Object>> getAllParameterSyncType(@Param("appCode") String appCode,@Param("createDate") String createDate);

    /**
     * 获取单个参数类型列表
     * @param appCode
     * @param paraTypeName
     * @return
     * @throws Exception
     */
    public Map<String,Object> getOneParameterSyncType(@Param("appCode") String appCode,@Param("paraTypeName") String paraTypeName);

    /**
     * 获取单个参数类型列表
     * @param paraTypeId
     * @return
     * @throws Exception
     */
    public int findParameterByParaTypeId(@Param("paraTypeId") String paraTypeId);


    /**
     * 获取单个参数类型列表
     * @param paraTypeId
     * @return
     * @throws Exception
     */
    public void deleteSyncSysParameterType(@Param("paraTypeId") String paraTypeId);

}
