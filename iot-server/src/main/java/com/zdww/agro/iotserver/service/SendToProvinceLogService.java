package com.zdww.agro.iotserver.service;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.iotserver.entity.SendToProvinceLog;

public interface SendToProvinceLogService extends IService<SendToProvinceLog> {

    Page<SendToProvinceLog> pageList(int pageNo, int pageSize, String sbbh);
}
