package com.zdww.agro.exam.modules.repo.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.repo.dto.RepoDTO;
import com.zdww.agro.exam.modules.repo.dto.response.RepoRespDTO;
import com.zdww.agro.exam.modules.repo.entity.Repo;

import java.util.List;

/**
* <p>
* 题库业务类
* </p>
*
* @author ww
* @since 2020-05-25 13:23
*/
public interface RepoService extends IService<Repo> {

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
     * 重复性校验
     */
    List<String> check();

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
