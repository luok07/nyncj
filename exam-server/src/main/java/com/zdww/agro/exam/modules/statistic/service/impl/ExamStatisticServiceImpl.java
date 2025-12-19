package com.zdww.agro.exam.modules.statistic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.exam.entity.Exam;
import com.zdww.agro.exam.modules.statistic.dto.ExamStatisticDTO;
import com.zdww.agro.exam.modules.statistic.dto.UserExamDetailDTO;
import com.zdww.agro.exam.modules.statistic.mapper.ExamStatisticMapper;
import com.zdww.agro.exam.modules.statistic.service.ExamStatisticService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* <p>
* 语言设置 服务实现类
* </p>
*
* @author ww
* @since 2020-04-17 09:12
*/
@Service
public class ExamStatisticServiceImpl extends ServiceImpl<ExamStatisticMapper, Exam> implements ExamStatisticService {


    @Override
    public IPage<ExamStatisticDTO> examStatisticPaging(PagingReqDTO<ExamStatisticDTO> reqDTO) {
        //创建分页对象
        Page page = new Page(reqDTO.getCurrent(), reqDTO.getSize());

        //转换结果
        IPage<ExamStatisticDTO> pageData = baseMapper.examStatisticPaging(page, reqDTO.getParams());
        return pageData;
    }

    @Override
    public List<UserExamDetailDTO> findAll() {
        return baseMapper.findAll();
    }

    @Override
    public List<UserExamDetailDTO> findByExamId(String examId) {
        return baseMapper.findByExamId(examId);
    }
}
