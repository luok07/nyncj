package com.zdww.agro.exam.modules.statistic.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.modules.statistic.dto.WjDetailDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjQuAnswerDTO;
import com.zdww.agro.exam.modules.statistic.mapper.WjStatisticDetailMapper;
import com.zdww.agro.exam.modules.statistic.service.WjStatisticDetailService;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
* <p>
* 语言设置 服务实现类
* </p>
*
* @author ww
* @since 2020-04-17 09:12
*/
@Service
public class WjStatisticDetailServiceImpl extends ServiceImpl<WjStatisticDetailMapper, WjQuAnswerDTO> implements WjStatisticDetailService {





    @Override
    public List<WjDetailDTO> getWjStatisticDetail(String examId) {
        List<WjDetailDTO> quList = baseMapper.findQuByExamId(examId);
        List<WjQuAnswerDTO> answerList = baseMapper.getWjStatisticDetail(examId);
        for(WjDetailDTO wjDetailDTO : quList){
            List<WjQuAnswerDTO> quAnswerDTOList = new ArrayList<>();
            for(WjQuAnswerDTO wjQuAnswerDTO : answerList){
                if(wjDetailDTO.getQuId().equals(wjQuAnswerDTO.getQuId())){
                    quAnswerDTOList.add(wjQuAnswerDTO);
                }
            }
            wjDetailDTO.setAnswerDTOList(quAnswerDTOList);
        }
        return quList;
    }

    @Override
    public List<Object> tjStatisticYh() throws ParseException {
        List<Object> List = new ArrayList<>();
        int[] arr0 = new int[7];
        int[] arr1 = new int[7];
        Date date = new Date();
        Date tmDate;
        Calendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String day = null;
        int j = 0;
        for (int i = 6; i >= 0; i--) {
            calendar.setTime(date);
            calendar.add(Calendar.DATE,-i);
            tmDate = calendar.getTime();
            day = format.format(tmDate);
            arr0[j] = baseMapper.tjStatisticYh0(day);
            arr1[j] = baseMapper.tjStatisticYh1(day);
            j++;
        }
        List.add(arr0);
        List.add(arr1);
        return List;
    }

    @Override
    public List<Object> tjStatisticKs() {
        List<Object> List = new ArrayList<>();
        int[] arr0 = new int[7];
        int[] arr1 = new int[7];
        Date date = new Date();
        Date tmDate;
        Calendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String day = null;
        int j = 0;
        for (int i = 6; i >= 0; i--) {
            calendar.setTime(date);
            calendar.add(Calendar.DATE,-i);
            tmDate = calendar.getTime();
            day = format.format(tmDate);
            arr0[j] = baseMapper.tjStatisticKs0(day);
            arr1[j] = baseMapper.tjStatisticKs1(day);
            j++;
        }
        List.add(arr0);
        List.add(arr1);
        return List;
    }

    @Override
    public List<Object> tjStatisticWj() {
        List<Object> List = new ArrayList<>();
        int[] arr0 = new int[7];
        int[] arr1 = new int[7];
        Date date = new Date();
        Date tmDate;
        Calendar calendar = new GregorianCalendar();
        calendar.setTime(date);
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String day = null;
        int j = 0;
        for (int i = 6; i >= 0; i--) {
            calendar.setTime(date);
            calendar.add(Calendar.DATE,-i);
            tmDate = calendar.getTime();
            day = format.format(tmDate);
            arr0[j] = baseMapper.tjStatisticWj0(day);
            arr1[j] = baseMapper.tjStatisticWj1(day);
            j++;
        }
        List.add(arr0);
        List.add(arr1);
        return List;
    }
}
