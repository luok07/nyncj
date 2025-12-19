package com.zdww.agro.iotserver;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.RandomUtil;
import cn.hutool.crypto.digest.DigestUtil;
import com.zdww.agro.iotserver.service.BasicDataSyncService;
import com.zdww.agro.iotserver.service.DeviceHisDataSyncService;
import com.zdww.agro.iotserver.service.impl.BasicDataSyncServiceImpl;
import com.zdww.agro.utils.MD5Util;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.util.DigestUtils;

import java.security.NoSuchAlgorithmException;

@RunWith(SpringRunner.class)
@SpringBootTest
class IottServerApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    private DeviceHisDataSyncService deviceHisDataSyncService;
    @Autowired
    private BasicDataSyncService basicDataSyncService;

    @Test
    public void testSync(){
        deviceHisDataSyncService.syncDeviceHisData();
    }

    @Test
    public void syncTest(){
        basicDataSyncService.syncCatolog();
        basicDataSyncService.syncDepertment();
        basicDataSyncService.syncDevice();
    }

}
