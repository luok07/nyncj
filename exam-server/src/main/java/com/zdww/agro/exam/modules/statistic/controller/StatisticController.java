package com.zdww.agro.exam.modules.statistic.controller;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.zdww.agro.exam.core.api.ApiRest;
import com.zdww.agro.exam.core.api.controller.BaseController;
import com.zdww.agro.exam.core.api.dto.BaseIdReqDTO;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.modules.statistic.dto.ExamStatisticDTO;
import com.zdww.agro.exam.modules.statistic.dto.UserExamDetailDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjDetailDTO;
import com.zdww.agro.exam.modules.statistic.dto.WjStatisticDTO;
import com.zdww.agro.exam.modules.statistic.service.ExamStatisticService;
import com.zdww.agro.exam.modules.statistic.service.WjStatisticDetailService;
import com.zdww.agro.exam.modules.statistic.service.WjStatisticService;
import com.zdww.agro.exam.wjmodules.paper.dto.ext.PaperQuDetailDTO;
import com.zdww.agro.exam.wjmodules.paper.dto.response.ExamResultRespDTO;
import com.zdww.agro.exam.wjmodules.paper.entity.Paper;
import com.zdww.agro.exam.wjmodules.paper.service.WjPaperService;
import com.zdww.agro.utils.AjaxResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

/**
* <p>
* 通用配置控制器
* </p>
*
* @author ww
* @since 2020-04-17 09:12
*/
@Api(tags={"通用配置"})
@RestController
@RequestMapping("/exam/api/statistic/statistic")
public class StatisticController extends BaseController {

    protected final Logger logger = LoggerFactory.getLogger(this.getClass());
    @Autowired
    private ExamStatisticService examStatisticService;
    @Autowired
    private WjStatisticService wjStatisticService;
    @Autowired
    private WjStatisticDetailService wjStatisticDetailService;
    @Autowired
    private WjPaperService baseService;


    @ApiOperation(value = "在线考试统计分页")
    @RequestMapping(value = "/examStatisticPaging", method = { RequestMethod.POST})
    public ApiRest<IPage<ExamStatisticDTO>> examStatisticPaging(@RequestBody PagingReqDTO<ExamStatisticDTO> reqDTO) {

        //分页查询并转换
        IPage<ExamStatisticDTO> page = examStatisticService.examStatisticPaging(reqDTO);
        return super.success(page);
    }


    @ApiOperation(value = "问卷调查统计分页")
    @RequestMapping(value = "/wjStatisticPaging", method = { RequestMethod.POST})
    public ApiRest<IPage<WjStatisticDTO>> wjStatisticPaging(@RequestBody PagingReqDTO<WjStatisticDTO> reqDTO) {

        //分页查询并转换
        IPage<WjStatisticDTO> page = wjStatisticService.wjStatisticPaging(reqDTO);
        return super.success(page);
    }

    @ApiOperation(value = "问卷调查统计详情")
    @RequestMapping(value = "/wjStatisticDetail", method = { RequestMethod.GET})
    public ApiRest<List<WjDetailDTO>> wjStatisticDetail(@RequestParam String examId) {

        List<WjDetailDTO> page = wjStatisticDetailService.getWjStatisticDetail(examId);
        return super.success(page);
    }

    @ApiOperation(value = "导出考试明细数据")
    @RequestMapping(value = "/exportExamData", method = { RequestMethod.POST})
    public void exportExamData(HttpServletResponse response, @RequestBody BaseIdReqDTO reqDTO) {
        try{
            String exportFileName =  URLEncoder.encode("考试明细记录", "UTF-8").replaceAll("\\+", "%20");
            List<UserExamDetailDTO> dataList = new ArrayList<>();
            String examId = reqDTO.getId();
            if(StringUtils.hasText(examId)){
                dataList = examStatisticService.findByExamId(examId);
            }else{
                dataList = examStatisticService.findAll();
            }
            InputStream inputStream = new ClassPathResource("template/user_exam_template.xlsx").getInputStream();
            ServletOutputStream outputStream = response.getOutputStream();
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf8");
            response.setHeader("Content-disposition", "attachment;filename=" + exportFileName );
            EasyExcel.write(outputStream, UserExamDetailDTO.class)
                    .needHead(false)
                    .withTemplate(inputStream).sheet()
                    .doWrite(dataList);
        }catch (IOException e){
            logger.error("导出考试明细数据异常: {}", e.getMessage(), e);
        }
    }

