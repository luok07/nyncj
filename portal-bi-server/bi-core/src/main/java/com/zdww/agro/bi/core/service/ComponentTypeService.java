package com.zdww.agro.bi.core.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.dto.ComponentTypeDTO;
import com.zdww.agro.bi.core.entity.ComponentType;
import com.zdww.agro.bi.core.mapper.ComponentTypeMapper;
import com.zdww.agro.bi.core.util.BeanUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
public class ComponentTypeService extends BasicServiceImpl<ComponentTypeMapper, ComponentType> {

    @Resource
    private ComponentTypeMapper componentTypeMapper;

    public List<ComponentTypeDTO> findAll(String name, String userId, Long parentId) {
        List<ComponentType> componentTypes = baseMapper.findAll(name, userId, parentId);
        if (componentTypes == null || componentTypes.isEmpty()) {
            return Collections.emptyList();
        }
        return BeanUtils.copyListToList(componentTypes, ComponentTypeDTO.class);
    }

    public IPage<ComponentType> findPage(Integer page, Integer size, String name, String userId, Long parentId) {
        Page<ComponentType> pageInfo = new Page<ComponentType>(page, size);
        return baseMapper.findAll(pageInfo, name, userId, parentId);
    }

    public Boolean enameExist(String ename, Long id) {
        ComponentType byEname = componentTypeMapper.queryComponentTypeByEname(ename, Consts.COMPONENT_TYPE_DELETED_FLAG_FALSE);
        return byEname != null && (byEname.getId() != null && !byEname.getId().equals(id));
    }

    public void saveComponentType(ComponentType componentType) {
        this.save(componentType);
    }

    public void updateComponentType(ComponentType componentType) {
        this.updateById(componentType);
    }

    public void deleteComponentType(Long id) {
        this.deleteComponentType(id);
    }

    public ComponentType findById(Long id) {
        return this.findById(id);
    }
}
