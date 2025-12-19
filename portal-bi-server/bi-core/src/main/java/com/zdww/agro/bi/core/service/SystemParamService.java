package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.SystemParam;
import com.zdww.agro.bi.core.mapper.SystemParamMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class SystemParamService extends BasicServiceImpl<SystemParamMapper, SystemParam>  {

    public List<SystemParam> find(String name, String code, String userId) {
        return baseMapper.list(name, code, userId, null, null);
    }

    public IPage<SystemParam> findPage(Integer page, Integer size, String name, String code, Date startTime, Date endTime, String userId) {
        Page<SystemParam> pageInfo = new Page<SystemParam>(page, size);

        return baseMapper.list(pageInfo, name, code, userId, startTime, endTime);
    }

    public void saveSystemParam(SystemParam systemParam) {
        this.save(systemParam);
    }

    public void updateSystemParam(SystemParam systemParam) {
        this.updateById(systemParam);
    }

    public void deleteSystemParamById(Long id) {
        this.removeById(id);
    }

    public SystemParam findById(Long id) {
        return this.getById(id);
    }
}
