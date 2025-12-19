package com.zdww.agro.exam.modules.user.exam.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.user.UserUtils;
import com.zdww.agro.exam.modules.user.exam.dto.request.UserExamReqDTO;
import com.zdww.agro.exam.modules.user.exam.dto.response.UserExamRespDTO;
import com.zdww.agro.exam.modules.user.exam.entity.UserExam;
import com.zdww.agro.exam.modules.user.exam.mapper.UserExamMapper;
import com.zdww.agro.exam.modules.user.exam.service.UserExamService;
import com.zdww.agro.manager.client.SysAccountClient;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
* <p>
* 考试记录业务实现类
* </p>
*
* @author ww
* @since 2020-09-21 15:13
*/
@Service
public class UserExamServiceImpl extends ServiceImpl<UserExamMapper, UserExam> implements UserExamService {

    @Resource
    private SysAccountClient sysAccountClient;
    @Override
    public IPage<UserExamRespDTO> paging(PagingReqDTO<UserExamReqDTO> reqDTO) {

        //转换结果
        IPage<UserExamRespDTO> pageData = baseMapper.paging(reqDTO.toPage(), reqDTO.getParams());
        List<UserExamRespDTO> records = pageData.getRecords();
        if(records != null && !records.isEmpty()) {
            List<String> collect = records.stream().map(UserExamRespDTO::getUserId).collect(Collectors.toList());
            List<Map<String, String>> userNamesList = sysAccountClient.getUserNamesByUserIds(collect);
            if(userNamesList != null && !userNamesList.isEmpty()) {
                for (UserExamRespDTO record : records) {
                    String userId = record.getUserId();
                    for (Map<String, String> map : userNamesList) {
                        if(userId.equals(map.get("userAcctId"))){
                            record.setRealName(map.get("userName"));
                        }
                    }
                }
            }
        }
        pageData.setRecords(records);
        return pageData;
     }

    @Override
    public IPage<UserExamRespDTO> myPaging(PagingReqDTO<UserExamReqDTO> reqDTO) {

        UserExamReqDTO params = reqDTO.getParams();


        if(params==null){
            params = new UserExamReqDTO();
        }

        params.setUserId(UserUtils.getUserId());

        Page page = reqDTO.toPage();
        page.addOrder(OrderItem.desc("create_time"));
        //转换结果
        IPage<UserExamRespDTO> pageData = baseMapper.paging(page, params);
        return pageData;
    }

    @Override
    public void joinResult(String userId, String examId, Integer score, boolean passed) {

        //查询条件
        QueryWrapper<UserExam> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(UserExam::getUserId, userId)
                .eq(UserExam::getExamId, examId);

        UserExam record = this.getOne(wrapper, false);
        if(record == null){
            record = new UserExam();
            record.setCreateTime(new Date());
            record.setUpdateTime(new Date());
            record.setUserId(userId);
            record.setExamId(examId);
            record.setMaxScore(score);
            record.setPassed(passed);
            this.save(record);
            return;
        }

        // 修复低分数不加入统计问题
        record.setTryCount(record.getTryCount()+1);
        record.setUpdateTime(new Date());

        if(record.getMaxScore() < score){
            record.setMaxScore(score);
            record.setPassed(passed);
        }

        this.updateById(record);


    }
}
