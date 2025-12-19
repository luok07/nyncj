package com.zdww.agro.exam.wjmodules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.user.exam.dto.request.UserExamReqDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.UserExamRespDTO;
import com.zdww.agro.exam.wjmodules.paper.service.impl.WjUserExamServiceImpl;
import com.zdww.agro.manager.client.SysAccountClient;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class WjUserExamServiceImplTest {

    @Mock
    private SysAccountClient mockSysAccountClient;

    @InjectMocks
    private WjUserExamServiceImpl wjUserExamServiceImplUnderTest;

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<UserExamReqDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final UserExamReqDTO userExamReqDTO = new UserExamReqDTO();
        userExamReqDTO.setUserId("userId");
        userExamReqDTO.setTitle("title");
        userExamReqDTO.setRealName("realName");
        reqDTO.setParams(userExamReqDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        when(mockSysAccountClient.getUserNamesByUserIds(Arrays.asList("value")))
                .thenReturn(Arrays.asList(new HashMap<>()));

        // Run the test
        final IPage<UserExamRespDTO> result = wjUserExamServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testPaging_SysAccountClientReturnsNull() {
        // Setup
        final PagingReqDTO<UserExamReqDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final UserExamReqDTO userExamReqDTO = new UserExamReqDTO();
        userExamReqDTO.setUserId("userId");
        userExamReqDTO.setTitle("title");
        userExamReqDTO.setRealName("realName");
        reqDTO.setParams(userExamReqDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        when(mockSysAccountClient.getUserNamesByUserIds(Arrays.asList("value"))).thenReturn(null);

        // Run the test
        final IPage<UserExamRespDTO> result = wjUserExamServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testPaging_SysAccountClientReturnsNoItems() {
        // Setup
        final PagingReqDTO<UserExamReqDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final UserExamReqDTO userExamReqDTO = new UserExamReqDTO();
        userExamReqDTO.setUserId("userId");
        userExamReqDTO.setTitle("title");
        userExamReqDTO.setRealName("realName");
        reqDTO.setParams(userExamReqDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        when(mockSysAccountClient.getUserNamesByUserIds(Arrays.asList("value"))).thenReturn(Collections.emptyList());

        // Run the test
        final IPage<UserExamRespDTO> result = wjUserExamServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testMyPaging() {
        // Setup
        final PagingReqDTO<UserExamReqDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final UserExamReqDTO userExamReqDTO = new UserExamReqDTO();
        userExamReqDTO.setUserId("userId");
        userExamReqDTO.setTitle("title");
        userExamReqDTO.setRealName("realName");
        reqDTO.setParams(userExamReqDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<UserExamRespDTO> result = wjUserExamServiceImplUnderTest.myPaging(reqDTO);

        // Verify the results
    }

    @Test
    public void testJoinResult() {
        // Setup
        // Run the test
        wjUserExamServiceImplUnderTest.joinResult("userId", "examId", 0, false);

        // Verify the results
    }
}
