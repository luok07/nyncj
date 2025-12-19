package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.qu.entity.Qu;
import com.zdww.agro.exam.modules.qu.service.QuService;
import com.zdww.agro.exam.modules.user.book.dto.UserBookDTO;
import com.zdww.agro.exam.modules.user.book.service.impl.UserBookServiceImpl;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Calendar;
import java.util.GregorianCalendar;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class UserBookServiceImplTest {

    @Mock
    private QuService mockQuService;

    @InjectMocks
    private UserBookServiceImpl userBookServiceImplUnderTest;

    @Test
    public void testPaging() throws Exception {
        // Setup
        final PagingReqDTO<UserBookDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final UserBookDTO userBookDTO = new UserBookDTO();
        userBookDTO.setId("id");
        userBookDTO.setExamId("examId");
        userBookDTO.setUserId("userId");
        userBookDTO.setQuId("quId");
        userBookDTO.setCreateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userBookDTO.setUpdateTime(new GregorianCalendar(2020, Calendar.JANUARY, 1).getTime());
        userBookDTO.setWrongCount(0);
        userBookDTO.setTitle("title");
        userBookDTO.setSort(0);
        reqDTO.setParams(userBookDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<UserBookDTO> result = userBookServiceImplUnderTest.paging(reqDTO);

        // Verify the results
    }

    @Test
    public void testAddBook() {
        // Setup
        // Configure QuService.getById(...).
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
        when(mockQuService.getById("quId")).thenReturn(qu);

        // Run the test
        userBookServiceImplUnderTest.addBook("examId", "quId");

        // Verify the results
    }

    @Test
    public void testFindNext() {
        //assertEquals("quId", userBookServiceImplUnderTest.findNext("examId", "quId"));
    }
}
