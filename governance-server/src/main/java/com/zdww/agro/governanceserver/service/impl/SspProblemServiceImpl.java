package com.zdww.agro.governanceserver.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;

import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ReUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.governanceserver.common.HandleStateEnum;
import com.zdww.agro.governanceserver.common.SourceEnum;
import com.zdww.agro.governanceserver.entity.*;
import com.zdww.agro.governanceserver.mapper.SspProblemMapper;
import com.zdww.agro.governanceserver.qo.ProblemCheckQO;
import com.zdww.agro.governanceserver.qo.ProblemItemQO;
import com.zdww.agro.governanceserver.qo.ProblemSubmitQO;
import com.zdww.agro.governanceserver.qo.ProblemUpdateQO;
import com.zdww.agro.governanceserver.service.*;
import com.zdww.agro.governanceserver.utils.AreaCodeHelper;
import com.zdww.agro.governanceserver.utils.UserManageUtil;
import com.zdww.agro.governanceserver.vo.CensusVO;
import com.zdww.agro.governanceserver.vo.CommonVo;
import com.zdww.agro.manager.client.SysAreaClient;
import com.zdww.agro.manager.dto.SysAreaEntity;
import com.zdww.agro.utils.UUIDTool;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import javax.servlet.http.HttpServletResponse;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class SspProblemServiceImpl extends ServiceImpl<SspProblemMapper, SspProblem> implements ISspProblemService {

    @Autowired
    private ISspHandleRecordService iSspHandleRecordService;
    @Autowired
    private ISspFileInfoService iSspFileInfoService;
    @Autowired
    private ISspProblemTypeService iSspProblemTypeService;
    @Autowired
    private SspProblemMapper sspProblemMapper;

    @Autowired
    private SysAreaClient areaClient;

    @Transactional
    @Override
    public String createProblem(SspProblem sspProblem) {

        String userKey = sspProblem.getUserKey();
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return "未获取到用户信息";
        }

        // 保存问题
        sspProblem.setId(UUIDTool.getUUID())
                .setCreateBy(userInfo.getUserAcctId())
                .setCreateTime(DateUtil.date())
                .setState(HandleStateEnum.INIT_PROBLEM.getValue())
                .setSource(StringUtils.isEmpty(userInfo.getAreaCode()) ? SourceEnum.Third.getValue() : AreaCodeHelper.getAreaCodeLevel(userInfo.getAreaCode()))
                .setStatus("1");
        this.save(sspProblem);
        // 绑定图片的业务ID
        iSspFileInfoService.lambdaUpdate()
                .in(SspFileInfo::getId, sspProblem.getFileIds().split(","))
                .set(SspFileInfo::getBizId, sspProblem.getId())
                .update();
        // 记录流程日志
        SspHandleRecord sspHandleRecord = new SspHandleRecord()
                .setCreateBy(userInfo.getUserAcctId())
                .setCreateTime(DateUtil.date())
                .setProblemId(sspProblem.getId())
                .setStatus("1")
                .setHandleType(HandleStateEnum.INIT_PROBLEM.getValue())
                .setId(UUIDTool.getUUID());
        iSspHandleRecordService.save(sspHandleRecord);
        return null;
    }

    @Override
    public Page<SspProblem> pageHandleProblem(Long pageNo, Long pageSize, String userKey, String handleState, String areaCode) {

        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return null;
        }
        // 获取分页信息
        Page<SspProblem> page;
        if ("0".equals(handleState)) {
            page = this.lambdaQuery()
                    .ne(SspProblem::getState, HandleStateEnum.NCJ_2_CHECKED.getValue())
                    .eq(SspProblem::getCreateBy, userInfo.getUserAcctId())
                    .likeRight(!StringUtils.isEmpty(areaCode), SspProblem::getVillageCode, AreaCodeHelper.subAreaCode(areaCode))
                    .orderByDesc(SspProblem::getCreateTime)
                    .page(new Page<>(pageNo, pageSize));
        } else {
            page = this.lambdaQuery()
                    .eq(SspProblem::getState, HandleStateEnum.NCJ_2_CHECKED.getValue())
                    .eq(SspProblem::getCreateBy, userInfo.getUserAcctId())
                    .likeRight(!StringUtils.isEmpty(areaCode), SspProblem::getVillageCode, AreaCodeHelper.subAreaCode(areaCode))
                    .orderByDesc(SspProblem::getCreateTime)
                    .page(new Page<>(pageNo, pageSize));
        }
        List<SspProblem> records = page.getRecords();
        List<SspProblemType> list = iSspProblemTypeService.list();
        Map<String, String> typeMap = list.stream().collect(Collectors.toMap(SspProblemType::getId, SspProblemType::getName, (v1, v2) -> v1));
        // 处理数据
        for (SspProblem record : records) {
            String state = record.getState();
            if ("5".equals(state)) {
                record.setStateName("整改完成");
            } else if ("0".equals(state)) {
                record.setStateName("审核中");
            } else if ("-1".equals(state)) {
                record.setStateName("审核未通过");
            } else {
                record.setStateName("处理中");
            }
            record.setTypeName(typeMap.get(record.getTypeId()));
        }
        return page;
    }

    @Override
    public String checkProblem(ProblemCheckQO problemCheckVO) {

        String userKey = problemCheckVO.getUserKey();
        // 获取当前用户
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return "参数错误，未获取到用户信息";
        }

        // 同一次审批，下个状态都是一致的，固只需要查一个数据的状态即可，若是问题审核下发则更新截至期限
        String[] problemIds = problemCheckVO.getProblemIds().split(",");
        List<SspProblem> list = sspProblemMapper.getByProblemIds(problemIds);
        SspProblem sspProblem = list.get(0);
        String state = sspProblem.getState();
        HandleStateEnum handleStateEnum;
        if ("1".equals(problemCheckVO.getCheckState())) {
            handleStateEnum = HandleStateEnum.nextChecked(state);
        } else {
            handleStateEnum = HandleStateEnum.nextNoChecked(state);
        }

        if (handleStateEnum == null) {
            return "随手拍流程状态异常！";
        }

        if ("1".equals(handleStateEnum.getValue())) {
            List<SspProblemType> sspProblemTypeList = iSspProblemTypeService.list();
            Map<String, Integer> map = sspProblemTypeList.stream().collect(Collectors.toMap(SspProblemType::getId, SspProblemType::getTimeLimit, (v1, v2) -> v1));
            list.forEach(problem -> {
                Integer limit = map.get(problem.getTypeId());
                DateTime dateTime = DateUtil.offsetDay(DateUtil.date(), limit);
                problem.setLimitTime(dateTime);
            });
        }


        DateTime now = DateUtil.date();
        List<SspHandleRecord> records = new ArrayList<>();
        list.forEach(problem -> {
            problem.setUpdateTime(now);
            problem.setUpdateBy(userInfo.getUserAcctId());
            problem.setState(handleStateEnum.getValue());
            problem.setNoPassReason(problemCheckVO.getNoPassReason());
            SspHandleRecord sspHandleRecord = new SspHandleRecord()
                    .setCreateBy(userInfo.getUserAcctId())
                    .setCreateTime(now)
                    .setProblemId(sspProblem.getId())
                    .setRectityId(sspProblem.getCurrentRectityId())
                    .setStatus("1")
                    .setHandleType(handleStateEnum.getValue())
                    .setId(UUIDTool.getUUID());
            records.add(sspHandleRecord);
        });
        // 修改主表数据状态
        this.updateBatchById(list);
        // 修改历史流程审批记录的状态 status = 0
        iSspHandleRecordService.lambdaUpdate()
                .in(SspHandleRecord::getProblemId, problemIds)
                .eq(SspHandleRecord::getStatus, "1")
                .set(SspHandleRecord::getStatus, "0")
                .update();
        // 增加流程审批记录
        iSspHandleRecordService.saveBatch(records);
        return "";
    }

    @Override
    public Page<SspProblem> pageCheckProblem(Long pageNo, Long pageSize, String userKey, String checkState, String areaCode) {
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return null;
        }
        if (StringUtils.isEmpty(userInfo.getAreaCode())) {
            return null;
        }
        String userAreaCode = userInfo.getAreaCode();
        String level = AreaCodeHelper.getAreaCodeLevel(userAreaCode);
        userAreaCode = StrUtil.fillAfter(userAreaCode, '0', 12);
        Page<SspProblem> page;
        // 获取分页信息
        if ("0".equals(checkState)) {
            page = this.lambdaQuery()
                    .likeRight(!StringUtils.isEmpty(areaCode), SspProblem::getVillageCode, AreaCodeHelper.subAreaCode(areaCode))
                    .eq("5".equals(level), SspProblem::getVillageCode, userAreaCode)
                    .eq("4".equals(level), SspProblem::getTownCode, userAreaCode)
                    .eq("3".equals(level), SspProblem::getCountyCode, userAreaCode)
                    .in("5".equals(level), SspProblem::getState, HandleStateEnum.NCJ_CHECKED.getValue(), HandleStateEnum.Z_NOCHECKED.getValue(), HandleStateEnum.X_NOCHECKED.getValue(), HandleStateEnum.NCJ_2_NOCHECKED.getValue())
                    .eq("4".equals(level), SspProblem::getState, HandleStateEnum.CZG.getValue())
                    .eq("3".equals(level), SspProblem::getState, HandleStateEnum.Z_CHECKED.getValue())
                    .eq("2".equals(level), SspProblem::getState, HandleStateEnum.INIT_PROBLEM.getValue())
                    .orderByDesc(SspProblem::getCreateTime)
                    .page(new Page<>(pageNo, pageSize));
            // 如果是村整改页 opFlag默认都是0
            if ("5".equals(level)) {
                for (SspProblem record : page.getRecords()) {
                    record.setOpFlag("0");
                }
            }

        } else {
            page = this.lambdaQuery()
                    .likeRight(!StringUtils.isEmpty(areaCode), SspProblem::getVillageCode, AreaCodeHelper.subAreaCode(areaCode))
                    .eq("5".equals(level), SspProblem::getVillageCode, userAreaCode)
                    .eq("4".equals(level), SspProblem::getTownCode, userAreaCode)
                    .eq("3".equals(level), SspProblem::getCountyCode, userAreaCode)
                    .gt("5".equals(level), SspProblem::getState, HandleStateEnum.NCJ_CHECKED.getValue())
                    .apply("4".equals(level), "REPLACE(state,'-','')>{0}", HandleStateEnum.CZG.getValue())
                    .apply("3".equals(level), "REPLACE(state,'-','')>{0}", HandleStateEnum.Z_CHECKED.getValue())
                    .apply("2".equals(level), "REPLACE(state,'-','')>{0}", HandleStateEnum.INIT_PROBLEM.getValue())
                    .orderByDesc(SspProblem::getCreateTime)
                    .page(new Page<>(pageNo, pageSize));
            // 设置stateName
            for (SspProblem record : page.getRecords()) {
                if ("234".contains(level)) {
                    record.setStateName(record.getState().startsWith("-") ? "不通过" : "通过");
                } else if ("5".equals(level)) {
                    record.setStateName("已处理");
                }
            }
        }
        List<SspProblem> records = page.getRecords();
        List<SspProblemType> list = iSspProblemTypeService.list();
        Map<String, String> typeMap = list.stream().collect(Collectors.toMap(SspProblemType::getId, SspProblemType::getName, (v1, v2) -> v1));
        // 处理数据
        for (SspProblem record : records) {
            record.setTypeName(typeMap.get(record.getTypeId()));
        }
        return page;

    }

    @Override
    public Page<SspProblem> pageCheck2Problem(Long pageNo, Long pageSize, String userKey, String state, String areaCode) {
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return null;
        }
        if (StringUtils.isEmpty(userInfo.getAreaCode())) {
            return null;
        }
        String userAreaCode = userInfo.getAreaCode();
        Page<SspProblem> page;
        if ("1".equals(state)) {
            page = this.lambdaQuery()
                    .likeRight(!StringUtils.isEmpty(areaCode), SspProblem::getVillageCode, AreaCodeHelper.subAreaCode(areaCode))
                    .likeRight(SspProblem::getVillageCode, AreaCodeHelper.subAreaCode(userAreaCode))
                    .in(SspProblem::getState, state, HandleStateEnum.Z_NOCHECKED.getValue(), HandleStateEnum.X_NOCHECKED.getValue(), HandleStateEnum.NCJ_2_NOCHECKED.getValue())
                    .orderByDesc(SspProblem::getCreateTime)
                    .page(new Page<>(pageNo, pageSize));
        } else {
            page = this.lambdaQuery()
                    .likeRight(!StringUtils.isEmpty(areaCode), SspProblem::getVillageCode, AreaCodeHelper.subAreaCode(areaCode))
                    .likeRight(SspProblem::getVillageCode, AreaCodeHelper.subAreaCode(userAreaCode))
                    .eq(SspProblem::getState, state)
                    .orderByDesc(SspProblem::getCreateTime)
                    .page(new Page<>(pageNo, pageSize));
        }
        List<SspProblem> records = page.getRecords();
        List<SspProblemType> list = iSspProblemTypeService.list();
        Map<String, String> typeMap = list.stream().collect(Collectors.toMap(SspProblemType::getId, SspProblemType::getName, (v1, v2) -> v1));
        // 处理数据
        for (SspProblem record : records) {
            record.setTypeName(typeMap.get(record.getTypeId()));
        }
        return page;
    }

    @Override
    @Transactional
    public String createProblems(ProblemSubmitQO problemSubmitQO) {

        SspProblem sspProblem = new SspProblem();
        BeanUtil.copyProperties(problemSubmitQO, sspProblem);
        for (ProblemItemQO problemItemQO : problemSubmitQO.getProblemList()) {
            sspProblem.setFileIds(problemItemQO.getFileIds());
            sspProblem.setTypeId(problemItemQO.getTypeId());
            sspProblem.setInfo(problemItemQO.getInfo());
            sspProblem.setAddress(problemItemQO.getAddress());
            String errorMsg = this.createProblem(sspProblem);
            if (errorMsg != null) {
                return errorMsg;
            }
        }
        return null;
    }


    @Override
    public SspProblem getProblem(String problemId) {
        SspProblem sspProblem = this.getById(problemId);
        List<SspFileInfo> list = iSspFileInfoService.listByBizId(sspProblem.getId());
        sspProblem.setFileList(list);
        SspProblemType sspProblemType = iSspProblemTypeService.getById(sspProblem.getTypeId());
        sspProblem.setTypeName(sspProblemType != null ? sspProblemType.getName() : "");
        return sspProblem;
    }

    @Override
    public List<CensusVO> census(String userKey, String areaCode, String quarter, String month, String problemType) {
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return null;
        }
        String newCode = org.apache.commons.lang3.StringUtils.isNotBlank(areaCode) ? areaCode : userInfo.getAreaCode();
