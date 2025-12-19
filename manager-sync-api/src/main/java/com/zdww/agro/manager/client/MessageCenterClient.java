package com.zdww.agro.manager.client;

import com.zdww.agro.manager.dto.message.MessageCenter;
import com.zdww.agro.manager.dto.message.TableDataInfo;
import com.zdww.agro.manager.remoteHystrix.MessageCenterRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "message-center-server", fallback = MessageCenterRemoteHystrix.class)
public interface MessageCenterClient {

    @GetMapping("/message/messageList")
    TableDataInfo messageList(@RequestParam(value = "appId") String appId, @RequestParam(value = "messageType") String messageType);

}
