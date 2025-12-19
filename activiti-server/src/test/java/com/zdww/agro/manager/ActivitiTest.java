package com.zdww.agro.manager;

import com.zdww.agro.manager.api.domain.AppResult;
import com.zdww.agro.manager.api.domain.AppTokenDto;
import com.zdww.agro.manager.api.domain.AuthResult;
import com.zdww.agro.manager.api.domain.PageResult;
import com.zdww.agro.manager.dto.CommentDTO;
import com.zdww.agro.manager.dto.IdentityLinkDTO;
import com.zdww.agro.manager.dto.ProcessInfo;
import com.zdww.agro.manager.dto.ProcessListDTO;
import com.zdww.agro.manager.utils.GroovyUtil;
import com.zdww.agro.manager.vo.TaskVo;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年08月24日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */

@RunWith(SpringRunner.class)
@SpringBootTest
public class ActivitiTest {

    @Autowired
    private WebApplicationContext wac;

    private MockMvc mockMvc;

    @Before
    public void setUp() {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(wac).build();;
    }

    @Test
    public void appsByUserId() throws Exception {
        mockMvc.perform(get("/user/appsByUserId")
                .param("userId", "1"))
                .andReturn();
    }
    @Test
    public void appsByUserId1() throws Exception {
        mockMvc.perform(get("/user/appsByUserId1")
                .param("userId", "1"))
                .andReturn();
    }

    @Test
    public void deployment() throws Exception {
        mockMvc.perform(get("/modeler/deployment/{page}/{size}",
                1,10).param("userId", "1"))
                .andReturn();
    }

    @Test
    public void modeler() throws Exception {
        mockMvc.perform(get("/modeler/modeler/{page}/{size}",
                1,10).param("userId", "1"))
                .andReturn();
    }

    @Test
    public void service() throws Exception {
        mockMvc.perform(get("/activiti/service/info/{modeId}/json",
                205006).param("userId", "1"))
                .andReturn();
    }

    @Test
    @Transactional
    @Rollback
    public void deleteDeployment() throws Exception {
        mockMvc.perform(delete("/modeler/deployment/{modeId}",
                80001).param("userId", "1"))
                .andReturn();
    }
    @Test
    public void demoPage() throws Exception {
        mockMvc.perform(get("/#/demo")
                .param("appId", "1")
                .param("deploymentId","185019")
                .param("userId","%E6%9D%91%E5%A7%94"))
                .andReturn();
    }

    @Test
    public void demoComplete() throws Exception {
        mockMvc.perform(
                get("/example/getCompleted")
                .param("pageNo", "1")
                .param("pageSize","10")
                .param("userId","%E6%9D%91%E5%A7%94")
                .param("type","%E5%85%A8%E9%83%A8")
                .param("param","true")
                .param("appId","1")
                )
                .andReturn();
    }

    @Test
    public void demoFirstFormId() throws Exception {
        mockMvc.perform(
                get("/process/firstFormId/{id}",185019)
        )
                .andReturn();
    }
    @Test
    public void firstForm() throws Exception {
        mockMvc.perform(
                get("/process/firstForm/{id}",185019)
        )
                .andReturn();
    }
    @Test
    public void getParam() throws Exception {
        mockMvc.perform(
                get("/process/getParam/180236")
        )
                .andReturn();
    }
    @Test
    public void findTaskByInstanceId() throws Exception {
        mockMvc.perform(
                get("/process/findTaskByInstanceId/180236")
        )
                .andReturn();
    }
    @Test
    public void isProcessEnd() throws Exception {
        mockMvc.perform(
                get("/process/isProcessEnd/180236")
        )
                .andReturn();
    }
    @Test
    public void variables() throws Exception {
        mockMvc.perform(
                get("/process/variables/180267")
        );
    }
    @Test
    public void stencilset() throws Exception {
        mockMvc.perform(
                get("/service/editor/stencilset")
        );
    }
    @Test
    public void findHistoryVariable() throws Exception {
        mockMvc.perform(
                get("/process/findHistoryVariable/180236")
        );
    }

    @Test
    public void demoLaunch() throws Exception {
        mockMvc.perform(
                get("/process/firstFormId/{id}",185019)
                        .param("pageNo", "1")
                        .param("pageSize","10")
                        .param("appId","1")
                        .param("param","true")
                        .param("userId","%E6%9D%91%E5%A7%94")
        )
                .andReturn();
    }

    @Test
    public void demoDynamicForm() throws Exception {
        mockMvc.perform(
                get("/task/dynamicForm/190")
        )
                .andReturn();
    }

