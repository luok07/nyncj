package com.zdww.agro.iotserver.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.iotserver.entity.SendToProvinceLog;
import com.zdww.agro.iotserver.mapper.SendToProvinceLogMapper;
import com.zdww.agro.iotserver.service.SendToProvinceLogService;
import org.springframework.stereotype.Service;


@Service
public class SendToProvinceLogServiceImpl extends ServiceImpl<SendToProvinceLogMapper, SendToProvinceLog> implements SendToProvinceLogService {
    @Override
    public Page<SendToProvinceLog> pageList(int pageNo, int pageSize, String sbbh) {
        Page<SendToProvinceLog> page = this.lambdaQuery()
                .like(ObjectUtil.isNotEmpty(sbbh), SendToProvinceLog::getSbbh, sbbh)
                .page(new Page<>(pageNo, pageSize));
        return page;
    }
}
