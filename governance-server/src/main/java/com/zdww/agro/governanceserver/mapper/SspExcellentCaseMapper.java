package com.zdww.agro.governanceserver.mapper;

import com.zdww.agro.governanceserver.entity.SspExcellentCase;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author songhaozhao
 * @since 2023-02-13
 */
@Mapper
public interface SspExcellentCaseMapper extends BaseMapper<SspExcellentCase> {

    Integer getMaxOrderNum();

    SspExcellentCase getUpOne(@Param("orderNum") Integer orderNum,@Param("checkState") String checkState,@Param("title") String title,@Param("problemType") String problemType);

    SspExcellentCase getDownOne(@Param("orderNum") Integer orderNum,@Param("checkState") String checkState,@Param("title") String title,@Param("problemType") String problemType);
}