    @Test
    public void demoStart() throws Exception {
        mockMvc.perform(
                post("/process/startAndComplete/185019/%E6%9D%91%E5%A7%94")
        )
                .andReturn();
    }
    @Test
    public void findMyGroupTask() throws Exception {
        mockMvc.perform(
                get("/process/findMyGroupTask/历")
        );
    }
    @Test
    public void findOutLine() throws Exception {
        mockMvc.perform(
                get("/process/findOutLine/180267")
        );
    }
    @Test
    public void mainLaunch() throws Exception {
        mockMvc.perform(
                get("/example/launch?pageNo=1&pageSize=10&userId=%E6%9D%91%E5%A7%94&type=%E5%85%A8%E9%83%A8&name=&query=")
        )
        .andReturn();
    }

    @Test
    public void mainPending() throws Exception {
        mockMvc.perform(
                get("/example/pending?pageNo=1&pageSize=10&userId=%E6%9D%91%E5%A7%94&createUserName=&name=&sourceName=&processName=")
        )
                .andReturn();
    }
    @Test
    public void maindynamicForm() throws Exception {
        mockMvc.perform(
                get("/task/dynamicForm/192")
        )
                .andReturn();
    }
    @Test
    public void maindelProcess() throws Exception {
        mockMvc.perform(
                get("/task/byInstanceId/200296/213")
        )
                .andReturn();
    }

    @Test
    public void mainfindHisPersonTask() throws Exception {
        mockMvc.perform(
                get("/history/findHisPersonTask/185035")
        );
    }
    @Test
    public void users() throws Exception {
        mockMvc.perform(
                get("/user/users/1")
        );
    }
    @Test
    public void users1() throws Exception {
        mockMvc.perform(
                get("/user/users1")
        );
    }
    @Test
    public void roles() throws Exception {
        mockMvc.perform(
                get("/user/roles/1")
        );
    }
    @Test
    public void roles1() throws Exception {
        mockMvc.perform(
                get("/user/roles1")
        );
    }
    @Test
    @Transactional
    @Rollback
    public void historyProcessInstance() throws Exception {
        mockMvc.perform(
                get("/history/historyProcessInstance/180001")
        );
    }
    @Test
    @Transactional
    @Rollback
    public void histProcessTask() throws Exception {
        mockMvc.perform(
                delete("/history/histProcessTask/12341")
        );
    }
    @Test
    public void findHisPersonTask() throws Exception {
        mockMvc.perform(
                get("/history/historyTask/180236")
        );
    }
    @Test
    public  void  voTest(){
        AppResult appResult = new AppResult();
        appResult.setBody(new ArrayList<>());
        appResult.setCode(123);
        appResult.setMessage("11");
        appResult.hashCode();
        appResult.toString();
        appResult.equals(new AppResult());
        appResult.getBody();
        appResult.getCode();
        appResult.getMessage();
        AppTokenDto d = new AppTokenDto();
        d.getAccessToken();
        d.getExpireIn();
        d.getRefreshToken();
        d.getClass();
        d.toString();
        d.setAccessToken("");
        d.setExpireIn(123L);
        d.setRefreshToken("");
        d.hashCode();
        d.equals(new AppTokenDto());
        AuthResult r = new AuthResult();
        r.getMessage();
        r.getBody();
        r.getCode();
        r.hashCode();
        r.setBody(new HashMap<>());
        r.setCode(123);
        r.setMessage("");
        r.toString();
        r.equals(new AuthResult());
        PageResult p = new PageResult();
        p.getData();
        p.getTotalCount();
        p.setData(new ArrayList<>());
        p.setTotalCount(1);
        p.toString();
        p.equals(new PageResult());
        p.hashCode();
    }

    @Test
    public void currentTask() throws Exception {
        mockMvc.perform(
                get("/process/currentTask/180001")
        );
    }
    @Test
    public void findHistoryTask1() throws Exception {
        mockMvc.perform(
                get("/history/findHistoryTask/历/1/11")
        );
    }

    @Test
    public void findhistProcessInstance() throws Exception {
        mockMvc.perform(
                get("/history/findhistProcessInstance/1/10")
        );
    }
    @Test
    @Transactional
    @Rollback
    public void doDeployment() throws Exception {
        mockMvc.perform(
                post("/modeler/deployment/205003/1")
        );
    }
    @Test
    @Transactional
    @Rollback
    public void rmdeployment() throws Exception {
        mockMvc.perform(
                delete("/modeler/deployment/210042")
        );
    }
    @Test
    public void modelerByName() throws Exception {
        mockMvc.perform(
                get("/modeler/modelerByName/1/10/表单")
        );
    }
    @Test
    public void deployment1() throws Exception {
        mockMvc.perform(
                get("/modeler/deployment/1/10/%E8%A1%A8%E5%8D%95?appId=")
        );
    }
    @Test
    public void deployment3() throws Exception {
        mockMvc.perform(
                get("/modeler/deployment/205006")
        );
    }
    @Test
    @Transactional
    @Rollback
    public void delmodeler() throws Exception {
        mockMvc.perform(
                delete("/modeler/modeler/205003")
        );
    }
    @Test
    @Transactional
    @Rollback
    public void revokeDeployment() throws Exception {
        mockMvc.perform(
                delete("/modeler/revokeDeployment/205003")
        );
    }
    @Test
    @Transactional
    @Rollback
    public void deployById() throws Exception {
        mockMvc.perform(
                post("/modeler/deployById/205003")
        );
    }

