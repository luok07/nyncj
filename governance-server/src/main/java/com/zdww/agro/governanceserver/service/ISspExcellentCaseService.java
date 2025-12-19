package com.zdww.agro.governanceserver.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.governanceserver.entity.SspExcellentCase;
import com.baomidou.mybatisplus.extension.service.IService;
import com.zdww.agro.governanceserver.qo.CaseCheckQO;
import com.zdww.agro.governanceserver.qo.CasePublishQO;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author songhaozhao
 * @since 2023-02-13
 */
public interface ISspExcellentCaseService extends IService<SspExcellentCase> {

    String saveCase(SspExcellentCase sspExcellentCase);

    String publishCase(CasePublishQO casePublishQO);

    String checkCase(CaseCheckQO caseCheckQO);

    Page<SspExcellentCase> pageXianCase(Long pageNo, Long pageSize, String userKey, String publishState, String title, String problemType);

    Page<SspExcellentCase> pageShiCase(Long pageNo, Long pageSize, String checkState, String title, String problemType);

    String upCase(String caseId,String checkState,String title,String problemType);

    String downCase(String caseId,String checkState,String title,String problemType);

    List<SspExcellentCase> showCase(String problemType);

    SspExcellentCase caseDetail(String caseId);
}
