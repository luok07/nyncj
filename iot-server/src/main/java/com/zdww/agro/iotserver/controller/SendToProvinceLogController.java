package com.zdww.agro.iotserver.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.entity.SendToProvinceLog;
import com.zdww.agro.iotserver.service.SendToProvinceLogService;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/send")
public class SendToProvinceLogController {

    @Autowired
    private SendToProvinceLogService sendToProvinceLogService;

    @GetMapping("/page")
    @ApiOperation("主体分页列表")
    public HttpResult page(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") int pageNo,
                           @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") int pageSize,
                           @ApiParam(name = "sbbh", value = "设备编号") @RequestParam(value = "sbbh", required = false) String sbbh){

        Page<SendToProvinceLog> page = sendToProvinceLogService.pageList(pageNo, pageSize, sbbh);
        return HttpResult.ok(page);
    }

}
