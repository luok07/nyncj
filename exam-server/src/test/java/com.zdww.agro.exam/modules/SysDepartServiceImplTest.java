package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.sys.depart.dto.SysDepartDTO;
import com.zdww.agro.exam.modules.sys.depart.dto.response.SysDepartTreeDTO;
import com.zdww.agro.exam.modules.sys.depart.service.impl.SysDepartServiceImpl;
import com.zdww.agro.manager.client.SysMechanismClient;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class SysDepartServiceImplTest {

    @Mock
    private SysMechanismClient mockSysMechanismClient;

    @InjectMocks
    private SysDepartServiceImpl sysDepartServiceImplUnderTest;

    @Test
    public void testSave() throws Exception {
        // Setup
        final SysDepartDTO reqDTO = new SysDepartDTO();
        reqDTO.setId("id");
        reqDTO.setDeptType(0);
        reqDTO.setParentId("parentId");
        reqDTO.setDeptName("deptName");
        reqDTO.setDeptCode("");
        reqDTO.setSort(0);

        // Run the test
        sysDepartServiceImplUnderTest.save(reqDTO);

        // Verify the results
    }

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<SysDepartDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final SysDepartDTO sysDepartDTO = new SysDepartDTO();
        sysDepartDTO.setId("id");
        sysDepartDTO.setDeptType(0);
        sysDepartDTO.setParentId("parentId");
        sysDepartDTO.setDeptName("deptName");
        sysDepartDTO.setDeptCode("");
        sysDepartDTO.setSort(0);
        reqDTO.setParams(sysDepartDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<SysDepartTreeDTO> result = sysDepartServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testFindTree1() {
        // Setup
        final SysDepartTreeDTO sysDepartTreeDTO = new SysDepartTreeDTO();
        sysDepartTreeDTO.setId("id");
        sysDepartTreeDTO.setParentId("parentId");
        sysDepartTreeDTO.setDeptCode("");
        sysDepartTreeDTO.setSort(0);
        sysDepartTreeDTO.setChildren(Arrays.asList(new SysDepartTreeDTO()));
        final List<SysDepartTreeDTO> expectedResult = Arrays.asList(sysDepartTreeDTO);

        // Run the test
        final List<SysDepartTreeDTO> result = sysDepartServiceImplUnderTest.findTree();

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFindTree2() {
        // Setup
        final SysDepartTreeDTO sysDepartTreeDTO = new SysDepartTreeDTO();
        sysDepartTreeDTO.setId("id");
        sysDepartTreeDTO.setParentId("parentId");
        sysDepartTreeDTO.setDeptCode("");
        sysDepartTreeDTO.setSort(0);
        sysDepartTreeDTO.setChildren(Arrays.asList(new SysDepartTreeDTO()));
        final List<SysDepartTreeDTO> expectedResult = Arrays.asList(sysDepartTreeDTO);

        // Run the test
        final List<SysDepartTreeDTO> result = sysDepartServiceImplUnderTest.findTree(Arrays.asList("value"));

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFindDepartmentTree() {
        // Setup
        final SysDepartTreeDTO sysDepartTreeDTO = new SysDepartTreeDTO();
        sysDepartTreeDTO.setId("id");
        sysDepartTreeDTO.setParentId("parentId");
        sysDepartTreeDTO.setDeptCode("");
        sysDepartTreeDTO.setSort(0);
        sysDepartTreeDTO.setChildren(Arrays.asList(new SysDepartTreeDTO()));
        final List<SysDepartTreeDTO> expectedResult = Arrays.asList(sysDepartTreeDTO);
        when(mockSysMechanismClient.getMechanismList("appCode")).thenReturn(Arrays.asList(new HashMap<>()));

        // Run the test
        final List<SysDepartTreeDTO> result = sysDepartServiceImplUnderTest.findDepartmentTree("appCode");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testFindDepartmentTree_SysMechanismClientReturnsNoItems() {
        // Setup
        when(mockSysMechanismClient.getMechanismList("appCode")).thenReturn(Collections.emptyList());

        // Run the test
        final List<SysDepartTreeDTO> result = sysDepartServiceImplUnderTest.findDepartmentTree("appCode");

        // Verify the results
       // assertEquals(Collections.emptyList(), result);
    }

    @Test
    public void testSort() {
        // Setup
        // Run the test
        sysDepartServiceImplUnderTest.sort("id", 0);

        // Verify the results
    }

    @Test
    public void testListAllSubIds() {
        //assertEquals(Arrays.asList("value"), sysDepartServiceImplUnderTest.listAllSubIds("id"));
        //assertEquals(Collections.emptyList(), sysDepartServiceImplUnderTest.listAllSubIds("id"));
    }
}
