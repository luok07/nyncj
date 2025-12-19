package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SysOperator;

import java.util.List;
import java.util.Map;

/**
 * @author lixr
 */
public interface SysOperatorService {


    List<SysOperator> getOperateList(String appCode, String businessName,int pageSize,int start);

    void insertOperate(SysOperator sysOperator);

    void updateOperate(SysOperator sysOperator);

    void deleteOperate(int id);
}
