package com.zdww.agro.governanceserver.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.governanceserver.common.HandleStateEnum;
import com.zdww.agro.governanceserver.dto.HttpResult;
import com.zdww.agro.governanceserver.entity.SspExcellentCase;
import com.zdww.agro.governanceserver.entity.SspProblem;
import com.zdww.agro.governanceserver.qo.CaseCheckQO;
import com.zdww.agro.governanceserver.qo.CasePublishQO;
import com.zdww.agro.governanceserver.service.ISspExcellentCaseService;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author songhaozhao
 * @since 2023-02-13
 */
@RestController
@RequestMapping("/ssp-excellent-case")
public class SspExcellentCaseController {

    @Autowired
    private ISspExcellentCaseService sspExcellentCaseService;

    /**
     * 保存/发布/编辑 案例
     *
     * @param sspExcellentCase
     * @return
     */
    @PostMapping("/saveCase")
    @ApiOperation("保存/发布/编辑 案例")
    public HttpResult saveCase(@RequestBody SspExcellentCase sspExcellentCase) {
        String msg = sspExcellentCaseService.saveCase(sspExcellentCase);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("操作成功！");
        } else {
            return HttpResult.error(msg);
        }
    }

    @PostMapping("/publishCase")
    @ApiOperation("发布案例")
    public HttpResult publishCase(@RequestBody CasePublishQO casePublishQO) {
        String msg = sspExcellentCaseService.publishCase(casePublishQO);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("发布成功！");
        } else {
            return HttpResult.error(msg);
        }
    }

    @PostMapping("/checkCase")
    @ApiOperation("审核案例")
    public HttpResult checkCase(@RequestBody CaseCheckQO caseCheckQO) {
        String msg = sspExcellentCaseService.checkCase(caseCheckQO);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("操作成功！");
        } else {
            return HttpResult.error(msg);
        }
    }

    @GetMapping("/delCase")
    @ApiOperation("删除优秀案例")
    public HttpResult delCase(@ApiParam(name = "caseId", value = "案例ID") @RequestParam(value = "caseId") String caseId) {
        sspExcellentCaseService.lambdaUpdate().eq(SspExcellentCase::getId, caseId)
                .set(SspExcellentCase::getState, "0")
                .update();
        return HttpResult.ok("删除成功！");
    }

    @GetMapping("/upCase")
    @ApiOperation("案例上移")
    public HttpResult upCase(@ApiParam(name = "caseId", value = "案例ID") @RequestParam(value = "caseId") String caseId,
                             @ApiParam(name = "checkState", value = "审核状态 0未审核 1审核通过") @RequestParam(value = "checkState", required = false) String checkState,
                             @ApiParam(name = "title", value = "标题") @RequestParam(value = "title", required = false) String title,
                             @ApiParam(name = "problemType", value = "问题类型") @RequestParam(value = "problemType", required = false) String problemType) {
        String msg = sspExcellentCaseService.upCase(caseId, checkState, title, problemType);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("上移成功！");
        } else {
            return HttpResult.ok(msg);
        }
    }

    @GetMapping("/downCase")
    @ApiOperation("案例下移")
    public HttpResult downCase(@ApiParam(name = "caseId", value = "案例ID") @RequestParam(value = "caseId") String caseId,
                               @ApiParam(name = "checkState", value = "审核状态 0未审核 1审核通过") @RequestParam(value = "checkState", required = false) String checkState,
                               @ApiParam(name = "title", value = "标题") @RequestParam(value = "title", required = false) String title,
                               @ApiParam(name = "problemType", value = "问题类型") @RequestParam(value = "problemType", required = false) String problemType) {

        String msg = sspExcellentCaseService.downCase(caseId, checkState, title, problemType);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("下移成功！");
        } else {
            return HttpResult.ok(msg);
        }
    }

    @GetMapping("/xian/pageCase")
    @ApiOperation("县区案例列表")
    public HttpResult pageXianCase(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") Long pageNo,
                                   @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") Long pageSize,
                                   @ApiParam(name = "userKey", value = "用户Key") @RequestParam(value = "userKey") String userKey,
                                   @ApiParam(name = "publishState", value = "发布状态 0未发布 1已发布") @RequestParam(value = "publishState") String publishState,
                                   @ApiParam(name = "title", value = "标题") @RequestParam(value = "title", required = false) String title,
                                   @ApiParam(name = "problemType", value = "问题类型") @RequestParam(value = "problemType", required = false) String problemType) {
        Page<SspExcellentCase> sspExcellentCasePage = sspExcellentCaseService.pageXianCase(pageNo, pageSize, userKey, publishState, title, problemType);
        return HttpResult.ok(sspExcellentCasePage);
    }

    @GetMapping("/shi/pageCase")
    @ApiOperation("市局案例列表")
    public HttpResult pageShiCase(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") Long pageNo,
                                  @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") Long pageSize,
                                  @ApiParam(name = "checkState", value = "审核状态 0未审核 1审核通过 -1审核未通过") @RequestParam(value = "checkState") String checkState,
                                  @ApiParam(name = "title", value = "标题") @RequestParam(value = "title", required = false) String title,
                                  @ApiParam(name = "problemType", value = "问题类型") @RequestParam(value = "problemType", required = false) String problemType) {
        Page<SspExcellentCase> sspExcellentCasePage = sspExcellentCaseService.pageShiCase(pageNo, pageSize, checkState, title, problemType);
        return HttpResult.ok(sspExcellentCasePage);
    }


    @GetMapping("/showCase")
    @ApiOperation("首页案例列表")
    public HttpResult showCase(@ApiParam(name = "problemType", value = "问题类型") @RequestParam(value = "problemType", required = false) String problemType) {
        List<SspExcellentCase> list = sspExcellentCaseService.showCase(problemType);
        return HttpResult.ok(list);
    }

    @GetMapping("/caseDetail")
    @ApiOperation("首页案例列表")
    public HttpResult caseDetail(@ApiParam(name = "caseId", value = "案例ID") @RequestParam(value = "caseId") String caseId) {
        SspExcellentCase caseDetail = sspExcellentCaseService.caseDetail(caseId);
        return HttpResult.ok(caseDetail);
    }

}
