package com.zdww.agro.exam.wjmodules.qu.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.exam.wjmodules.qu.dto.QuDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.QuListResultDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.export.QuExportDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.request.QuQueryReqDTO;
import com.zdww.agro.exam.wjmodules.qu.entity.Qu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* <p>
* 问题题目Mapper
* </p>
*
* @author lsp
* @since 2022-09-30 13:23
*/
public interface WjQuMapper extends BaseMapper<Qu> {



    /**
     * 随机抽取题库的数据
     * @param repoId
     * @param quType
     * @param level
     * @param excludes 要排除的ID列表
     * @param size
     * @return
     */
    List<Qu> listByRandom(@Param("repoId") String repoId,
                          @Param("quType") Integer quType,
                          @Param("level") Integer level,
                          @Param("excludes") List<String> excludes,
                          @Param("size") Integer size);

    /**
     * 查找导出列表
     * @param query
     * @return
     */
    List<QuExportDTO> listForExport(@Param("query") QuQueryReqDTO query);

    /**
     * 分页查找
     * @param page
     * @param query
     * @return
     */
    IPage<QuDTO> paging(Page page, @Param("query") QuQueryReqDTO query);

    IPage<QuListResultDTO> pagingNew(Page page, @Param("query") QuQueryReqDTO query);
}
