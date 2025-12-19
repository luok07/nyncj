package com.zdww.agro.governanceserver.service.impl;

import cn.hutool.core.date.DateUtil;
import com.zdww.agro.governanceserver.common.HandleStateEnum;
import com.zdww.agro.governanceserver.entity.*;
import com.zdww.agro.governanceserver.mapper.SspRectityMapper;
import com.zdww.agro.governanceserver.qo.ProblemRectQO;
import com.zdww.agro.governanceserver.service.ISspFileInfoService;
import com.zdww.agro.governanceserver.service.ISspHandleRecordService;
import com.zdww.agro.governanceserver.service.ISspProblemService;
import com.zdww.agro.governanceserver.service.ISspRectityService;
import com.zdww.agro.governanceserver.utils.UserManageUtil;
import com.zdww.agro.utils.UUIDTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.List;


@Service
public class SspRectityServiceImpl extends ServiceImpl<SspRectityMapper, SspRectity> implements ISspRectityService {

    @Resource
    private ISspProblemService iSspProblemService;
    @Resource
    private ISspHandleRecordService iSspHandleRecordService;
    @Resource
    private ISspFileInfoService iSspFileInfoService;

    @Override
    public String rectProblem(ProblemRectQO problemRectQO) {

        String userKey = problemRectQO.getUserKey();
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return "未获取到用户信息";
        }

        SspProblem sspProblem = iSspProblemService.getById(problemRectQO.getProblemId());

        sspProblem.setState(HandleStateEnum.CZG.getValue())
                .setOpFlag(problemRectQO.getOpFlag())
                .setUpdateBy(userInfo.getUserAcctId())
                .setUpdateTime(DateUtil.date());
        SspRectity sspRectity = new SspRectity().setProblemId(sspProblem.getId())
                .setId(UUIDTool.getUUID())
                .setMeasure(problemRectQO.getMeasure())
                .setStatus("1")
                .setCurrentState("1")
                .setCreateBy(userInfo.getUserAcctId())
                .setCreateTime(DateUtil.date());
        // 新增最新的整改信息
        this.lambdaUpdate()
                .eq(SspRectity::getProblemId, problemRectQO.getProblemId())
                .eq(SspRectity::getCurrentState, "1")
                .set(SspRectity::getCurrentState,"0")
                .update();
        this.save(sspRectity);
        // 绑定图片的业务ID
        if (!StringUtils.isEmpty(problemRectQO.getFileIds())){
            iSspFileInfoService.lambdaUpdate()
                    .in(SspFileInfo::getId, problemRectQO.getFileIds().split(","))
                    .set(SspFileInfo::getBizId, sspRectity.getId())
                    .update();
        }
        // 更新问题的状态
        iSspProblemService.updateById(sspProblem);
        // 修改历史流程审批记录的状态 status = 0
        iSspHandleRecordService.lambdaUpdate()
                .eq(SspHandleRecord::getProblemId, problemRectQO.getProblemId())
                .eq(SspHandleRecord::getStatus, "1")
                .set(SspHandleRecord::getStatus, "0")
                .update();
        // 增加流程审批记录
        SspHandleRecord sspHandleRecord = new SspHandleRecord()
                .setCreateBy(userInfo.getUserAcctId())
                .setCreateTime(DateUtil.date())
                .setProblemId(sspProblem.getId())
                .setRectityId(sspRectity.getId())
                .setStatus("1")
                .setHandleType(HandleStateEnum.CZG.getValue())
                .setId(UUIDTool.getUUID());
        iSspHandleRecordService.save(sspHandleRecord);
        return null;
    }

    @Override
    public String cityRectProblem(ProblemRectQO problemRectQO) {
        String userKey = problemRectQO.getUserKey();
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return "未获取到用户信息";
        }

        SspProblem sspProblem = iSspProblemService.getById(problemRectQO.getProblemId());

        sspProblem.setState(HandleStateEnum.NCJ_2_CHECKED.getValue())
                .setOpFlag(problemRectQO.getOpFlag())
                .setUpdateBy(userInfo.getUserAcctId())
                .setUpdateTime(DateUtil.date());
        SspRectity sspRectity = new SspRectity().setProblemId(sspProblem.getId())
                .setId(UUIDTool.getUUID())
                .setMeasure(problemRectQO.getMeasure())
                .setStatus("1")
                .setCurrentState("1")
                .setCreateBy(userInfo.getUserAcctId())
                .setCreateTime(DateUtil.date());
        // 新增最新的整改信息
        this.lambdaUpdate()
                .eq(SspRectity::getProblemId, problemRectQO.getProblemId())
                .eq(SspRectity::getCurrentState, "1")
                .set(SspRectity::getCurrentState,"0")
                .update();
        this.save(sspRectity);
        // 绑定图片的业务ID
        if (!StringUtils.isEmpty(problemRectQO.getFileIds())){
            iSspFileInfoService.lambdaUpdate()
                    .in(SspFileInfo::getId, problemRectQO.getFileIds().split(","))
                    .set(SspFileInfo::getBizId, sspRectity.getId())
                    .update();
        }
        // 更新问题的状态
        iSspProblemService.updateById(sspProblem);
        // 修改历史流程审批记录的状态 status = 0
        iSspHandleRecordService.lambdaUpdate()
                .eq(SspHandleRecord::getProblemId, problemRectQO.getProblemId())
                .eq(SspHandleRecord::getStatus, "1")
                .set(SspHandleRecord::getStatus, "0")
                .update();
        // 增加流程审批记录
        SspHandleRecord sspHandleRecord = new SspHandleRecord()
                .setCreateBy(userInfo.getUserAcctId())
                .setCreateTime(DateUtil.date())
                .setProblemId(sspProblem.getId())
                .setRectityId(sspRectity.getId())
                .setStatus("1")
                .setHandleType(HandleStateEnum.NCJ_2_CHECKED.getValue())
                .setId(UUIDTool.getUUID());
        iSspHandleRecordService.save(sspHandleRecord);
        return null;
    }

    @Override
    public SspRectity getCurrentRectity(String problemId) {
        SspRectity one = this.lambdaQuery().eq(SspRectity::getProblemId, problemId)
                .eq(SspRectity::getCurrentState, "1")
                .one();
        if (one == null) return null;
        List<SspFileInfo> sspFileInfos = iSspFileInfoService.listByBizId(one.getId());
        one.setFileList(sspFileInfos);
        return one;
    }
}
