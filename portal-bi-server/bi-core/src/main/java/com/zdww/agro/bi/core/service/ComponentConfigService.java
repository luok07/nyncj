package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.ComponentConfig;
import com.zdww.agro.bi.core.mapper.ComponentConfigMapper;
import org.springframework.stereotype.Service;

@Service
public class ComponentConfigService extends BasicServiceImpl<ComponentConfigMapper, ComponentConfig> {

  public IPage<ComponentConfig> findPage(Integer page, Integer size, Long parentId) {
    Page<ComponentConfig> pageInfo = new Page<>(page, size);
    return baseMapper.findPage(pageInfo, parentId);
  }

}
