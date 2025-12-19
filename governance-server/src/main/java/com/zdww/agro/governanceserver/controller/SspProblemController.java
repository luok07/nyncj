package com.zdww.agro.governanceserver.controller;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpResponse;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.governanceserver.common.HandleStateEnum;
import com.zdww.agro.governanceserver.dto.HttpResult;
import com.zdww.agro.governanceserver.entity.SspProblem;
import com.zdww.agro.governanceserver.entity.SspProblemType;
import com.zdww.agro.governanceserver.entity.SspRectity;
import com.zdww.agro.governanceserver.qo.ProblemCheckQO;
import com.zdww.agro.governanceserver.qo.ProblemSubmitQO;
import com.zdww.agro.governanceserver.qo.ProblemUpdateQO;
import com.zdww.agro.governanceserver.service.ISspProblemService;
import com.zdww.agro.governanceserver.service.ISspProblemTypeService;
import com.zdww.agro.governanceserver.service.ISspRectityService;
import com.zdww.agro.governanceserver.vo.CensusVO;
import com.zdww.agro.governanceserver.vo.CommonVo;
import com.zdww.agro.governanceserver.vo.DataVO;
import com.zdww.agro.governanceserver.vo.ProblemDetailVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.net.HttpRetryException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 随手拍问题表 前端控制器
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
@RestController
@RequestMapping("/sspProblem")
@Api(tags = "随手拍通用流程api")
public class SspProblemController {

    @Resource
    private ISspProblemService iSspProblemService;
    @Resource
    private ISspRectityService iSspRectityService;
    @Resource
    private ISspProblemTypeService iSspProblemTypeService;