    @ApiOperation(value = "导出问卷明细数据")
    @RequestMapping(value = "/exportWjData", method = { RequestMethod.POST})
    public AjaxResult exportWjData(HttpServletResponse response, @RequestBody BaseIdReqDTO reqDTO) throws IOException {
            List<Paper> paperList = baseService.queryPaperByExamId(reqDTO.getId());
            ExamResultRespDTO quDetail = baseService.paperResult(paperList.get(0).getId());
            int quSize = quDetail.getQuList().size();
            InputStream stream = new ClassPathResource(getTemplatePath()).getInputStream();
            XSSFWorkbook workbook = new XSSFWorkbook(stream);
            XSSFSheet sheet = workbook.getSheetAt(0);
            CellStyle cellStyle = workbook.createCellStyle();
            cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
            cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
            cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
            cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
            cellStyle.setBorderTop(BorderStyle.THIN);
            cellStyle.setBorderBottom(BorderStyle.THIN);
            cellStyle.setBorderLeft(BorderStyle.THIN);
            cellStyle.setBorderRight(BorderStyle.THIN);
            sheet.removeMergedRegion(0);
            XSSFRow row3 = sheet.getRow(0);
            for (int i = 0; i < quSize; i++) {
                XSSFCell cell3 = row3.createCell(i + 3);
                cell3.setCellStyle(cellStyle);
            }
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 2 + quSize));
            XSSFRow row2 = sheet.getRow(1);
            XSSFCell cell2 = row2.createCell(quSize + 2);
            cell2.setCellStyle(cellStyle);
            sheet.addMergedRegion(new CellRangeAddress(1, 1, 3, 2 + quSize));
            XSSFRow row = sheet.getRow(2);
            for (int i = 0; i < quSize; i++) {
                XSSFCell cell = row.createCell(i + 3);
                XSSFRichTextString text = new XSSFRichTextString(quDetail.getQuList().get(i).getContent());
                cell.setCellValue(text);
                cell.setCellStyle(cellStyle);
            }
            for (int j = 0; j < paperList.size(); j++) {
                ExamResultRespDTO respDTO = baseService.paperResult(paperList.get(j).getId());
                XSSFRow row1 = sheet.createRow(j + 3);
                XSSFCell cell1 = row1.createCell(0);
                cell1.setCellStyle(cellStyle);
                XSSFRichTextString text1 = new XSSFRichTextString((j + 1) + "");
                cell1.setCellValue(text1);
                cell1 = row1.createCell(1);
                cell1.setCellStyle(cellStyle);
                text1 = new XSSFRichTextString(paperList.get(j).getUserName());
                cell1.setCellValue(text1);
                cell1 = row1.createCell(2);
                cell1.setCellStyle(cellStyle);
                text1 = new XSSFRichTextString(paperList.get(j).getUserMobilePhone());
                cell1.setCellValue(text1);
                List<PaperQuDetailDTO> quList = respDTO.getQuList();
                for (int k = 0; k < quSize; k++) {
                    cell1 = row1.createCell(3 + k);
                    cell1.setCellStyle(cellStyle);
                    text1 = new XSSFRichTextString(quList.get(k).getAnswerNames());
                    cell1.setCellValue(text1);
                }
            }
            response.setContentType("application/octet-stream");
            response.setHeader("Content-disposition", "attachment;filename=" + System.currentTimeMillis() + ".xlsx");
            try {
                response.flushBuffer();
                workbook.write(response.getOutputStream());
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            return AjaxResult.success("导出成功！");
    }

    private String getTemplatePath() {
        return "template/user_wj_template.xlsx";
    }

    @ApiOperation(value = "统计总览用户总览")
    @RequestMapping(value = "/tjStatisticYh", method = { RequestMethod.GET})
    public List<Object> tjStatisticYh() throws ParseException {
        List<Object> List = wjStatisticDetailService.tjStatisticYh();
        return List;
    }

    @ApiOperation(value = "统计总览考试统计")
    @RequestMapping(value = "/tjStatisticKs", method = { RequestMethod.GET})
    public List<Object> tjStatisticKs() {
        List<Object> List = wjStatisticDetailService.tjStatisticKs();
        return List;
    }

    @ApiOperation(value = "统计总览问卷统计")
    @RequestMapping(value = "/tjStatisticWj", method = { RequestMethod.GET})
    public List<Object> tjStatisticWj() {
        List<Object> List = wjStatisticDetailService.tjStatisticWj();
        return List;
    }

}
