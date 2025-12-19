package com.zdww.agro.governanceserver.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.governanceserver.entity.SspExcellentCase;
import com.zdww.agro.governanceserver.entity.SspFileInfo;
import com.zdww.agro.governanceserver.entity.SspProblemType;
import com.zdww.agro.governanceserver.entity.UserInfo;
import com.zdww.agro.governanceserver.mapper.SspExcellentCaseMapper;
import com.zdww.agro.governanceserver.qo.CaseCheckQO;
import com.zdww.agro.governanceserver.qo.CasePublishQO;
import com.zdww.agro.governanceserver.service.ISspExcellentCaseService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zdww.agro.governanceserver.service.ISspFileInfoService;
import com.zdww.agro.governanceserver.service.ISspProblemTypeService;
import com.zdww.agro.governanceserver.utils.UserManageUtil;
import com.zdww.agro.utils.UUIDTool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author songhaozhao
 * @since 2023-02-13
 */
@Service
public class SspExcellentCaseServiceImpl extends ServiceImpl<SspExcellentCaseMapper, SspExcellentCase> implements ISspExcellentCaseService {

    @Autowired
    private SspExcellentCaseMapper sspExcellentCaseMapper;
    @Autowired
    private ISspFileInfoService sspFileInfoService;
    @Autowired
    private ISspProblemTypeService iSspProblemTypeService;