    /**
     * 上传随手拍
     *
     * @param sspProblem
     * @return
     */
    @PostMapping("/createProblem")
    @ApiOperation("创建随手拍问题")
    public HttpResult createProblem(@RequestBody SspProblem sspProblem) {
        String msg = iSspProblemService.createProblem(sspProblem);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("创建随手拍问题完成！");
        } else {
            return HttpResult.error(msg);
        }
    }

    @PostMapping("/updateProblem")
    @ApiOperation("更新随手拍问题")
    public HttpResult updateProblem(@RequestBody ProblemUpdateQO qo) {
        String msg = iSspProblemService.updateProblem(qo);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("更新成功！");
        } else {
            return HttpResult.error(msg);
        }
    }

    @GetMapping("/delProblem")
    @ApiOperation("更新随手拍问题")
    public HttpResult delProblem(@ApiParam(name = "problemId", value = "问题ID") @RequestParam(value = "problemId") String problemId) {
        iSspProblemService.lambdaUpdate().eq(SspProblem::getId, problemId)
                .set(SspProblem::getState,HandleStateEnum.DEL.getValue())
                .update();
        return HttpResult.ok("删除成功！");
    }

    @PostMapping("/createProblems")
    @ApiOperation("批量创建随手拍问题")
    public HttpResult createProblems(@RequestBody ProblemSubmitQO problemSubmitQO) {
        String msg = iSspProblemService.createProblems(problemSubmitQO);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("创建随手拍问题完成！");
        } else {
            return HttpResult.error(msg);
        }
    }

    @GetMapping("/handle/pageProblem")
    @ApiOperation("查询当前用户上传的随手拍问题列表")
    public HttpResult pageHandleProblem(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") Long pageNo,
                                        @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") Long pageSize,
                                        @ApiParam(name = "userKey", value = "用户Key") @RequestParam(value = "userKey") String userKey,
                                        @ApiParam(name = "handleState", value = "处理状态 0未处理 1已处理") @RequestParam(value = "handleState") String handleState,
                                        @ApiParam(name = "areaCode", value = "区域编码") @RequestParam(value = "areaCode", required = false) String areaCode) {
        Page<SspProblem> sspProblemPage = iSspProblemService.pageHandleProblem(pageNo, pageSize, userKey, handleState, areaCode);
        return HttpResult.ok(sspProblemPage);
    }


    @PostMapping("/check")
    @ApiOperation("审核")
    public HttpResult checkProblem(@RequestBody ProblemCheckQO problemCheckVO) {
        String msg = iSspProblemService.checkProblem(problemCheckVO);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("操作成功");
        } else {
            return HttpResult.error(msg);
        }

    }


    @GetMapping("/check/pageProblem")
    @ApiOperation("查询当前用户的审核列表")
    public HttpResult pageCheckProblem(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") Long pageNo,
                                       @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") Long pageSize,
                                       @ApiParam(name = "userKey", value = "用户Key") @RequestParam(value = "userKey") String userKey,
                                       @ApiParam(name = "checkState", value = "处理状态 0未审核 1已审核") @RequestParam(value = "checkState") String checkState,
                                       @ApiParam(name = "areaCode", value = "区域编码") @RequestParam(value = "areaCode", required = false) String areaCode) {
        Page<SspProblem> sspProblemPage = iSspProblemService.pageCheckProblem(pageNo, pageSize, userKey, checkState, areaCode);
        if (pageNo>sspProblemPage.getPages()){
            sspProblemPage = iSspProblemService.pageCheckProblem(sspProblemPage.getPages(), pageSize, userKey, checkState, areaCode);
        }
        return HttpResult.ok(sspProblemPage);
    }


    @GetMapping("/check2/pageProblem")
    @ApiOperation("查询当前用户的整改复合列表")
    public HttpResult pageCheck2Problem(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") Long pageNo,
                                        @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") Long pageSize,
                                        @ApiParam(name = "userKey", value = "用户Key") @RequestParam(value = "userKey") String userKey,
                                        @ApiParam(name = "state", value = "处理状态 1村整改 2待镇审核 3待县审核 4待复核 5复核通过") @RequestParam(value = "state") String state,
                                        @ApiParam(name = "areaCode", value = "区域编码") @RequestParam(value = "areaCode", required = false) String areaCode) {
        Page<SspProblem> sspProblemPage = iSspProblemService.pageCheck2Problem(pageNo, pageSize, userKey, state, areaCode);
        return HttpResult.ok(sspProblemPage);
    }

    @GetMapping("/problem/detail")
    @ApiOperation("查询问题详情")
    public HttpResult getDetail(@ApiParam(name = "problemId", value = "问题ID") @RequestParam(value = "problemId") String problemId
    ) {
        ProblemDetailVO detailVO = new ProblemDetailVO();
        SspProblem sspProblem = iSspProblemService.getProblem(problemId);
        detailVO.setSspProblem(sspProblem);

        if (HandleStateEnum.NCJ_CHECKED.getValue().equals(sspProblem.getState())
                || HandleStateEnum.Z_NOCHECKED.getValue().equals(sspProblem.getState())
                || HandleStateEnum.X_NOCHECKED.getValue().equals(sspProblem.getState())
                || HandleStateEnum.NCJ_2_NOCHECKED.getValue().equals(sspProblem.getState())) {
            //  村整改时默认是否无法处理是  否,且不需要回显整改信息
            sspProblem.setOpFlag("0");
        } else {
            SspRectity sspRectity = iSspRectityService.getCurrentRectity(problemId);
            detailVO.setSspRectity(sspRectity);
        }

        // 审核下发时 展示当前下发预估的整改期限
        if (HandleStateEnum.INIT_PROBLEM.getValue().equals(sspProblem.getState())){
            List<SspProblemType> sspProblemTypeList = iSspProblemTypeService.list();
            Map<String, Integer> map = sspProblemTypeList.stream().collect(Collectors.toMap(SspProblemType::getId, SspProblemType::getTimeLimit, (v1, v2) -> v1));
            Integer limit = map.get(sspProblem.getTypeId());
            DateTime dateTime = DateUtil.offsetDay(DateUtil.date(), limit);
            sspProblem.setLimitTime(dateTime);
        }

        return HttpResult.ok(detailVO);
    }

    @GetMapping("/census")
    @ApiOperation("统计分析")
    public HttpResult<DataVO> census(@ApiParam(name = "userKey", value = "用户Key") @RequestParam(value = "userKey") String userKey,
                                     @ApiParam(name = "areaCode", value = "区域编码") @RequestParam(value = "areaCode", required = false) String areaCode,
                                     @ApiParam(name = "quarter", value = "季度") @RequestParam(value = "quarter", required = false) String quarter,
                                     @ApiParam(name = "month", value = "月份") @RequestParam(value = "month", required = false) String month,
                                     @ApiParam(name = "problemType", value = "问题类型") @RequestParam(value = "problemType", required = false) String problemType
    ) {
        List<CensusVO> list = iSspProblemService.census(userKey, areaCode, quarter, month, problemType);
        String url = getUrl();
        DataVO vo = new DataVO();
        vo.setList(list);
        vo.setIp(url);
        return HttpResult.ok(vo);
    }

    @GetMapping("/censusByType")
    @ApiOperation("根据问题类型统计分析")
    public HttpResult<List<CommonVo>> censusByType(@ApiParam(name = "userKey", value = "用户Key") @RequestParam(value = "userKey") String userKey,
                                                   @ApiParam(name = "areaCode", value = "区域编码") @RequestParam(value = "areaCode", required = false) String areaCode
    ) {
        List<CommonVo> list = iSspProblemService.censusByType(userKey, areaCode);
        return HttpResult.ok(list);
    }

    @GetMapping("/censusByDay")
    @ApiOperation("根据天统计分析")
    public HttpResult<List<CensusVO>> censusByDay(@ApiParam(name = "userKey", value = "用户Key") @RequestParam(value = "userKey") String userKey,
                                                  @ApiParam(name = "areaCode", value = "区域编码") @RequestParam(value = "areaCode", required = false) String areaCode
    ) {
        List<CensusVO> list = iSspProblemService.censusByDay(userKey, areaCode);
        return HttpResult.ok(list);
    }

    @GetMapping("/export")
    @ApiOperation("统计导出")
    public HttpResult<String> export(@ApiParam(name = "userKey", value = "用户Key") @RequestParam(value = "userKey") String userKey,
                                     @ApiParam(name = "areaCode", value = "区域编码") @RequestParam(value = "areaCode", required = false) String areaCode,
                                     @ApiParam(name = "quarter", value = "季度") @RequestParam(value = "quarter", required = false) String quarter,
                                     @ApiParam(name = "month", value = "月份") @RequestParam(value = "month", required = false) String month,
                                     @ApiParam(name = "problemType", value = "问题类型") @RequestParam(value = "problemType", required = false) String problemType,
                                     HttpServletResponse response
    ) {
        String msg = iSspProblemService.export(userKey, areaCode, quarter, month, problemType ,response);
        return HttpResult.ok(msg);
    }


    /**
     * 获取当前服务器地址与端口号
     *
     * @return
     */
    private static String getUrl() {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String localAddr = request.getLocalAddr();
        int serverPort = request.getServerPort();
        return "http://" + localAddr + ":" + serverPort;
    }

    public static void main(String[] args) {
        Date beginDate = DateUtil.beginOfYear(new Date());
        System.out.println(beginDate);

    }
}
