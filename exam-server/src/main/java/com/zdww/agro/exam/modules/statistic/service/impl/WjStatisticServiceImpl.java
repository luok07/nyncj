package com.zdww.agro.exam.modules.statistic.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.statistic.dto.ExamStatisticDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjStatisticDTO;
import com.zdww.agro.exam.modules.statistic.mapper.WjStatisticMapper;
import com.zdww.agro.exam.modules.statistic.service.WjStatisticService;
import com.zdww.agro.exam.wjmodules.exam.entity.Exam;
import org.springframework.stereotype.Service;

/**
* <p>
* 语言设置 服务实现类
* </p>
*
* @author ww
* @since 2020-04-17 09:12
*/
@Service
public class WjStatisticServiceImpl extends ServiceImpl<WjStatisticMapper, Exam> implements WjStatisticService {


    @Override
    public IPage<WjStatisticDTO> wjStatisticPaging(PagingReqDTO<WjStatisticDTO> reqDTO) {
        //创建分页对象
        Page page = new Page(reqDTO.getCurrent(), reqDTO.getSize());

        //转换结果
        IPage<WjStatisticDTO> pageData = baseMapper.wjStatisticPaging(page, reqDTO.getParams());
        return pageData;
    }
}
