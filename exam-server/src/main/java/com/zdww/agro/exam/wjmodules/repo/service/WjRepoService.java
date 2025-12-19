package com.zdww.agro.exam.wjmodules.repo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.wjmodules.repo.dto.RepoDTO;
import com.zdww.agro.exam.wjmodules.repo.dto.response.RepoRespDTO;
import com.zdww.agro.exam.wjmodules.repo.entity.Repo;

import java.util.List;

/**
* <p>
* 题库业务类
* </p>
*
* @author lsp
* @since 2022-09-30 13:23
*/
public interface WjRepoService extends IService<Repo> {

    /**
    * 分页查询数据
    * @param reqDTO
    * @return
    */
    IPage<RepoRespDTO> paging(PagingReqDTO<RepoDTO> reqDTO);


    /**
     * 保存
     * @param reqDTO
     */
    void save(RepoDTO reqDTO);

    /**
     * 更新统计数量
     * @param repoId
     */
    void refreshStat(String repoId);


    /**
     * 根据名称查找题库
     * @param name
     * @return
     */
    String findByName(String name);

    Boolean deleteByRepoIds(List<String> repoIds);
}
