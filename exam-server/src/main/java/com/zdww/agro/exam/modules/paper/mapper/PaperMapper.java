package com.zdww.agro.exam.modules.paper.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.exam.modules.paper.dto.PaperDTO;
import com.zdww.agro.exam.modules.paper.dto.request.PaperListReqDTO;
import com.zdww.agro.exam.modules.paper.dto.response.PaperListRespDTO;
import com.zdww.agro.exam.modules.paper.entity.Paper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* <p>
* 试卷Mapper
* </p>
*
* @author ww
* @since 2020-05-25 16:33
*/
public interface PaperMapper extends BaseMapper<Paper> {

    /**
     * 查找试卷分页
     * @param page
     * @param query
     * @return
     */
    IPage<PaperListRespDTO> paging(Page page, @Param("query") PaperListReqDTO query);


//    /**
//     * 试卷列表响应类
//     * @param query
//     * @return
//     */
//    List<PaperListRespDTO> list(@Param("query") PaperDTO query);

    Integer updateUserSwitchNum(@Param("paperId") String paperId);

    /**
     * 根据paperId查询examId
     * @param paperId
     * @return
     */
    String queryExamIdByPaperId(@Param("paperId") String paperId);

}
