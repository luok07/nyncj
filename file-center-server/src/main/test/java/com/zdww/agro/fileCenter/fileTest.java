package com.zdww.agro.fileCenter;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;


@RunWith(SpringRunner.class)
@SpringBootTest
public class fileTest {

    @Autowired
    private WebApplicationContext wac;

    private MockMvc mockMvc;

    @Before
    public void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(wac).build();;
    }
    @Test
    public void dataList() throws Exception {
        mockMvc.perform(get("/fileCenter/fileList"))
                .andReturn();
    }

    @Test
    public void fileCenterremove() throws Exception {
        mockMvc.perform(get("/fileCenter/remove/{fileId}",0)

        )
                .andReturn();
    }

    @Test
    public void fileCenterdownload() throws Exception {
        mockMvc.perform(get("/fileCenter/download/{id}",140)
        )
                .andReturn();
    }
    @Test
    public void upLoadStatistics() throws Exception {
        mockMvc.perform(get("/fileCenter/upLoadStatistics")
        )
                .andReturn();
    }
    @Test
    public void getAppData() throws Exception {
        mockMvc.perform(get("/fileCenter/getAppData")
        )
                .andReturn();
    }
    @Test
    public void fileJournallist() throws Exception {
        mockMvc.perform(get("/fileJournal/list")
        )
                .andReturn();
    }

    @Test
    public void fileQuotaList() throws Exception {
        mockMvc.perform(get("/fileQuota/list")
        )
                .andReturn();
    }
    @Test
    public void fileQuotaInfo() throws Exception {
        mockMvc.perform(get("/fileQuota/getInfo",0)
        )
                .andReturn();
    }
    @Test
    public void fileQuotaAdd() throws Exception {
        mockMvc.perform(post("/fileQuota/add")

        )
                .andReturn();
    }

    @Test
    public void fileQuotaEdit() throws Exception {
        mockMvc.perform(put("/fileQuota/edit")
                .param("totalCapacity","50")
                .param("usedQuantity","0")
                .param("id","0")
        )
                .andReturn();
    }

    @Test
    public void fileQuotaRemove() throws Exception {
        mockMvc.perform(get("/fileQuota/remove/{id}",0)
        )
                .andReturn();
    }
    @Test
    public void getFileQuotaById() throws Exception {
        mockMvc.perform(get("/fileQuota/getFileQuotaById/{id}",0)
        )
                .andReturn();
    }

    @Test
    public void upLoad() throws Exception {
        mockMvc.perform(post("/fileCenter/upLoad")
        )
                .andReturn();
    }



}
