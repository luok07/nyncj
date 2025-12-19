package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.SysAccount;
import com.zdww.agro.manager.service.DataSyncService;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@RunWith(SpringRunner.class)
@SpringBootTest
public class DataSyncTest {

    @Autowired
    private WebApplicationContext wac;
    @Autowired
    private DataSyncService dataSyncService;

    private MockMvc mockMvc;

    @Before
    public void before() throws Exception {
        this.mockMvc = webAppContextSetup(this.wac).build();
    }

    @After
    public void after() throws Exception {
    }

    @Test
    public void testAccountSync()throws Exception{
        Map<String,Object> map = new HashMap<>();
        SysAccount sysAccount = new SysAccount();
        sysAccount.setUserName("ssss");
        sysAccount.setLoginAccount("333");
        sysAccount.setLoginPassword("4444");
        List<String> roleList = new ArrayList<>();
        roleList.add("3tg4u453du67iyt3e2d3t35y56yjj44g34g");
        List<String> mechanismList = new ArrayList<>();
        mechanismList.add("009bf7e40a384dad98679f6531dfa0ff");
        map.put("sysAccount",sysAccount);
        map.put("roleList",roleList);
        map.put("mechanismList",mechanismList);
        map.put("userAcctId","35b519736785433e80bb8fa5ddcee29d");
        map.put("distributeUserGroup",false);
        dataSyncService.accountSync(map);
    }
}
