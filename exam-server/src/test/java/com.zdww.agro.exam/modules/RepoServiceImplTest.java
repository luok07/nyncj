package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.repo.dto.RepoDTO;
import com.zdww.agro.exam.modules.repo.dto.response.RepoRespDTO;
import com.zdww.agro.exam.modules.repo.service.impl.RepoServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.util.Calendar;
import java.util.GregorianCalendar;

import static org.junit.Assert.assertEquals;

public class RepoServiceImplTest {

    private RepoServiceImpl repoServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        repoServiceImplUnderTest = new RepoServiceImpl();
    }

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<RepoDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final RepoDTO repoDTO = new RepoDTO();
        repoDTO.setId("id");
        repoDTO.setCode("code");
        repoDTO.setTitle("title");
        repoDTO.setRadioCount(0);
        repoDTO.setMultiCount(0);
        repoDTO.setJudgeCount(0);
        repoDTO.setRemark("remark");
        repoDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        repoDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        reqDTO.setParams(repoDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<RepoRespDTO> result = repoServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testSave() throws Exception {
        // Setup
        final RepoDTO reqDTO = new RepoDTO();
        reqDTO.setId("id");
        reqDTO.setCode("code");
        reqDTO.setTitle("title");
        reqDTO.setRadioCount(0);
        reqDTO.setMultiCount(0);
        reqDTO.setJudgeCount(0);
        reqDTO.setRemark("remark");
        reqDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        reqDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());

        // Run the test
        repoServiceImplUnderTest.save(reqDTO);

        // Verify the results
    }

    @Test
    public void testRefreshStat() {
        // Setup
        // Run the test
        repoServiceImplUnderTest.refreshStat("repoId");

        // Verify the results
    }

    @Test
    public void testFindByName() {
        //assertEquals("id", repoServiceImplUnderTest.findByName("name"));
    }
}
