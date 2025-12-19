package com.zdww.agro.exam.wjmodules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.QuAnswerDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.QuDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.QuListResultDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.export.QuExportDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.ext.QuDetailDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.request.QuQueryReqDTO;
import com.zdww.agro.exam.wjmodules.qu.entity.Qu;
import com.zdww.agro.exam.wjmodules.qu.service.WjQuAnswerService;
import com.zdww.agro.exam.wjmodules.qu.service.WjQuRepoService;
import com.zdww.agro.exam.wjmodules.qu.service.impl.WjQuServiceImpl;
import com.zdww.agro.exam.wjmodules.repo.service.WjRepoService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class WjQuServiceImplTest {

    @Mock
    private WjQuAnswerService mockQuAnswerService;
    @Mock
    private WjQuRepoService mockQuRepoService;
    @Mock
    private WjRepoService mockRepoService;

    @InjectMocks
    private WjQuServiceImpl wjQuServiceImplUnderTest;

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<QuQueryReqDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final QuQueryReqDTO quQueryReqDTO = new QuQueryReqDTO();
        quQueryReqDTO.setQuType(0);
        quQueryReqDTO.setRepoIds(Arrays.asList("value"));
        quQueryReqDTO.setContent("content");
        quQueryReqDTO.setExcludes(Arrays.asList("value"));
        reqDTO.setParams(quQueryReqDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<QuDTO> result = wjQuServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testPagingNew() {
        // Setup
        final PagingReqDTO<QuQueryReqDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final QuQueryReqDTO quQueryReqDTO = new QuQueryReqDTO();
        quQueryReqDTO.setQuType(0);
        quQueryReqDTO.setRepoIds(Arrays.asList("value"));
        quQueryReqDTO.setContent("content");
        quQueryReqDTO.setExcludes(Arrays.asList("value"));
        reqDTO.setParams(quQueryReqDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<QuListResultDTO> result = wjQuServiceImplUnderTest.pagingNew(reqDTO);

        // Verify the results
    }

    @Test
    public void testListByRandom() {
        // Setup
        final Qu qu = new Qu();
        qu.setId("id");
        qu.setQuType(0);
        qu.setLevel(0);
        qu.setImage("image");
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setRemark("remark");
        qu.setAnalysis("analysis");
        final List<Qu> expectedResult = Arrays.asList(qu);

        // Run the test
        final List<Qu> result = wjQuServiceImplUnderTest.listByRandom("repoId", 0, 0, Arrays.asList("value"), 0);

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testDetail() {
        // Setup
        final QuDetailDTO expectedResult = new QuDetailDTO();
        expectedResult.setQuType(0);
        expectedResult.setContent("content");
        expectedResult.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        expectedResult.setAnalysis("analysis");
        final QuAnswerDTO quAnswerDTO = new QuAnswerDTO();
        quAnswerDTO.setId("");
        quAnswerDTO.setQuId("quId");
        quAnswerDTO.setIsRight(false);
        quAnswerDTO.setImage("image");
        quAnswerDTO.setContent("aContent");
        quAnswerDTO.setAnalysis("analysis");
        expectedResult.setAnswerList(Arrays.asList(quAnswerDTO));
        expectedResult.setRepoIds(Arrays.asList("value"));

        // Configure WjQuAnswerService.listByQu(...).
        final QuAnswerDTO quAnswerDTO1 = new QuAnswerDTO();
        quAnswerDTO1.setId("");
        quAnswerDTO1.setQuId("quId");
        quAnswerDTO1.setIsRight(false);
        quAnswerDTO1.setImage("image");
        quAnswerDTO1.setContent("aContent");
        quAnswerDTO1.setAnalysis("analysis");
        final List<QuAnswerDTO> quAnswerDTOS = Arrays.asList(quAnswerDTO1);
        when(mockQuAnswerService.listByQu("id")).thenReturn(quAnswerDTOS);

        when(mockQuRepoService.listByQu("id")).thenReturn(Arrays.asList("value"));

        // Run the test
        final QuDetailDTO result = wjQuServiceImplUnderTest.detail("id");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testDetail_WjQuAnswerServiceReturnsNoItems() {
        // Setup
        final QuDetailDTO expectedResult = new QuDetailDTO();
        expectedResult.setQuType(0);
        expectedResult.setContent("content");
        expectedResult.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        expectedResult.setAnalysis("analysis");
        final QuAnswerDTO quAnswerDTO = new QuAnswerDTO();
        quAnswerDTO.setId("");
        quAnswerDTO.setQuId("quId");
        quAnswerDTO.setIsRight(false);
        quAnswerDTO.setImage("image");
        quAnswerDTO.setContent("aContent");
        quAnswerDTO.setAnalysis("analysis");
        expectedResult.setAnswerList(Arrays.asList(quAnswerDTO));
        expectedResult.setRepoIds(Arrays.asList("value"));

        when(mockQuAnswerService.listByQu("id")).thenReturn(Collections.emptyList());
        when(mockQuRepoService.listByQu("id")).thenReturn(Arrays.asList("value"));

        // Run the test
        final QuDetailDTO result = wjQuServiceImplUnderTest.detail("id");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testDetail_WjQuRepoServiceReturnsNoItems() {
        // Setup
        final QuDetailDTO expectedResult = new QuDetailDTO();
        expectedResult.setQuType(0);
        expectedResult.setContent("content");
        expectedResult.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        expectedResult.setAnalysis("analysis");
        final QuAnswerDTO quAnswerDTO = new QuAnswerDTO();
        quAnswerDTO.setId("");
        quAnswerDTO.setQuId("quId");
        quAnswerDTO.setIsRight(false);
        quAnswerDTO.setImage("image");
        quAnswerDTO.setContent("aContent");
        quAnswerDTO.setAnalysis("analysis");
        expectedResult.setAnswerList(Arrays.asList(quAnswerDTO));
        expectedResult.setRepoIds(Arrays.asList("value"));

        // Configure WjQuAnswerService.listByQu(...).
        final QuAnswerDTO quAnswerDTO1 = new QuAnswerDTO();
        quAnswerDTO1.setId("");
        quAnswerDTO1.setQuId("quId");
        quAnswerDTO1.setIsRight(false);
        quAnswerDTO1.setImage("image");
        quAnswerDTO1.setContent("aContent");
        quAnswerDTO1.setAnalysis("analysis");
        final List<QuAnswerDTO> quAnswerDTOS = Arrays.asList(quAnswerDTO1);
        when(mockQuAnswerService.listByQu("id")).thenReturn(quAnswerDTOS);

        when(mockQuRepoService.listByQu("id")).thenReturn(Collections.emptyList());

        // Run the test
        final QuDetailDTO result = wjQuServiceImplUnderTest.detail("id");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testSave() throws Exception {
        // Setup
        final QuDetailDTO reqDTO = new QuDetailDTO();
        reqDTO.setQuType(0);
        reqDTO.setContent("content");
        reqDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        reqDTO.setAnalysis("analysis");
        final QuAnswerDTO quAnswerDTO = new QuAnswerDTO();
        quAnswerDTO.setId("");
        quAnswerDTO.setQuId("quId");
        quAnswerDTO.setIsRight(false);
        quAnswerDTO.setImage("image");
        quAnswerDTO.setContent("aContent");
        quAnswerDTO.setAnalysis("analysis");
        reqDTO.setAnswerList(Arrays.asList(quAnswerDTO));
        reqDTO.setRepoIds(Arrays.asList("value"));

        // Run the test
        wjQuServiceImplUnderTest.save(reqDTO);

        // Verify the results
        //verify(mockQuAnswerService).saveAll("id", Arrays.asList(new QuAnswerDTO()));
        //verify(mockQuRepoService).saveAll("id", 0, Arrays.asList("value"));
    }

    @Test
    public void testListForExport() {
        // Setup
        final QuQueryReqDTO query = new QuQueryReqDTO();
        query.setQuType(0);
        query.setRepoIds(Arrays.asList("value"));
        query.setContent("content");
        query.setExcludes(Arrays.asList("value"));

        final QuExportDTO quExportDTO = new QuExportDTO();
        quExportDTO.setQId("qId");
        quExportDTO.setNo("no");
        quExportDTO.setQuType("quType");
        quExportDTO.setQContent("content");
        quExportDTO.setQAnalysis("analysis");
        quExportDTO.setQImage("qImage");
        quExportDTO.setQVideo("qVideo");
        quExportDTO.setRepoList(Arrays.asList("value"));
        quExportDTO.setAIsRight("aIsRight");
        quExportDTO.setAContent("aContent");
        quExportDTO.setAAnalysis("aAnalysis");
        quExportDTO.setAImage("aImage");
        final List<QuExportDTO> expectedResult = Arrays.asList(quExportDTO);

        // Run the test
        final List<QuExportDTO> result = wjQuServiceImplUnderTest.listForExport(query);

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testImportExcel() {
        // Setup
        final QuExportDTO quExportDTO = new QuExportDTO();
        quExportDTO.setQId("qId");
        quExportDTO.setNo("no");
        quExportDTO.setQuType("quType");
        quExportDTO.setQContent("content");
        quExportDTO.setQAnalysis("analysis");
        quExportDTO.setQImage("qImage");
        quExportDTO.setQVideo("qVideo");
        quExportDTO.setRepoList(Arrays.asList("value"));
        quExportDTO.setAIsRight("aIsRight");
        quExportDTO.setAContent("aContent");
        quExportDTO.setAAnalysis("aAnalysis");
        quExportDTO.setAImage("aImage");
        final List<QuExportDTO> dtoList = Arrays.asList(quExportDTO);

        // Run the test
        final int result = wjQuServiceImplUnderTest.importExcel(dtoList);

        // Verify the results
        //assertEquals(0, result);
        //verify(mockQuAnswerService).saveAll("id", Arrays.asList(new QuAnswerDTO()));
        //verify(mockQuRepoService).saveAll("id", 0, Arrays.asList("value"));
    }

    @Test
    public void testImportExcelNew() {
        // Setup
        final QuExportDTO quExportDTO = new QuExportDTO();
        quExportDTO.setQId("qId");
        quExportDTO.setNo("no");
        quExportDTO.setQuType("quType");
        quExportDTO.setQContent("content");
        quExportDTO.setQAnalysis("analysis");
        quExportDTO.setQImage("qImage");
        quExportDTO.setQVideo("qVideo");
        quExportDTO.setRepoList(Arrays.asList("value"));
        quExportDTO.setAIsRight("aIsRight");
        quExportDTO.setAContent("aContent");
        quExportDTO.setAAnalysis("aAnalysis");
        quExportDTO.setAImage("aImage");
        final List<QuExportDTO> dtoList = Arrays.asList(quExportDTO);

        // Run the test
        final int result = wjQuServiceImplUnderTest.importExcelNew(dtoList);

        // Verify the results
        //assertEquals(0, result);
        //verify(mockQuAnswerService).saveAll("id", Arrays.asList(new QuAnswerDTO()));
        //verify(mockQuRepoService).saveAll("id", 0, Arrays.asList("value"));
    }

    @Test
    public void testCheckData() {
        // Setup
        final QuDetailDTO qu = new QuDetailDTO();
        qu.setQuType(0);
        qu.setContent("content");
        qu.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        qu.setAnalysis("analysis");
        final QuAnswerDTO quAnswerDTO = new QuAnswerDTO();
        quAnswerDTO.setId("");
        quAnswerDTO.setQuId("quId");
        quAnswerDTO.setIsRight(false);
        quAnswerDTO.setImage("image");
        quAnswerDTO.setContent("aContent");
        quAnswerDTO.setAnalysis("analysis");
        qu.setAnswerList(Arrays.asList(quAnswerDTO));
        qu.setRepoIds(Arrays.asList("value"));

        // Run the test
        wjQuServiceImplUnderTest.checkData(qu, "no");

        // Verify the results
    }
}
