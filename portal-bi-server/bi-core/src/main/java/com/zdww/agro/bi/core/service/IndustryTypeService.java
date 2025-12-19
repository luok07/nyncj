package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.IndustryType;
import com.zdww.agro.bi.core.mapper.IndustryTypeMapper;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.IndustryTypeVO;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
public class IndustryTypeService extends BasicServiceImpl<IndustryTypeMapper, IndustryType> {

    public List<IndustryTypeVO> findAll(String name, String userId) {
        List<IndustryType> industryTypes = baseMapper.list(name, userId);
        if (industryTypes == null || industryTypes.isEmpty()) {
            return Collections.emptyList();
        }
        return BeanUtils.copyListToList(industryTypes, IndustryTypeVO.class);
    }

    public IPage<IndustryType> findPage(Integer page, Integer size, String name, Date startTime, Date endTime, String userId) {
        Page<IndustryType> pageInfo = new Page<IndustryType>(page, size);
        return baseMapper.list(pageInfo, name, userId);
    }

    public void saveIndustryType(IndustryType industryType) {
        this.save(industryType);
    }

    public void updateIndustryType(IndustryType industryType) {
        this.updateById(industryType);
    }

    public void deleteIndustryType(Long id) {
        this.removeById(id);
    }

    public IndustryType findById(Long id) {
        return this.getById(id);
    }
}
