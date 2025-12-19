package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.qu.dto.QuRepoDTO;
import com.zdww.agro.exam.modules.qu.dto.request.QuRepoBatchReqDTO;
import com.zdww.agro.exam.modules.qu.entity.Qu;
import com.zdww.agro.exam.modules.qu.mapper.QuMapper;
import com.zdww.agro.exam.modules.qu.service.impl.QuRepoServiceImpl;
import com.zdww.agro.exam.modules.repo.service.RepoService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.GregorianCalendar;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class QuRepoServiceImplTest {

    @Mock
    private QuMapper mockQuMapper;
    @Mock
    private RepoService mockRepoService;

    @InjectMocks
    private QuRepoServiceImpl quRepoServiceImplUnderTest;

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<QuRepoDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final QuRepoDTO quRepoDTO = new QuRepoDTO();
        quRepoDTO.setId("id");
        quRepoDTO.setQuId("quId");
        quRepoDTO.setRepoId("repoId");
        quRepoDTO.setQuType(0);
        quRepoDTO.setSort(0);
        reqDTO.setParams(quRepoDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<QuRepoDTO> result = quRepoServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testSaveAll() {
        // Setup
        // Run the test
        quRepoServiceImplUnderTest.saveAll("quId", 0, Arrays.asList("value"));

        // Verify the results
        //verify(mockRepoService).refreshStat("repoId");
    }

    @Test
    public void testListByQu() {
        //assertEquals(Arrays.asList("value"), quRepoServiceImplUnderTest.listByQu("quId"));
        //assertEquals(Collections.emptyList(), quRepoServiceImplUnderTest.listByQu("quId"));
    }

    @Test
    public void testListByRepo() {
        //assertEquals(Arrays.asList("value"), quRepoServiceImplUnderTest.listByRepo("repoId", 0, false));
        //assertEquals(Collections.emptyList(), quRepoServiceImplUnderTest.listByRepo("repoId", 0, false));
    }

    @Test
    public void testBatchAction() {
        // Setup
        final QuRepoBatchReqDTO reqDTO = new QuRepoBatchReqDTO();
        reqDTO.setQuIds(Arrays.asList("value"));
        reqDTO.setRepoIds(Arrays.asList("value"));
        reqDTO.setRemove(false);

        // Configure QuMapper.selectById(...).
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
        when(mockQuMapper.selectById("id")).thenReturn(qu);

        // Run the test
        quRepoServiceImplUnderTest.batchAction(reqDTO);

        // Verify the results
        //verify(mockRepoService).refreshStat("repoId");
    }
}
