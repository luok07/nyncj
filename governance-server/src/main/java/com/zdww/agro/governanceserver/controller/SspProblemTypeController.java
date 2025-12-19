package com.zdww.agro.governanceserver.controller;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.governanceserver.dto.HttpResult;
import com.zdww.agro.governanceserver.entity.SspProblem;
import com.zdww.agro.governanceserver.entity.SspProblemType;
import com.zdww.agro.governanceserver.service.ISspProblemService;
import com.zdww.agro.governanceserver.service.ISspProblemTypeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import javax.annotation.Resource;

/**
 * 随手拍问题类型表 前端控制器
 *
 * @author gsww
 * @email 949118693@qq.com
 * @date 2022-09-09 09:57:10
 */
@RestController
@RequestMapping("/sspProblemType")
@Api(tags = "问题类型api")
public class SspProblemTypeController {

    @Resource
    private ISspProblemTypeService iSspProblemTypeService;
    @Resource
    private ISspProblemService iSspProblemService;

    @GetMapping(value = "/getList")
    @ApiOperation(value = "问题类型列表")
    public HttpResult<List<SspProblemType>> getList() {
        QueryWrapper wrapper = new QueryWrapper();
        wrapper.eq("status", 1);
        List<SspProblemType> list = iSspProblemTypeService.list(wrapper);
        // 处理数据类型名称显示处理期限
        for (SspProblemType sspProblemType : list) {
            int day = sspProblemType.getTimeLimit() == null ? 0 : sspProblemType.getTimeLimit();
            sspProblemType.setName(sspProblemType.getName() + "(" + day + "天)");
        }
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/list")
    @ApiOperation(value = "问题类型管理列表")
    public HttpResult<List<SspProblemType>> list() {
        QueryWrapper wrapper = new QueryWrapper();
        wrapper.eq("status", 1);
        List<SspProblemType> list = iSspProblemTypeService.list(wrapper);
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/getById")
    @ApiOperation(value = "根据id获取问题类型")
    public HttpResult<SspProblemType> getById(@RequestParam("id") String id) {
        SspProblemType sspProblemType = iSspProblemTypeService.getById(id);
        return HttpResult.ok(sspProblemType);
    }

    @GetMapping(value = "/remove")
    @ApiOperation(value = "删除问题类型")
    public HttpResult remove(@RequestParam("id") String id) {
        QueryWrapper<SspProblem> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type_id",id);
        List<SspProblem> problemList = iSspProblemService.list(queryWrapper);
        if(CollectionUtil.isNotEmpty(problemList)){
            return HttpResult.ok("该问题类型已经有问题录入，不能删除!");
        }
        boolean b = iSspProblemTypeService.del(id);
//        boolean b = iSspProblemTypeService.removeById(id);
        return HttpResult.ok("删除成功！");
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存问题类型")
    public HttpResult save(@RequestBody SspProblemType sspProblemType) {
        if (StringUtils.isEmpty(sspProblemType.getId())){
            // 查询编码
            String maxCode = iSspProblemTypeService.getMaxCode();
            Integer value = Integer.valueOf(maxCode);
            String newCode = StrUtil.fillBefore(value + 1 + "", '0', 3);

            sspProblemType.setId(newCode);
            sspProblemType.setCode(newCode);
            sspProblemType.setCreateTime(new Date());
            sspProblemType.setStatus("1");
            boolean save = iSspProblemTypeService.save(sspProblemType);
            return HttpResult.ok(save);
        } else {
            // 查询编码
            SspProblemType type = iSspProblemTypeService.getById(sspProblemType.getId());
            type.setUpdateTime(new Date());
            type.setName(sspProblemType.getName());
            type.setTimeLimit(sspProblemType.getTimeLimit());
            boolean update = iSspProblemTypeService.updateById(type);
            return HttpResult.ok(update);
        }

    }


}
