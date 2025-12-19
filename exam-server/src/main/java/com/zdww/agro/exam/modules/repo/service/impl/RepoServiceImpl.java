package com.zdww.agro.exam.modules.repo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.core.utils.BeanMapper;
import com.zdww.agro.exam.modules.qu.entity.QuRepo;
import com.zdww.agro.exam.modules.qu.service.QuRepoService;
import com.zdww.agro.exam.modules.repo.dto.RepoDTO;
import com.zdww.agro.exam.modules.repo.dto.response.RepoRespDTO;
import com.zdww.agro.exam.modules.repo.entity.Repo;
import com.zdww.agro.exam.modules.repo.mapper.RepoMapper;
import com.zdww.agro.exam.modules.repo.service.RepoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* <p>
* 语言设置 服务实现类
* </p>
*
* @author ww
* @since 2020-05-25 13:23
*/
@Service
public class RepoServiceImpl extends ServiceImpl<RepoMapper, Repo> implements RepoService {

    @Autowired
    private QuRepoService quRepoService;
    @Override
    public IPage<RepoRespDTO> paging(PagingReqDTO<RepoDTO> reqDTO) {

        //创建分页对象
        Page page = new Page(reqDTO.getCurrent(), reqDTO.getSize());
        page.addOrder(OrderItem.desc("create_time"));
        return baseMapper.paging(page, reqDTO.getParams());
     }

    @Override
    public void save(RepoDTO reqDTO) {

        //复制参数
        Repo entity = new Repo();
        BeanMapper.copy(reqDTO, entity);
        this.saveOrUpdate(entity);
    }

    @Override
    public List<String> check() {
        return baseMapper.check();
    }

    @Override
    public void refreshStat(String repoId) {
        baseMapper.refreshStat(repoId);
    }


    @Override
    public String findByName(String name) {
        QueryWrapper<Repo> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(Repo::getTitle, name);
        Repo repo = this.getOne(wrapper);

        if(repo!=null){
            return repo.getId();
        }

        return null;
    }

    @Override
    @Transactional
    public Boolean deleteByRepoIds(List<String> repoIds) {
        this.removeByIds(repoIds);
        QueryWrapper<QuRepo> wrapper = new QueryWrapper<>();
        wrapper.lambda()
                .in(QuRepo::getRepoId, repoIds);
        return quRepoService.remove(wrapper);
    }
}