    @Test
    public void instanse() throws Exception {
        mockMvc.perform(
                get("/modeler/instanse/1/1/1")
        );
    }
    @Test
    public void definition() throws Exception {
        mockMvc.perform(
                get("/modeler/definition/205006")
        );
    }
    @Test
    public void deploymentPic() throws Exception {
        mockMvc.perform(
                get("/modeler/deploymentPic/205006")
        );
    }
    @Test
    public void diagram() throws Exception {
        mockMvc.perform(
                get("/modeler/diagram/180236")
        );
    }
    @Test
    public void task() throws Exception {
        mockMvc.perform(
                get("/task/task/历/1/11")
        );
    }
    @Test
    public void candidate() throws Exception {
        mockMvc.perform(
                get("/task/candidate/历/1/11")
        );
    }
    @Test
    public void group() throws Exception {
        mockMvc.perform(
                get("/task/group/1/11?roleId=历")
        );
    }
    @Test
    public void byTaskId() throws Exception {
        mockMvc.perform(
                get("/task/byTaskId/180264")
        );
    }
    @Test
    public void instanceList() throws Exception {
        mockMvc.perform(
                get("/task/instanceList/205006/1/11")
        );
    }
    @Test
    public void allDynamicForms() throws Exception {
        mockMvc.perform(
                get("/task/allDynamicForms/180236")
        );
    }
    @Test
    public void dynamicFormByResourceId() throws Exception {
        mockMvc.perform(
                get("/task/dynamicFormByResourceId/5")
        );
    }
    @Test
    public void dynamicFormList() throws Exception {
        mockMvc.perform(
                get("/task/dynamicFormList?ids=3")
        );
    }
    @Test
    public void groovy() throws Exception {
        String script1 ="def getTime(){return date.getTime();}";
        String script2 ="def sayHello(name,age){return 'Hello,I am ' + name + ',age' + age;}";
        HashMap<String, Object> param = new HashMap<>();
        param.put("date",new Date());
        GroovyUtil.executeGroovy(script1,"getTime",param);
    }
    @Test
    public void dto()  {
        CommentDTO c = new CommentDTO();
        c.getFullMessage();
        c.hashCode();
        c.setFullMessage("");
        c.toString();
        c.equals(new CommentDTO());
        IdentityLinkDTO i = new IdentityLinkDTO();
        i.getGroupId();
        i.getProcessDefinitionId();
        i.getProcessInstanceId();
        i.getTaskId();
        i.getType();
        i.hashCode();
        i.setGroupId("1");
        i.setProcessDefinitionId("");
        i.setProcessInstanceId("");
        i.setTaskId("");
        i.setType("");
        i.toString();
        i.hashCode();
        i.equals(new IdentityLinkDTO());
        ProcessInfo p = new ProcessInfo();
        p.setDeploymentId("");
        p.setUserId("");
        p.setProcessDefinitionId("");
        p.setProcessDefinitionKey("");
        p.setProcessInstanceId("");
        p.getDeploymentId();
        p.getProcessDefinitionId();
        p.getProcessDefinitionKey();
        p.getProcessInstanceId();
        p.getUserId();
        p.hashCode();
        p.toString();
        p.equals(new ProcessInfo());
        ProcessListDTO pr = new ProcessListDTO();
        pr.setJsonParam("");
        pr.setJsonObject(new ArrayList<>());
        pr.setCreateUserId("");
        pr.setCreateUserName("");
        pr.setCurrentStatu("");
        pr.setCurrentStep("");
        pr.setCurrentUserId("");
        pr.setDeploymentId("");
        pr.setName("");
        pr.setProcessInstanceId("");
        pr.setReson("");
        pr.setStartTime(new Date());
        pr.setTaskId("");
        pr.setReson("");
        pr.getJsonParam();
        pr.getCreateUserId();
        pr.getCreateUserName();
        pr.getCurrentStatu();
        pr.getCurrentStep();
        pr.getCurrentUserName();
        pr.getCreateUserId();
        pr.getCurrentUserId();
        pr.getDeploymentId();
        pr.getJsonObject();
        pr.getName();
        pr.getProcessInstanceId();
        pr.getReson();
        pr.getStartTime();
        pr.getTaskId();
        pr.toString();
        pr.hashCode();
        pr.equals(new ProcessListDTO());


    }

    @Test
    public void voTest2(){
        TaskVo t = new TaskVo();
        t.setCandidateGroup(1);
        t.setCandidateUserId(1);
        t.setPageNo(1);
        t.setPageSize(2);
        t.setUserId(1);
        t.getCandidateGroup();
        t.getCandidateUserId();
        t.getPageNo();
        t.getPageSize();
        t.getUserId();
        t.hashCode();
        t.toString();
        t.equals(new TaskVo());
    }
}
