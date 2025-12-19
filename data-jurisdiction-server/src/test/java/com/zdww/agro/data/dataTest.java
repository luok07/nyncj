package com.zdww.agro.data;


import com.zdww.agro.data.entity.DataaccessInterface;
import com.zdww.agro.data.entity.DfmDataStructure;
import com.zdww.agro.data.entity.DfmDesensitizationRule;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;


@RunWith(SpringRunner.class)
@SpringBootTest
public class dataTest {

    @Autowired
    private WebApplicationContext wac;

    private MockMvc mockMvc;

    @Before
    public void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(wac).build();;
    }

    @Test
    public void dataList() throws Exception {
        mockMvc.perform(get("/dataaccessInterface/dataList"))
                .andReturn();
    }

    @Test
    public void dataaccessInterfaceEdit() throws Exception {
        mockMvc.perform(post("/dataaccessInterface/edit")
        .param("interfaceId","64")
        .param("requestMethod","POST")
        )
        .andReturn();
    }

    @Test
    public void delData() throws Exception {
        mockMvc.perform(post("/dataaccessInterface/delData")
                .param("interfaceId","600")
        )
                .andReturn();
    }

    @Test
    public void getDataSource() throws Exception {
        mockMvc.perform(get("/dataaccessInterface/getDataSource/{dataId}",7)
               )
                .andReturn();
    }


    @Test
    public void list() throws Exception {
        mockMvc.perform(get("/dataAuth/list"))
                .andReturn();
    }
    @Test
    public void getDataAuth() throws Exception {
        mockMvc.perform(get("/dataAuth/get/{id}",1))
                .andReturn();
    }

    @Test
    public void dataAuthList() throws Exception {
        mockMvc.perform(get("/dataAuth/list/{id}",64))
                .andReturn();
    }
    @Test
    public void dataAuthLists() throws Exception {
        mockMvc.perform(get("/dataAuth/list/{id}",63))
                .andReturn();
    }
    @Test
    public void dataAuthListo() throws Exception {
        mockMvc.perform(get("/dataAuth/list/{id}",60))
                .andReturn();
    }
    @Test
    public void getFields() throws Exception {
        mockMvc.perform(get("/dataAuth/getFields/{interfaceId}",64))
                .andReturn();
    }

    @Test
    public void getFieldsa() throws Exception {
        mockMvc.perform(get("/dataAuth/getFields/{interfaceId}",63))
                .andReturn();
    }

    @Test
    public void getFieldsa2() throws Exception {
        mockMvc.perform(get("/dataAuth/getFields/{interfaceId}",60))
                .andReturn();
    }
    @Test
    public void getDfmDataStructureItemList() throws Exception {
        mockMvc.perform(get("/dataAuth/getDfmDataStructureItemList")
        .param("interfaceId","64"))
                .andReturn();
    }

    @Test
    public void dataLista() throws Exception {
        mockMvc.perform(get("/dbsource/dataList")
              )
                .andReturn();
    }

    @Test
    public void getq() throws Exception {
        mockMvc.perform(get("/transition/get/{id}",2)
        )
                .andReturn();
    }


    @Test
    public void getlist() throws Exception {
        mockMvc.perform(get("/transition/list")
        )
                .andReturn();
    }


    @Test
    public void remove() throws Exception {
        mockMvc.perform(post("/transition/remove/{id}",250)
        )
                .andReturn();
    }

    @Test
    public void getpower() throws Exception {
        mockMvc.perform(get("/power/get/{id}",37)
        )
                .andReturn();
    }

    @Test
    public void deleteFeile() throws Exception {
        mockMvc.perform(get("/deleteFeile/{id}",0)
        )
                .andReturn();
    }

    @Test
    public void dbsourceaa() throws Exception {
        mockMvc.perform(post("/dbsource/delData")
                .param("id","0")
        )
                .andReturn();
    }
    @Test
    public void dbsourceadd() throws Exception {
        mockMvc.perform(post("/dbsource/add")
                .param("id","0")
               .param("dataSourceName","测试")
        )
                .andReturn();
    }
    @Test
    public void dbsourceedit() throws Exception {
        mockMvc.perform(post("/dbsource/edit")
                .param("id","0")
                .param("dataSourceName","测试")
        )
                .andReturn();
    }


    @Test
    public void transitionedit() throws Exception {
        mockMvc.perform(post("/transition/edit")
              .param("id","0")
              .param("afterConversionValue","测试")
        )
                .andReturn();
    }
    @Test
    public void transitionadd() throws Exception {
        mockMvc.perform(post("/transition/add")
        )
                .andReturn();
    }

    @Test
    public void deleteFeilea() throws Exception {
        mockMvc.perform(get("/power/deleteFeile/{id}","3211")
        )
                .andReturn();
    }

    @Test
    public void getaa() throws Exception {
        mockMvc.perform(get("/structure/get/{id}","3211")
        )
                .andReturn();
    }
    @Test
    public void getDataStructureList() throws Exception {
        mockMvc.perform(get("/structure/getDataStructureList/{interfaceId}","64")
        )
                .andReturn();
    }
    @Test
    public void sensitiveList() throws Exception {
        mockMvc.perform(get("/sensitive/List")
        )
                .andReturn();
    }

    @Test
    public void sensitiveadd() throws Exception {
        mockMvc.perform(post("/sensitive/add")
                .param("describename","测试")
        )
                .andReturn();
    }

    @Test
    public void sensitiveedit() throws Exception {
        mockMvc.perform(post("/sensitive/edit")
                .param("id","0")
                .param("describename","测试")
        )
                .andReturn();
    }

    @Test
    public void sensitiverm() throws Exception {
        mockMvc.perform(get("/sensitive/remove/{id}",0)
        )
                .andReturn();
    }

    @Test
    public void getaad() throws Exception {
        mockMvc.perform(get("/sensitive/get/{id}",1000)
        )
                .andReturn();
    }
    @Test
    public void getCustomData() throws Exception {
        mockMvc.perform(get("/sensitive/getCustomData/{id}",1000)
        )
                .andReturn();
    }


    @Test
    public void sensitiveaedit() throws Exception {
        DfmDesensitizationRule dfmDesensitizationRule=new DfmDesensitizationRule();
        dfmDesensitizationRule.setId(new Long(1));
        dfmDesensitizationRule.setRuleContent("cs");
        dfmDesensitizationRule.toString();
        dfmDesensitizationRule.setRuleCode("aa");

    }
    @Test
    public void aDfmDataStructure() throws Exception {
        DfmDataStructure dfmDataStructure=new DfmDataStructure();
        dfmDataStructure.setId(new Long(1));
        dfmDataStructure.setInterfaceId(new Long(3));
        dfmDataStructure.toString();

    }
    @Test
    public void aDataaccessInterface() throws Exception {
        DataaccessInterface DataaccessInterface=new DataaccessInterface();
        DataaccessInterface.setRnturnDataFormat("测试");
        DataaccessInterface.setInterfaceAddress("cs");
        DataaccessInterface.setDataSourceId("a");
        DataaccessInterface.setDataSourceName("aa");
        DataaccessInterface.setInterfaceId(new Long(1));
        DataaccessInterface.toString();
    }





}
