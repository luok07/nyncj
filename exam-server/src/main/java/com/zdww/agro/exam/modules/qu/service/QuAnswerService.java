package com.zdww.agro.exam.modules.qu.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.qu.dto.QuAnswerDTO;
import com.zdww.agro.exam.modules.qu.entity.QuAnswer;

import java.util.List;

/**
* <p>
* 候选答案业务类
* </p>
*
* @author ww
* @since 2020-05-25 13:23
*/
public interface QuAnswerService extends IService<QuAnswer> {

    /**
    * 分页查询数据
    * @param reqDTO
    * @return
    */
    IPage<QuAnswerDTO> paging(PagingReqDTO<QuAnswerDTO> reqDTO);

    /**
     * 根据题目ID查询答案并随机
     * @param quId
     * @return
     */
    List<QuAnswer> listAnswerByRandom(String quId, Integer quType);

    /**
     * 根据问题查找答案
     * @param quId
     * @return
     */
    List<QuAnswerDTO> listByQu(String quId);

    /**
     * 保存试题
     * @param quId
     * @param list
     */
    void saveAll(String quId, List<QuAnswerDTO> list);

    /**
     * 每个填空题的空数
     * @param quId
     * @return
     */
    Integer queryQuAnswerCount(String quId);

    /**
     * 根据examId查询填空题总空数
     * @param examId
     * @return
     */
    Integer queryBlankCountByExamId(String examId);

    /**
     * 根据repoId查询填空题总空数
     * @param repoId
     * @return
     */
    Integer queryBlankCountByRepoId(String repoId);

    Integer removeByQuIds(List<String> quIds);
}
