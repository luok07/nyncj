package com.zdww.agro.governanceserver.service.impl;

import com.zdww.agro.governanceserver.entity.SspProblemType;
import com.zdww.agro.governanceserver.mapper.SspProblemTypeMapper;
import com.zdww.agro.governanceserver.service.ISspProblemTypeService;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

@Service
public class SspProblemTypeServiceImpl extends ServiceImpl<SspProblemTypeMapper, SspProblemType> implements ISspProblemTypeService {


    @Override
    public String getMaxCode() {
        return this.baseMapper.getMaxCode();
    }

    @Override
    public boolean del(String id) {
        boolean update = this.lambdaUpdate().eq(SspProblemType::getId, id)
                .set(SspProblemType::getStatus, "0")
                .update();
        return update;
    }
}