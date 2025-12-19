package com.zdww.agro.exam.wjmodules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.QuRepoDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.request.QuRepoBatchReqDTO;
import com.zdww.agro.exam.wjmodules.qu.entity.Qu;
import com.zdww.agro.exam.wjmodules.qu.mapper.WjQuMapper;
import com.zdww.agro.exam.wjmodules.qu.service.impl.WjQuRepoServiceImpl;
import com.zdww.agro.exam.wjmodules.repo.service.WjRepoService;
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
public class WjQuRepoServiceImplTest {

    @Mock
    private WjQuMapper mockQuMapper;
    @Mock
    private WjRepoService mockRepoService;

    @InjectMocks
    private WjQuRepoServiceImpl wjQuRepoServiceImplUnderTest;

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
        final IPage<QuRepoDTO> result = wjQuRepoServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testSaveAll() {
        // Setup
        // Run the test
        wjQuRepoServiceImplUnderTest.saveAll("quId", 0, Arrays.asList("value"));

        // Verify the results
        //verify(mockRepoService).refreshStat("repoId");
    }

    @Test
    public void testListByQu() {
        //assertEquals(Arrays.asList("value"), wjQuRepoServiceImplUnderTest.listByQu("quId"));
        //assertEquals(Collections.emptyList(), wjQuRepoServiceImplUnderTest.listByQu("quId"));
    }

    @Test
    public void testListByRepo() {
        //assertEquals(Arrays.asList("value"), wjQuRepoServiceImplUnderTest.listByRepo("repoId", 0, false));
        //assertEquals(Collections.emptyList(), wjQuRepoServiceImplUnderTest.listByRepo("repoId", 0, false));
    }

    @Test
    public void testBatchAction() {
        // Setup
        final QuRepoBatchReqDTO reqDTO = new QuRepoBatchReqDTO();
        reqDTO.setQuIds(Arrays.asList("value"));
        reqDTO.setRepoIds(Arrays.asList("value"));
        reqDTO.setRemove(false);

        // Configure WjQuMapper.selectById(...).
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
        wjQuRepoServiceImplUnderTest.batchAction(reqDTO);

        // Verify the results
        //verify(mockRepoService).refreshStat("repoId");
    }
}
