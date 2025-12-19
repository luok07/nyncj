package com.zdww.agro.iotserver.controller;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.entity.DataSyncTask;
import com.zdww.agro.iotserver.qo.TaskUpdateQO;
import com.zdww.agro.iotserver.service.DataSyncTaskService;
import com.zdww.agro.iotserver.service.DeviceDataSendToProvinceService;
import com.zdww.agro.iotserver.service.DeviceHisDataSyncService;
import com.zdww.agro.iotserver.service.ScheduleTaskService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Api("同步任务管理")
@RestController
@RequestMapping("/task")
public class SyncScheduleController {

    @Autowired
    ScheduleTaskService scheduleTaskService;
    @Autowired
    private DataSyncTaskService dataSyncTaskService;
    @Autowired
    private DeviceHisDataSyncService deviceHisDataSyncService;
    //@Autowired
    //private DeviceDataSendToProvinceService deviceDataSendToProvinceService;

    @ApiOperation("测试历史同步")
    @PostMapping("/excuteHisOnce")
    public HttpResult excuteHisOnce() {
        deviceHisDataSyncService.syncDeviceHisData();
        return HttpResult.ok("任务执行成功！");
    }

    @ApiOperation("执行一次任务")
    @PostMapping("/excuteOnce")
    public HttpResult excuteOnce() {
        scheduleTaskService.excuteOnce();
        return HttpResult.ok("任务执行成功！");
    }

    @ApiOperation("测试执行一次获取最新数据")
    @PostMapping("/excuteLastData")
    public HttpResult excuteLastData() {
        scheduleTaskService.excuteLastData();
        return HttpResult.ok("任务执行成功！");
    }

    @ApiOperation("同步设备信息")
    @PostMapping("/excuteDevice")
    public HttpResult excuteDevice() {
        scheduleTaskService.excuteDevice();
        return HttpResult.ok("任务执行成功！");
    }

    @ApiOperation("测试从市平台拉取的设备")
    @PostMapping("/excuteGetDeviceInfo")
    public HttpResult excuteGetDeviceInfo() {
        scheduleTaskService.excuteGetDeviceInfo();
        return HttpResult.ok("任务执行成功！");
    }

    @ApiOperation("测试从市平台拉取的某个设备的监测数据")
    @GetMapping("/excuteGetDeviceDataInfo")
    public HttpResult excuteGetDeviceDataInfo(String sbbh) {
        scheduleTaskService.excuteGetDeviceDataInfo(sbbh);
        return HttpResult.ok("任务执行成功！");
    }

    @ApiOperation("定时任务启停")
    @GetMapping("/opCron")
    public HttpResult opCron(@RequestParam(value = "taskCode") String taskCode, @RequestParam(value = "opState") String opState) {
        if (ObjectUtil.equal("1", opState)) {
            scheduleTaskService.startCorn(taskCode);
            return HttpResult.ok("定时任务启动成功！");
        } else {
            scheduleTaskService.stopCorn(taskCode);
            return HttpResult.ok("定时任务关闭成功！");
        }

    }


    @ApiOperation("更新定时任务")
    @PostMapping("/updateTask")
    public HttpResult updateTask(@RequestBody TaskUpdateQO taskUpdateQO) {
        dataSyncTaskService.updateTask(taskUpdateQO);
        return HttpResult.ok();
    }


    @ApiOperation("定时任务列表")
    @GetMapping("/page")
    public HttpResult page(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") Long pageNo,
                           @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") Long pageSize) {
        Page<DataSyncTask> page = dataSyncTaskService.page(new Page<>(pageNo, pageSize));
        return HttpResult.ok(page);
    }





}
