package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.App;
import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.service.AppService;
import com.zdww.agro.manager.utils.SnowIdUtil;
import com.zdww.agro.utils.ResponseResult;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/app")
public class AppController {


    @Autowired
    private AppService appService;


    @GetMapping(value = "/getAppList")
    @ApiOperation("分页查询")
    public PageResult getAppList(String name, int pageSize, int pageNo){
        PageResult pageResult = new PageResult();
        List<App> list = appService.getAppList(pageSize*pageNo,pageSize,name);
        List<App> countList = appService.getAppList(0,0,name);
        pageResult.setData(list);
        pageResult.setTotalCount(countList.size());
        return pageResult;
    }


    @PostMapping(value = "/addApplication")
    @ApiOperation("保存应用")
    public ResponseResult<Integer> addApplication(@RequestBody App app){
        return ResponseResult.success(appService.add(app));
    }

    @PostMapping("/editApplication")
    @ApiOperation("修改应用")
    public ResponseResult<Integer> editApplication(@RequestBody App app) {
        appService.update(app);
        return ResponseResult.success(1);
    }

    @GetMapping("/getCode")
    @ApiOperation("应用Code获取")
    public ResponseResult<String> getAppCode() {

        return ResponseResult.success(SnowIdUtil.generate("AM"));
    }

    @GetMapping("/lockApplication/{id}")
    @ApiOperation("禁用")
    public ResponseResult<Integer> lockApplication(@PathVariable Integer id) {
        appService.lockApplication(id);
        return ResponseResult.success(1);
    }

    @GetMapping("/unLockApplication/{id}")
    @ApiOperation("启用")
    public ResponseResult<Integer> unLockApplication(@PathVariable Integer id) {
        appService.unLockApplication(id);
        return ResponseResult.success(1);
    }

    @GetMapping("/delApplicationById/{id}")
    @ApiOperation("逻辑删除")
    public ResponseResult<Integer> delApplicationById(@PathVariable Integer id) {
        appService.delete(id);
        return ResponseResult.success(1);
    }

    @GetMapping("/uniqueName")
    @ApiOperation("名称重复校验")
    public ResponseResult<Integer> uniqueName(String name) {

        return ResponseResult.success(appService.uniqueName(name));
    }

    @GetMapping("/findByClientId")
    @ApiOperation("通过clientId查询应用信息")
    public Map<String,Object> findByClientId(String clientId) {

        return appService.findByClientId(clientId);
    }
}
