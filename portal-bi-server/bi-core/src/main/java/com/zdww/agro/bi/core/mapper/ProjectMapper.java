package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.bi.core.entity.ProjectInfo;
import com.zdww.agro.bi.core.vo.ProjectVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**
 * 项目信息数据操作接口
 *
 */
@Repository
@Mapper
public interface ProjectMapper extends BaseMapper<ProjectInfo> {
    /**
     * 分页条件查询项目
     *
     * @param name      项目名
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @param userId    创建人
     * @param status    状态
     * @return 项目
     */
    List<ProjectVO> list(@Param("name") String name,
                         @Param("startTime") LocalDateTime startTime, @Param("endTime") LocalDateTime endTime,
                         @Param("userId") String userId, @Param("status") Integer status);

  IPage<ProjectInfo> page(Page<?> page, @Param("name") String name,
                          @Param("startTime") Date startTime, @Param("endTime") Date endTime,
                          @Param("userId") String userId, @Param("status") Integer status);

  ProjectInfo getOne(@Param("userId") String userId, @Param("name") String name);
    /**
     * 查询数据集页面的项目列表
     *
     * @param name   项目或数据集名称
     * @param userId 用户
     * @param isFull 是否全部，还是个人
     * @return 项目
     */
    List<ProjectInfo> selectProjectByDataSet(@Param("name") String name, @Param("userId") String userId, @Param("isFull") Boolean isFull);
}