//        List<SysAreaEntity> areaList = areaClient.getAreaInfoByParentCode(newCode);
        List<CensusVO> voList = new ArrayList<>();
        String areaCodeLevel = AreaCodeHelper.getAreaCodeLevel(newCode);

        // 获取检索的起止时间   默认统计本年度的问题 beginDate不能为空
        Date beginDate = DateUtil.beginOfYear(new Date()), endDate = null;
        if (NumberUtil.isNumber(month)) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.MONTH, Integer.valueOf(month) - 1);
            beginDate = DateUtil.beginOfMonth(calendar).getTime();
            endDate = DateUtil.endOfMonth(calendar).getTime();
        } else if (NumberUtil.isNumber(quarter)) {
            Calendar calendar = Calendar.getInstance();
            switch (quarter){
                case "1":
                    calendar.set(Calendar.MONTH, 0);
                    beginDate = DateUtil.beginOfMonth(calendar).getTime();
                    calendar.set(Calendar.MONTH, 2);
                    endDate = DateUtil.endOfMonth(calendar).getTime();
                    break;
                case "2":
                    calendar.set(Calendar.MONTH, 3);
                    beginDate = DateUtil.beginOfMonth(calendar).getTime();
                    calendar.set(Calendar.MONTH, 5);
                    endDate = DateUtil.endOfMonth(calendar).getTime();
                    break;
                case "3":
                    calendar.set(Calendar.MONTH, 6);
                    beginDate = DateUtil.beginOfMonth(calendar).getTime();
                    calendar.set(Calendar.MONTH, 8);
                    endDate = DateUtil.endOfMonth(calendar).getTime();
                    break;
                case "4":
                    calendar.set(Calendar.MONTH, 9);
                    beginDate = DateUtil.beginOfMonth(calendar).getTime();
                    calendar.set(Calendar.MONTH, 11);
                    endDate = DateUtil.endOfMonth(calendar).getTime();
                    break;
                default:
                    break;
            }
        }


        if ("5".equals(areaCodeLevel)) {
            String code = AreaCodeHelper.subAreaCode(newCode);
            CensusVO vo = sspProblemMapper.census(code, beginDate, endDate, problemType);
            voList.add(vo);
        } else {
            voList = sspProblemMapper.listCensus(newCode, areaCodeLevel, beginDate, endDate, problemType);
        }
        /*if (CollectionUtils.isEmpty(areaList)){
            String code = AreaCodeHelper.subAreaCode(newCode);
            CensusVO vo = sspProblemMapper.census(code);
            voList.add(vo);
        }else {
            for (SysAreaEntity sysAreaEntity : areaList) {
                String code = AreaCodeHelper.subAreaCode(sysAreaEntity.getAreaCode());
                CensusVO vo = sspProblemMapper.census(code);
                if (!ObjectUtils.isEmpty(vo)) {
                    vo.setVillageName(sysAreaEntity.getAreaName());
                    vo.setVillageCode(code);
                    voList.add(vo);
                }else if (ObjectUtils.isEmpty(vo)){
                    vo.setVillageName(sysAreaEntity.getAreaName());
                    vo.setVillageCode(sysAreaEntity.getAreaCode());
                    vo.setAllTotal("0");
                    vo.setDoTotal("0");
                    vo.setUndoTotal("0");
                    voList.add(vo);
                }
            }
        }*/
        return voList;
    }

    @Override
    public String updateProblem(ProblemUpdateQO qo) {

        boolean update = this.lambdaUpdate().eq(SspProblem::getId, qo.getId())
                .set(SspProblem::getTypeId, qo.getTypeId())
                .set(SspProblem::getInfo, qo.getInfo())
                .update();
        if (update){
            return null;
        } else {
            return "更新失败";
        }
    }

    @Override
    public List<CommonVo> censusByType(String userKey, String areaCode) {
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return null;
        }
        String code = org.apache.commons.lang3.StringUtils.isNotBlank(areaCode) ? AreaCodeHelper.subAreaCode(areaCode) : AreaCodeHelper.subAreaCode(userInfo.getAreaCode());
        Date beginDate = DateUtil.beginOfYear(new Date());
        List<CommonVo> list = sspProblemMapper.censusByType(code, beginDate);
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList<>();
        }
        return list;
    }

    @Override
    public List<CensusVO> censusByDay(String userKey, String areaCode) {
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return null;
        }
        String code = org.apache.commons.lang3.StringUtils.isNotBlank(areaCode) ? AreaCodeHelper.subAreaCode(areaCode) : AreaCodeHelper.subAreaCode(userInfo.getAreaCode());
        //查询当月第一天到当天的所有日期
        List<String> dateList = sspProblemMapper.selectDate();
        List<CensusVO> list = new ArrayList<>();
        for (String date : dateList) {
            CensusVO vo = sspProblemMapper.censusByDay(code, date);
            date = date.substring(5, 10);
            vo.setDate(date);
            list.add(vo);
        }
        if (CollectionUtils.isEmpty(list)) {
            return new ArrayList<>();
        }
        return list;
    }

    @Override
    public String export(String userKey, String areaCode, String quarter, String month, String problemType, HttpServletResponse response) {
        List<CensusVO> list = census(userKey, areaCode, quarter, month, problemType);

        try {
            //设置头居中
            WriteCellStyle headWriteCellStyle = new WriteCellStyle();
            headWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
            //设置内容居中
            WriteCellStyle contentWriteCellStyle = new WriteCellStyle();
            contentWriteCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);

            HorizontalCellStyleStrategy horizontalCellStyleStrategy = new HorizontalCellStyleStrategy(headWriteCellStyle, contentWriteCellStyle);

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("问题整改情况统计表", "UTF-8");
            response.setHeader("Content-disposition", "attachment;filename=" + fileName + ".xlsx");
            EasyExcel.write(response.getOutputStream(), CensusVO.class)
                    .autoCloseStream(Boolean.FALSE)
                    .registerWriteHandler(horizontalCellStyleStrategy)
                    .sheet("问题整改情况统计表")
                    .doWrite(list);

            return "导出成功！";
        } catch (Exception e) {
            response.reset();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            return "导出失败！";
        }
    }

}
