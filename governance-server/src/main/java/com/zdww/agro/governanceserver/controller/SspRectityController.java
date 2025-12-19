package com.zdww.agro.governanceserver.controller;

import com.zdww.agro.governanceserver.dto.HttpResult;
import com.zdww.agro.governanceserver.qo.ProblemCheckQO;
import com.zdww.agro.governanceserver.qo.ProblemRectQO;
import com.zdww.agro.governanceserver.service.ISspRectityService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 随手拍整改表 前端控制器
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
@RestController
@RequestMapping("/sspRectity" )
@Api(tags = "随手拍整改api")
public class SspRectityController {
    @Resource
    private ISspRectityService iSspRectityService;

    @PostMapping("/rect" )
    @ApiOperation("整改")
    public HttpResult rectProblem(@RequestBody ProblemRectQO problemRectQO) {
        String msg = iSspRectityService.rectProblem(problemRectQO);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("操作成功");
        } else {
            return HttpResult.error(msg);
        }

    }



    @PostMapping("/cityRect" )
    @ApiOperation("农业局整改")
    public HttpResult cityRectProblem(@RequestBody ProblemRectQO problemRectQO) {
        String msg = iSspRectityService.cityRectProblem(problemRectQO);
        if (StringUtils.isEmpty(msg)) {
            return HttpResult.ok("操作成功");
        } else {
            return HttpResult.error(msg);
        }

    }

}
