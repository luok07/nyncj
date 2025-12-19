package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysParameter;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * Created by yj on 2018/3/22.
 * @author yj
 */

@Mapper
public interface SysParameterDao {

    /**
     * 获取SysParameter列表信息
     * @param paraTypeId
     * @return
     */
    public List<SysParameter> getAllParameter(@Param("paraTypeId") String paraTypeId,@Param("pageSize") int pageSize,@Param("start") int start);
    /**
     * 获取SysParameter列表的总量
     *
     * @param pageSize
     * @param start
     * @param paraName
     * @param paraTypeId
     * @return
     */
    public List<SysParameter> sysParametersList(@Param("pageSize") int pageSize, @Param("start") int start,
                                                @Param("paraName") String paraName,
                                                @Param("paraTypeId") String paraTypeId);

    /**
     * 根据SysParameterType的id获取SysParameter列表的总量
     *
     * @param pageSize
     * @param start
     * @param paraTypeId
     * @return
     */
    public List<SysParameter> sysParametersListById(@Param("pageSize") int pageSize, @Param("start") int start,
                                                    @Param("paraTypeId") String paraTypeId);

    /**
     * 获取列表总量
     *
     * @param paraName
     * @param pageSize
     * @param start
     * @param paraTypeId
     * @return
     */
    public Integer sysParameterSize(@Param("paraName") String paraName, @Param("pageSize") int pageSize,
                                    @Param("start") int start,@Param("paraTypeId") String paraTypeId);

    /**
     * 根据SysParameterType的id获取列表总量
     *
     * @param paraTypeId
     * @param pageSize
     * @param start
     * @return
     */
    public Integer sysParameterSizeById(@Param("paraTypeId") String paraTypeId, @Param("pageSize") int pageSize, @Param("start") int start);

    /**
     * 根据paraId查找列表信息
     * @param paraId
     * @return
     * @throws Exception
     */
    public SysParameter findByParaId(@Param("paraId") String paraId) throws Exception;
    /**
     * 新建参数信息
     *
     * @param sysParameter
     */
    public void insertSysParameter(@Param("sysParameter") SysParameter sysParameter);

    /**
     * 更新参数信息
     *
     * @param sysParameter
     */
    public void updateSysParameter(@Param("sysParameter") SysParameter sysParameter);

    /**
     * 删除参数类型信息
     *
     * @param groupId
     */
    public void deleteSysParameters(@Param("groupId") List<String> groupId);

    /**
     * 通过code获取参数
     * @param paraTypeId
     * @param paraId
     * @param code
     * @return
     */
    public SysParameter getParameterByCode(@Param("paraTypeId") String paraTypeId, @Param("paraId") String paraId, @Param("code") String code);

    /**
     * 通过参数名查询参数
     * @param paraName
     * @return
     * @throws Exception
     */
    public SysParameter findByParaName(@Param("paraName") String paraName) throws Exception;

    /**
     * 获取表字段类型参数
     * @return
     * @throws Exception
     */
    public List<Map<String, Object>> getFieldTypeList(@Param("paraTypeName") String paraTypeName) throws Exception;

    /**
     * 根据类型获取列表MAp
     * @param paraTypeId
     * @return
     */
    public List<Map<String,Object>> sysParametersListMapById(@Param("paraTypeId") String paraTypeId);

    /**
     * 根据类型获取列表MAp
     * @param paraTypeId
     * @return
     */
    public List<Map<String,Object>> sysParametersListMapByIdForDegree(@Param("paraTypeId") String paraTypeId);


    /**
     * 获取参数列表
     * @param paraTypeId
     * @return
     */
    public List<Map<String,Object>> getSyncAllParameter(@Param("paraTypeId") String paraTypeId,@Param("createDate") String createDate);

    /**
     * 获取参数数量
     * @param paraTypeId
     * @return
     */
    int getParameter(@Param("paraTypeId") String paraTypeId);

    /**
     * 获取参数数量
     * @param paraId
     * @return
     */
    void deleteSyncPara(@Param("paraId") String paraId);

    /**
     * 获取单个参数
     * @param paraId
     * @return
     */
    Map<String,Object> getOneParameterSync(@Param("paraId") String paraId);

}
