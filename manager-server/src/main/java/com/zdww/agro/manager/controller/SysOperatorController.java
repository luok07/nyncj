package com.zdww.agro.manager.controller;



import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysOperator;
import com.zdww.agro.manager.service.SysOperatorService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * @author lxr
 *
 *
 */
@RestController
@RequestMapping("/operator")
public class SysOperatorController {
    private static Logger logger = LoggerFactory.getLogger(SysOperatorController.class);
    @Autowired
    private SysOperatorService sysOperatorService;

    @GetMapping(value = "/getOperateList")
    @ApiOperation("分页查询导入导出表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "appCode", value = "appCode", required = true, paramType = "string"),
            @ApiImplicitParam(name = "businessName", value = "businessName", required = true, paramType = "string"),
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "int"),
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "int")
    })
    public PageResult getOperateList(String appCode, String businessName,int pageSize, int page){
        PageResult pageResult = new PageResult();
        try {
            pageResult.setData(sysOperatorService.getOperateList(appCode, businessName ,pageSize, page * pageSize));
            List<SysOperator> totalCount = sysOperatorService.getOperateList(appCode, businessName, 0, 0);
            pageResult.setTotalCount(totalCount.size());
        } catch (Exception e) {
            logger.error("分页查询导入导出表数据" + e.getMessage());
        }
        return pageResult;
    }


    @PostMapping(value = "/insertOperate")
    @ApiOperation("新增导入导出表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysOperator", value = "SysOperator", required = true, paramType = "SysOperator"),
    })
    public String insertOperate(@RequestBody SysOperator sysOperator){
        String msg = "";
        try {
            sysOperatorService.insertOperate(sysOperator);
            msg = "保存成功";
        } catch (Exception e) {
            msg = "保存失败";
            logger.error("新增导入导出表数据异常" + e.getMessage());
        }
        return msg;
    }

    @PostMapping(value = "/updateOperate")
    @ApiOperation("更新导入导出表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "SysOperator", value = "SysOperator", required = true, paramType = "SysOperator"),
    })
    public String updateOperate(@RequestBody SysOperator sysOperator){
        String msg = "";
        try {
            sysOperatorService.updateOperate(sysOperator);
            msg = "更新成功";
        } catch (Exception e) {
            msg = "更新失败";
            logger.error("更新导入导出表数据异常" + e.getMessage());
        }
        return msg;
    }

    @GetMapping(value = "/deleteOperate")
    @ApiOperation("删除导入导出表数据")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "id", required = true, paramType = "int"),
    })
    public String deleteOperate(int id){
        String msg = "";
        try {
            sysOperatorService.deleteOperate(id);
            msg = "删除成功";
        } catch (Exception e) {
            msg = "删除失败";
            logger.error("删除导入导出表数据异常" + e.getMessage());
        }
        return msg;
    }
}
