package com.zdww.agro.manager.remoteHystrix;

import com.zdww.agro.manager.client.MessageCenterClient;
import com.zdww.agro.manager.dto.message.MessageCenter;
import com.zdww.agro.manager.dto.message.TableDataInfo;

import java.util.List;

public class MessageCenterRemoteHystrix implements MessageCenterClient {
    @Override
    public TableDataInfo messageList(String appId, String messageType) {
        return null;
    }
}
