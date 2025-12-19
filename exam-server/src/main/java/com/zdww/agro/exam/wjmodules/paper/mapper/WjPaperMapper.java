package com.zdww.agro.exam.wjmodules.paper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.exam.wjmodules.paper.dto.PaperDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.request.PaperListReqDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.PaperListRespDTO;
import com.zdww.agro.exam.wjmodules.paper.entity.Paper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* <p>
* 试卷Mapper
* </p>
*
* @author lsp
* @since 2022-09-30 16:33
*/
public interface WjPaperMapper extends BaseMapper<Paper> {

    /**
     * 查找试卷分页
     * @param page
     * @param query
     * @return
     */
    IPage<PaperListRespDTO> paging(Page page, @Param("query") PaperListReqDTO query);


    /**
     * 试卷列表响应类
     * @param query
     * @return
     */
    List<PaperListRespDTO> list(@Param("query") PaperDTO query);

    List<Paper> queryPaperByExamId(@Param("examId") String examId);

}
