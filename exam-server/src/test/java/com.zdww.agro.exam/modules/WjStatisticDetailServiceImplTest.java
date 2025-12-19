package com.zdww.agro.exam.modules;

import com.zdww.agro.exam.modules.statistic.dto.WjDetailDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjQuAnswerDTO;
import com.zdww.agro.exam.modules.statistic.service.impl.WjStatisticDetailServiceImpl;
import org.junit.Before;
import org.junit.Test;

import java.text.ParseException;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

public class WjStatisticDetailServiceImplTest {

    private WjStatisticDetailServiceImpl wjStatisticDetailServiceImplUnderTest;

    @Before
    public void setUp() throws Exception {
        wjStatisticDetailServiceImplUnderTest = new WjStatisticDetailServiceImpl();
    }

    @Test
    public void testGetWjStatisticDetail() {
        // Setup
        final WjDetailDTO wjDetailDTO = new WjDetailDTO();
        wjDetailDTO.setQuId("quId");
        wjDetailDTO.setContent("content");
        wjDetailDTO.setSort(0);
        final WjQuAnswerDTO wjQuAnswerDTO = new WjQuAnswerDTO();
        wjQuAnswerDTO.setAnswerId("answerId");
        wjQuAnswerDTO.setQuId("quId");
        wjQuAnswerDTO.setImage("image");
        wjQuAnswerDTO.setContent("content");
        wjQuAnswerDTO.setCheckNum(0);
        wjDetailDTO.setAnswerDTOList(Arrays.asList(wjQuAnswerDTO));
        final List<WjDetailDTO> expectedResult = Arrays.asList(wjDetailDTO);

        // Run the test
        final List<WjDetailDTO> result = wjStatisticDetailServiceImplUnderTest.getWjStatisticDetail("examId");

        // Verify the results
        //assertEquals(expectedResult, result);
    }

    @Test
    public void testTjStatisticYh() throws Exception {
        // Setup
        // Run the test
        final List<Object> result = wjStatisticDetailServiceImplUnderTest.tjStatisticYh();

        // Verify the results
    }

    @Test(expected = ParseException.class)
    public void testTjStatisticYh_ThrowsParseException() throws Exception {
        // Setup
        // Run the test
        wjStatisticDetailServiceImplUnderTest.tjStatisticYh();
    }

    @Test
    public void testTjStatisticKs() {
        // Setup
        // Run the test
        final List<Object> result = wjStatisticDetailServiceImplUnderTest.tjStatisticKs();

        // Verify the results
    }

    @Test
    public void testTjStatisticWj() {
        // Setup
        // Run the test
        final List<Object> result = wjStatisticDetailServiceImplUnderTest.tjStatisticWj();

        // Verify the results
    }
}
