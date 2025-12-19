package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.dto.JsonResponse;
import com.zdww.agro.manager.dto.ProcessListDTO;
import com.zdww.agro.manager.service.ExampleService;
import com.zdww.agro.manager.vo.ExampleVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月18日      </div>
 * <div>类描述	: 流程示例页面所需要 </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@RestController
@Slf4j
@Api(value = "示例页面", tags = {"示例页面"})
@RequestMapping("/example")
public class ExampleController {

    @Autowired
    private ExampleService exampleService;

    @ApiOperation(value = "发起任务例表", notes = "发起任务例表")
    @GetMapping("/launch")
    public JsonResponse<List<ProcessListDTO>> getLaunch(ExampleVo exampleVo){
        return exampleService.getLaunch(exampleVo);
    }

    @ApiOperation(value = "待办任务列表", notes = "待办任务列表")
    @GetMapping("/pending")
    public JsonResponse<List<ProcessListDTO>> getPending(ExampleVo exampleVo){
        return exampleService.getPending(exampleVo);
    }

    @ApiOperation(value = "已办流程列表", notes = "已办流程列表")
    @GetMapping("/getCompleted")
    public JsonResponse<List<ProcessListDTO>> getCompleted(ExampleVo exampleVo){
        return exampleService.getCompleted(exampleVo);
    }

}
