package com.zdww.agro.exam.modules;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjStatisticDTO;
import com.zdww.agro.exam.modules.statistic.service.impl.WjStatisticServiceImpl;
import org.junit.Before;
import org.junit.Test;

public class WjStatisticServiceImplTest {

    private WjStatisticServiceImpl wjStatisticServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        wjStatisticServiceImplUnderTest = new WjStatisticServiceImpl();
    }

    @Test
    public void testWjStatisticPaging() {
        // Setup
        final PagingReqDTO<WjStatisticDTO> reqDTO = new PagingReqDTO<>();
        reqDTO.setCurrent(0);
        reqDTO.setSize(0);
        final WjStatisticDTO wjStatisticDTO = new WjStatisticDTO();
        wjStatisticDTO.setId("id");
        wjStatisticDTO.setTitle("title");
        wjStatisticDTO.setOpenType(0);
        wjStatisticDTO.setParticipatePersonNum(0);
        reqDTO.setParams(wjStatisticDTO);
        reqDTO.setOrderBy("orderBy");
        reqDTO.setUserId("userId");
        reqDTO.setDeptId("deptId");

        // Run the test
        final IPage<WjStatisticDTO> result = wjStatisticServiceImplUnderTest.wjStatisticPaging(reqDTO);

        // Verify the results
    }
}
