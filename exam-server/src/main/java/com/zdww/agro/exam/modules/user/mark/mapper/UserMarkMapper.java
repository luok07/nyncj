package com.zdww.agro.exam.modules.user.mark.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.exam.modules.paper.entity.Paper;
import com.zdww.agro.exam.modules.user.mark.dto.request.UserMarkReqDTO;
import com.zdww.agro.exam.modules.user.mark.dto.response.UserMarkRespDTO;
import com.zdww.agro.exam.modules.user.mark.entity.UserMark;
import org.apache.ibatis.annotations.Param;

/**
* <p>
* 考试记录Mapper
* </p>
*
* @author lkw
* @since 2023-04-21 11:00
*/
public interface UserMarkMapper extends BaseMapper<UserMark> {

    /**
     * 我的考试分页
     * @param page
     * @param query
     * @return
     */
    IPage<UserMarkRespDTO> paging(Page page, @Param("query") UserMarkReqDTO query);

    /**
     * 我的考试分页
     * @param page
     * @param query
     * @return
     */
    IPage<Paper> markList(Page page, @Param("query") Paper query);

}
