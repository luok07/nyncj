package com.zdww.agro.message;


import com.zdww.agro.message.entity.MessageTemplate;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.omg.CORBA.LongHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;


@RunWith(SpringRunner.class)
@SpringBootTest
public class messageTest {

    @Autowired
    private WebApplicationContext wac;

    private MockMvc mockMvc;

    @Before
    public void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(wac).build();;
    }

    @Test
    public void list() throws Exception {
        mockMvc.perform(get("/journal/list")
        )
                .andReturn();
    }

    @Test
    public void messageList() throws Exception {
        mockMvc.perform(get("/message/messageList")
        )
                .andReturn();
    }
    @Test
    public void messageid() throws Exception {
        mockMvc.perform(get("/message/getInfo/{messageId}","226")
                .param("messageId","226")
        )
                .andReturn();
    }
    @Test
    public void addSystemMessage() throws Exception {
        mockMvc.perform(get("/message/addSystemMessage")
                .param("appCode","1")
                .param("appName","2")
        )
                .andReturn();
    }
    @Test
    public void sendSMS_Message() throws Exception {
        mockMvc.perform(get("/message/sendSMS_Message")
                .header("appCode","dreas")
                .header("appName","单元测试")
                .param("receiver","1112322")
                .param("messageTitle","CS")
                .param("messageContent","CS")
        )
                .andReturn();
    }

    @Test
    public void emailSend() throws Exception {
        mockMvc.perform(get("/message/emailSend")
                .header("appCode","dreas")
                .header("appName","单元测试")
                .param("mailbox","111@qq.com")
                .param("mailboxTitle","AA")
                .param("mailContent","BB")
        )
                .andReturn();
    }


    @Test
    public void getMouthData() throws Exception {
        mockMvc.perform(get("/message/getMouthData")

        )
                .andReturn();
    }
    @Test
    public void getAppData() throws Exception {
        mockMvc.perform(get("/message/getAppData")
        )
                .andReturn();
    }
    @Test
    public void messageQuotalist() throws Exception {
        mockMvc.perform(get("/messageQuota/list")
        )
                .andReturn();
    }
    @Test
    public void messageQuotaAdd() throws Exception {
        mockMvc.perform(post("/messageQuota/add?appId=dreas")
        )
                .andReturn();
    }
    @Test
    public void edit() throws Exception {
        mockMvc.perform(post("/messageQuota/editSave")
                .param("appId","dreas")
        )
                .andReturn();
    }
    @Test
    public void remove() throws Exception {
        mockMvc.perform(get("/messageQuota/remove/{id}","0")
        )
                .andReturn();
    }

    @Test
    public void templatelList() throws Exception {
        mockMvc.perform(get("/template/list")
        )
                .andReturn();
    }
    @Test
    public void templateremove() throws Exception {
        mockMvc.perform(get("/template/remove/{id}",0)
        )
                .andReturn();
    }

    @Test
    public void MessageTemplatea() throws Exception {
        MessageTemplate mt=new MessageTemplate();
        mt.setContent("单元测试");
        mt.setId(new Long(1));
        mt.setTemplateName("单元测试");
        mt.setTemplateCode("单元测试");
        mt.toString();
    }


}
