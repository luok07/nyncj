/*
 * Copyright (c) 1998, 2018, GSWW and/or its affiliates. All rights reserved.
 * GSWW PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 */
package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.dto.LogDTO;
import com.zdww.agro.manager.model.GatewayUserAction;
import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.service.GatewayUserActionService;
import com.zdww.agro.manager.service.SysAccountService;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/*
 * <p>szsn-agro-service-GatewayUserActionController</p>
 * <p></p>
 *
 * @author mjl
 * @create 2022-12-08 15:37
 *
 */
@RestController
@RequestMapping("/userAction")
public class GatewayUserActionController {
    private Logger logger = LoggerFactory.getLogger(DataSyncController.class);

    @Resource(name = "gatewayUserActionServiceImpl")
    private GatewayUserActionService gatewayUserActionService;

    @Resource(name = "sysAccountServiceImpl")
    private SysAccountService sysAccountService;

    @PostMapping(value = "/list")
    @ApiOperation("用户操作记录列表")
    public PageResult list(@RequestBody LogDTO logDTO) {
        PageResult pageResult = new PageResult();
        try {
            List<GatewayUserAction> list = gatewayUserActionService.list(logDTO);
            if(list != null && !list.isEmpty()) {
                List<String> userAcctIds = list.stream().map(GatewayUserAction::getUserAcctId).collect(Collectors.toList());
                List<Map<String, String>> userNamesByUserIds = sysAccountService.getUserNamesByUserIds(userAcctIds);
                for (GatewayUserAction userAction : list) {
                    for (Map<String, String> map : userNamesByUserIds) {
                        if((map.get("userAcctId")).equals(userAction.getUserAcctId())){
                            userAction.setUserName(map.get("userName"));
                        }
                    }
                }
            }
            pageResult.setData(list);
            Integer count = gatewayUserActionService.countList(logDTO);
            pageResult.setTotalCount(count);
        } catch (Exception e) {
            logger.error("获取数据异常：{}", e.getMessage(), e);
        }
        return pageResult;
    }

    @PostMapping(value = "/insert")
    @ApiOperation("用户操作记录插入方法")
    public Map<String, Object> insert(@RequestBody Map<String,Object> map) {
        Map<String, Object> result = new HashMap<>();
        try {
            LogDTO logDTO = new LogDTO();
            logDTO.setRequestId(map.get("request_id").toString());
            logDTO.setRequestTime(map.get("request_time").toString());
            logDTO.setUserAcctId(map.get("useracctid")+"");
            logDTO.setServicePrefix(map.get("service_prefix").toString());
            logDTO.setRequestMethod(map.get("request_method").toString());
            logDTO.setRequestPath(map.get("request_path").toString());
            logDTO.setUserIp(map.get("x-forwarded-for").toString());
            logDTO.setUserAgent(map.get("user-agent").toString());
            logDTO.setQueryParams(map.get("query_params")+"");
            logDTO.setRequestBody(map.get("request_body")+"");
            int costTime = (int) map.get("cost_time");
            logDTO.setCostTime(costTime);
            logDTO.setResultCode((Integer) map.get("result_code"));
            int insert = gatewayUserActionService.insert(logDTO);
            result.put("code", 200);
            result.put("msg", "保存成功");
        } catch (Exception e) {
            result.put("code", 200001);
            result.put("msg", e.getMessage());
            logger.error("insert数据异常：{}", e.getMessage(), e);
        }
        return result;
    }

}