    @Override
    public String saveCase(SspExcellentCase sspExcellentCase) {
        String userKey = sspExcellentCase.getUserKey();
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return "未获取到用户信息";
        }
        if (StringUtils.isEmpty(sspExcellentCase.getId())) {
            // 获取最大排序加一
            Integer maxOrderNum = sspExcellentCaseMapper.getMaxOrderNum();
            int orderNum = (maxOrderNum == null ? 0 : maxOrderNum) + 1;
            sspExcellentCase
                    .setId(UUIDTool.getUUID())
                    .setOrderNum(orderNum)
                    .setCreateTime(new Date())
                    .setCreateBy(userInfo.getUserAcctId())
                    .setState("1").setCheckState("0");
            this.save(sspExcellentCase);
        } else {
            SspExcellentCase aCase = this.getById(sspExcellentCase.getId());
            aCase.setUpdateTime(new Date()).setUpdateBy(userInfo.getUserAcctId())
                    .setPublishState(sspExcellentCase.getPublishState())
                    .setTitle(sspExcellentCase.getTitle())
                    .setContent(sspExcellentCase.getContent())
                    .setCheckState("0");
            this.updateById(
                    aCase
            );
        }
        return null;
    }

    @Override
    public String publishCase(CasePublishQO casePublishQO) {
        String userKey = casePublishQO.getUserKey();
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return "未获取到用户信息";
        }
        SspExcellentCase excellentCase = this.getById(casePublishQO.getCaseId());
        excellentCase.setPublishState("1");
        excellentCase.setUpdateBy(userInfo.getUserAcctId()).setUpdateTime(new Date());
        this.updateById(excellentCase);
        return null;
    }

    @Override
    public String checkCase(CaseCheckQO caseCheckQO) {
        String userKey = caseCheckQO.getUserKey();
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return "未获取到用户信息";
        }
        SspExcellentCase excellentCase = this.getById(caseCheckQO.getCaseId());

        excellentCase
                .setCheckBy(userInfo.getUserAcctId())
                .setCheckTime(new Date())
                .setCheckRemark(caseCheckQO.getCheckRemark())
                .setCheckState(caseCheckQO.getCheckState());
        this.updateById(excellentCase);
        return null;
    }

    @Override
    public Page<SspExcellentCase> pageXianCase(Long pageNo, Long pageSize, String userKey, String publishState, String title, String problemType) {
        // 获取用户信息
        UserInfo userInfo = UserManageUtil.getUser(userKey);
        if (userInfo == null) {
            return new Page<>();
        }
        Page<SspExcellentCase> page = this.lambdaQuery()
                .eq(SspExcellentCase::getCreateBy, userKey)
                .like(!StringUtils.isEmpty(title), SspExcellentCase::getTitle, title)
                .eq(SspExcellentCase::getState, "1")
                .eq(!StringUtils.isEmpty(publishState), SspExcellentCase::getPublishState, publishState)
                .eq(!StringUtils.isEmpty(problemType), SspExcellentCase::getProblemType, problemType)
                .orderByDesc(SspExcellentCase::getCreateTime)
                .page(new Page<>(pageNo, pageSize));
        List<SspExcellentCase> records = page.getRecords();

        QueryWrapper wrapper = new QueryWrapper();
        wrapper.eq("status", 1);
        List<SspProblemType> list = iSspProblemTypeService.list(wrapper);
        Map<String, String> map = list.stream().collect(Collectors.toMap(SspProblemType::getId, SspProblemType::getName, (v1, v2) -> v1));
        /* 列表不传递内容 */
        for (SspExcellentCase record : records) {
            record.setContent("");
            record.setProblemType(map.get(record.getProblemType()));
        }
        return page;
    }

    @Override
    public Page<SspExcellentCase> pageShiCase(Long pageNo, Long pageSize, String checkState, String title, String problemType) {
        Page<SspExcellentCase> page = this.lambdaQuery()
                .like(!StringUtils.isEmpty(title), SspExcellentCase::getTitle, title)
                .eq(SspExcellentCase::getPublishState, "1")
                .eq(SspExcellentCase::getState, "1")
                .eq(!StringUtils.isEmpty(checkState), SspExcellentCase::getCheckState, checkState)
                .ne(StringUtils.isEmpty(checkState), SspExcellentCase::getCheckState, "-1")
                .eq(!StringUtils.isEmpty(problemType), SspExcellentCase::getProblemType, problemType)
                .orderByDesc(SspExcellentCase::getOrderNum)
                .page(new Page<>(pageNo, pageSize));

        /* 补全数据 */
        List<SspExcellentCase> records = page.getRecords();
        if (records != null && !records.isEmpty()) {
            Set<String> userKeys = records.stream().map(record -> record.getCreateBy()).collect(Collectors.toSet());
            Map<String, UserInfo> map = new HashMap<>();
            for (String key : userKeys) {
                UserInfo user = UserManageUtil.getUser(key);
                map.put(key, user);
            }
            QueryWrapper wrapper = new QueryWrapper();
            wrapper.eq("status", 1);
            List<SspProblemType> list = iSspProblemTypeService.list(wrapper);
            Map<String, String> map2 = list.stream().collect(Collectors.toMap(SspProblemType::getId, SspProblemType::getName, (v1, v2) -> v1));

            for (SspExcellentCase record : records) {
                UserInfo userInfo = map.get(record.getCreateBy());
                record.setPublishUserName(userInfo.getUserName())
                        .setAreaName(userInfo.getAreaName());
                record.setContent("");
                record.setProblemType(map2.get(record.getProblemType()));
            }
        }

        return page;
    }

    @Override
    public String upCase(String caseId, String checkState, String title, String problemType) {
        SspExcellentCase aCase = this.getById(caseId);
        Integer orderNum = aCase.getOrderNum();
        // 获取相邻的上面一个数据
        SspExcellentCase bCase = sspExcellentCaseMapper.getUpOne(orderNum, checkState, title, problemType);
        if (bCase == null) {
            return "已置顶！";
        }
        aCase.setOrderNum(bCase.getOrderNum());
        bCase.setOrderNum(orderNum);
        this.updateById(aCase);
        this.updateById(bCase);
        return null;
    }

    @Override
    public String downCase(String caseId, String checkState, String title, String problemType) {
        SspExcellentCase aCase = this.getById(caseId);
        Integer orderNum = aCase.getOrderNum();
        // 获取相邻的上面一个数据
        SspExcellentCase bCase = sspExcellentCaseMapper.getDownOne(orderNum, checkState, title, problemType);
        if (bCase == null) {
            return "已托底！";
        }
        aCase.setOrderNum(bCase.getOrderNum());
        bCase.setOrderNum(orderNum);
        this.updateById(aCase);
        this.updateById(bCase);
        return null;
    }

    @Override
    public List<SspExcellentCase> showCase(String problemType) {
        List<SspExcellentCase> list = this.lambdaQuery()
                .eq(SspExcellentCase::getState, "1")
                .eq(SspExcellentCase::getPublishState, "1")
                .eq(SspExcellentCase::getCheckState, "1")
                .eq(SspExcellentCase::getProblemType, problemType)
                .orderByDesc(SspExcellentCase::getOrderNum)
                .last("limit 10")
                .list();

        // 获取imageUrl
        for (SspExcellentCase sspExcellentCase : list) {
            String imageId = sspExcellentCase.getImageId();
            SspFileInfo fileInfo = sspFileInfoService.getById(imageId);
            sspExcellentCase.setImageUrl(fileInfo.getFileUrl());
            // 列表不展示内容
            sspExcellentCase.setContent("");
        }
        return list;
    }

    @Override
    public SspExcellentCase caseDetail(String caseId) {

        SspExcellentCase sspExcellentCase = this.getById(caseId);
        if (sspExcellentCase == null) return sspExcellentCase;
        String imageId = sspExcellentCase.getImageId();
        SspFileInfo fileInfo = sspFileInfoService.getById(imageId);
        sspExcellentCase.setImageUrl(fileInfo.getFileUrl());
        UserInfo user = UserManageUtil.getUser(sspExcellentCase.getCreateBy());
        sspExcellentCase.setAreaName(user.getAreaName());
        sspExcellentCase.setCreateBy(user.getUserName());
        return sspExcellentCase;
    }


}
