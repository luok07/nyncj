package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.SysOperator;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @author lixr
 */
@Mapper
public interface SysOperatorDao {

    List<SysOperator> getOperateList(@Param("appCode") String appCode,@Param("businessName") String businessName,@Param("pageSize") int pageSize,@Param("start") int start);

    void insertOperate(@Param("sysOperator") SysOperator sysOperator);

    void updateOperate(@Param("sysOperator") SysOperator sysOperator);

    void deleteOperate(@Param("id") int id);
}
