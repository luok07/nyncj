package com.zdww.agro.manager.controller;

import com.alibaba.nacos.common.utils.UuidUtils;
import com.zdww.agro.manager.api.serverce.UserApi;
import com.zdww.agro.manager.dto.JsonResponse;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月29日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@RestController
@RequestMapping("/auth")
public class AuthController {
    Logger log = LoggerFactory.getLogger(AuthController.class);

    @Resource
    private UserApi userApi;
    @Autowired
    private RedisTemplate redisTemplate;

    @ApiOperation(value = "获取ticket", notes = "获取ticket")
    @GetMapping("/getTicket/{userId}")
    public JsonResponse<Object> getTicket(@PathVariable("userId") String userId){
        //1.获取用户信息
        Map<String,Object> resultMap = userApi.getUserInfo(userId);
        log.info("getUserInfo——userId:"+userId+",resultMap:"+resultMap);
        //2.将用户信息存入Redis
        String ticket = UuidUtils.generateUuid();
        //K：ticket，V：用户信息map
        redisTemplate.opsForValue().set(ticket, resultMap);
        //3.返回ticket
        return JsonResponse.ok(ticket);
    }

    @ApiOperation(value = "通过ticket获取ticketInfo", notes = "通过ticket获取ticketInfo")
    @GetMapping("/getTicketInfo/{ticket}")
    public JsonResponse<Map<String, Object>> getTicketInfo(@PathVariable("ticket") String ticket){
        Map<String, Object> user = (Map<String, Object>) redisTemplate.opsForValue().get(ticket);
        //username=test3&roleid=4&groupid=22&gname=666&rgname=hanqing999 （gname：用户组名称；rgname：zabbix主机组名称）
//        List<Map<String,Object>> appList = (List<Map<String, Object>>) userApi.getAuthorizeAppList((String)user.get("userAcctId"));
//        StringBuilder groupid = new StringBuilder();
//        StringBuilder gname = new StringBuilder();
//        appList.forEach((appMap) -> {
//            if(appMap!=null && !appMap.isEmpty()) {
//                groupid.append(appMap.get("appCode") + "&");
//                gname.append(appMap.get("appName") + "&");
//            }
//        });
//        gname.deleteCharAt(gname.length()-1);
        if (user == null){
            log.info("user can not found...");
            return JsonResponse.ok("user can not found.");
        }
        user.put("username", user.get("userName"));
        user.put("roleid", "4");
        user.put("groupid", user.get("userAcctId")); //系统暂时没有开发商概念，所以按用户ID进行数据隔离（2021年9月6日与许总开会确定）
        user.put("gname", user.get("userName"));
        user.put("rgname", user.get("userName")+"主机组"); //zabbix主机组名称
        return JsonResponse.ok(user);
    }

}
