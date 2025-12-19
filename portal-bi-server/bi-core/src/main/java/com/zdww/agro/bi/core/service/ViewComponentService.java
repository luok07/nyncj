package com.zdww.agro.bi.core.service;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.dto.ViewComponentDTO;
import com.zdww.agro.bi.core.entity.ViewComponent;
import com.zdww.agro.bi.core.mapper.ViewComponentMapper;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.ViewComponentVO;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.NativeWebRequest;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ViewComponentService extends BasicServiceImpl<ViewComponentMapper,ViewComponent> {

    public ViewComponentVO findByKey(Long id) throws BusinessException {
        return BeanUtils.copy(this.getById(id), ViewComponentVO.class);
    }

    public ViewComponentVO create(ViewComponentDTO viewComponent, NativeWebRequest webRequest) throws BusinessException {
        if(enameExist(viewComponent.getEname(),viewComponent.getId())){
            throw new BusinessException("英文名称已经存在");
        }
        if(StrUtil.isEmpty(viewComponent.getCreateUserId())){
            viewComponent.setCreateUserId(getUserId());
        }
        ViewComponent viewComponentInfo = BeanUtils.copy(viewComponent, ViewComponent.class);
        save(viewComponentInfo);
        return BeanUtils.copy(viewComponentInfo,ViewComponentVO.class);
    }

    public ViewComponentVO update(ViewComponentDTO viewComponent) throws BusinessException {
        if(enameExist(viewComponent.getEname(),viewComponent.getId())){
            throw new BusinessException("英文名称已经存在");
        }
        ViewComponent viewComponentInfo = BeanUtils.copy(viewComponent, ViewComponent.class);
        LocalDateTime date = LocalDateTime.now();
        viewComponentInfo.setUpdateTime(date);
        this.updateById(viewComponentInfo);
        return BeanUtils.copy(viewComponentInfo,ViewComponentVO.class);
    }

    public Boolean updateStatus(Long id, Integer status) {
        ViewComponent viewComponentInfo = new ViewComponent();
        viewComponentInfo.setId(id);
        viewComponentInfo.setStatus(status);
        LocalDateTime date = LocalDateTime.now();
        viewComponentInfo.setUpdateTime(date);
        return this.updateById(viewComponentInfo);
    }

    public IPage<ViewComponent> findPage(Integer page, Integer size, String name, Long typeId,
        String userId,Boolean isPublic,NativeWebRequest webRequest) {
        Page<ViewComponent> pageInfo = new Page<ViewComponent>(page,size);
        return baseMapper.findList(pageInfo,name,typeId,userId,isPublic);
    }

    public List<ViewComponentVO> findList(String name, Long typeId, String userId,Boolean isPublic,NativeWebRequest webRequest) throws BusinessException {
        if(userId==null){
            userId = getUserId();
        }
        List<ViewComponent> viewComponentInfos = baseMapper.findList(name,typeId,userId,isPublic);
        if (viewComponentInfos == null || viewComponentInfos.isEmpty()) {
            return Collections.emptyList();
        }

        List<ViewComponentVO> list = new ArrayList<ViewComponentVO>();
        for(int index = 0 ; index < viewComponentInfos.size() ; index ++) {
            ViewComponent bean = viewComponentInfos.get(index);
            ViewComponentVO vo = BeanUtils.copy(bean, ViewComponentVO.class);
            list.add(vo);
        }
        return list;
    }

    public ViewComponentVO findByEname(String ename) throws BusinessException {
        ViewComponent viewComponentInfo = baseMapper.getOne(ename);
        return BeanUtils.copy(viewComponentInfo, ViewComponentVO.class);
    }

    public Boolean enameExist(String ename, Long id) throws BusinessException {
        ViewComponentVO byEname = findByEname(ename);
        return byEname != null && (byEname.getId()!=null && !byEname.getId().equals(id));
    }

    public void deleteViewComponent(Long id) {
        this.removeById(id);
    }
}
