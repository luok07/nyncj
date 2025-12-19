package com.zdww.agro.exam.modules.qu.controller;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.google.common.collect.Lists;
import com.zdww.agro.exam.core.api.ApiRest;
import com.zdww.agro.exam.core.api.controller.BaseController;
import com.zdww.agro.exam.core.api.dto.BaseIdReqDTO;
import com.zdww.agro.exam.core.api.dto.BaseIdRespDTO;
import com.zdww.agro.exam.core.api.dto.BaseIdsReqDTO;
import com.zdww.agro.exam.core.api.dto.PagingReqDTO;
import com.zdww.agro.exam.core.exception.ServiceException;
import com.zdww.agro.exam.core.utils.BeanMapper;
import com.zdww.agro.exam.core.utils.easyexcel.BaseEntity;
import com.zdww.agro.exam.core.utils.easyexcel.TemplateExportConfig;
import com.zdww.agro.exam.core.utils.excel.ExportExcel;
import com.zdww.agro.exam.core.utils.excel.ImportExcel;
import com.zdww.agro.exam.modules.paper.entity.PaperQu;
import com.zdww.agro.exam.modules.paper.service.PaperQuService;
import com.zdww.agro.exam.modules.qu.dto.*;
import com.zdww.agro.exam.modules.qu.dto.export.QuExportDTO;
import com.zdww.agro.exam.modules.qu.dto.ext.QuDetailDTO;
import com.zdww.agro.exam.modules.qu.dto.request.QuQueryReqDTO;
import com.zdww.agro.exam.modules.qu.entity.Qu;
import com.zdww.agro.exam.modules.qu.service.QuService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 问题题目控制器
 * </p>
 *
 * @author ww
 * @since 2020-05-25 13:25
 */
@Slf4j
@Api(tags = {"问题题目"})
@RestController
@RequestMapping("/exam/api/qu/qu")
public class QuController extends BaseController {

    @Autowired
    private QuService baseService;

    @Autowired
    private PaperQuService paperQuService;

    /**
     * 添加或修改
     *
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "添加或修改")
    @RequestMapping(value = "/save", method = {RequestMethod.POST})
    public ApiRest<BaseIdRespDTO> save(@RequestBody QuDetailDTO reqDTO) {

        try {
            baseService.save(reqDTO);
        } catch (ServiceException e) {
            log.error("{}", e.getMsg(), e);
            return failure(e.getMsg());
        }
        return super.success();
    }

    /**
     * 批量删除
     *
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "批量删除")
    @RequestMapping(value = "/delete", method = {RequestMethod.POST})
    public ApiRest delete(@RequestBody BaseIdsReqDTO reqDTO) {
        //根据ID删除 el_qu
//        baseService.removeByIds(reqDTO.getIds());
        boolean flag = baseService.deleteByIds(reqDTO.getIds());
        return super.success(flag ? "删除成功" : "删除失败");
    }

    @ApiOperation(value = "批量删除")
    @RequestMapping(value = "/deleteAfterCheck", method = {RequestMethod.POST})
    public ApiRest deleteAfterCheck(@RequestBody BaseIdsReqDTO reqDTO) {
        List<PaperQu> paperQuList = paperQuService.findByQuIds(reqDTO.getIds());
        if(CollectionUtils.isEmpty(paperQuList)){
            boolean flag = baseService.deleteByIds(reqDTO.getIds());
            return super.success(flag ? "删除成功" : "删除失败");
        }else{
            return super.failure("该试题已被考试使用，无法删除！");
        }
    }

    @ApiOperation(value = "操作前检查")
    @RequestMapping(value = "/checkBeforeOperate", method = {RequestMethod.POST})
    public ApiRest checkBeforeOperate(@RequestBody BaseIdsReqDTO reqDTO) {
        List<PaperQu> paperQuList = paperQuService.findByQuIds(reqDTO.getIds());
        if(CollectionUtils.isEmpty(paperQuList)){
            return super.success();
        }else{
            return super.failure("该试题已被考试使用，无法执行该操作！");
        }
    }

    /**
     * 查找详情
     *
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "查找详情")
    @RequestMapping(value = "/detail", method = {RequestMethod.POST})
    public ApiRest<QuDetailDTO> detail(@RequestBody BaseIdReqDTO reqDTO) {
        QuDetailDTO dto = baseService.detail(reqDTO.getId());
        return super.success(dto);
    }

    /**
     * 分页查找
     *
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "分页查找")
    @RequestMapping(value = "/paging", method = {RequestMethod.POST})
    public ApiRest<IPage<QuDTO>> paging(@RequestBody PagingReqDTO<QuQueryReqDTO> reqDTO) {

        //分页查询并转换
        IPage<QuDTO> page = baseService.paging(reqDTO);

        return super.success(page);
    }

    @ApiOperation(value = "分页查找")
    @RequestMapping(value = "/paging-new", method = {RequestMethod.POST})
    public ApiRest<IPage<QuListResultDTO>> pagingNew(@RequestBody PagingReqDTO<QuQueryReqDTO> reqDTO) {

        //分页查询并转换
        IPage<QuListResultDTO> page = baseService.pagingNew(reqDTO);

        return super.success(page);
    }

    /**
     * 查找列表，每次最多返回200条数据
     *
     * @param reqDTO
     * @return
     */
    @ApiOperation(value = "查找列表")
    @RequestMapping(value = "/list", method = {RequestMethod.POST})
    public ApiRest<List<QuDTO>> list(@RequestBody QuDTO reqDTO) {

        //分页查询并转换
        QueryWrapper<Qu> wrapper = new QueryWrapper<>();

        //转换并返回
        List<Qu> list = baseService.list(wrapper);

        //转换数据
        List<QuDTO> dtoList = BeanMapper.mapList(list, QuDTO.class);

        return super.success(dtoList);
    }


    /**
     * 导出excel文件
     */
    @ResponseBody
    @RequestMapping(value = "/export")
    public ApiRest exportFile(HttpServletResponse response, @RequestBody QuQueryReqDTO reqDTO) {


        // 导出文件名
        String fileName = "导出的试题-" + System.currentTimeMillis() + ".xlsx";

        try {

            int no = 0;
            String quId = "";
            List<QuExportDTO> list = baseService.listForExport(reqDTO);
            for (QuExportDTO item : list) {
                if (!quId.equals(item.getQId())) {
                    quId = item.getQId();
                    no += 1;
                } else {
                    item.setQuType("0");
                    item.setQContent("");
                    item.setQAnalysis("");
                    item.setRepoList(null);
                    item.setQImage("");
                    item.setQVideo("");
                }
                item.setNo(String.valueOf(no));
            }
            new ExportExcel("试题", QuExportDTO.class).setDataList(list).write(response, fileName).dispose();
            return super.success();
        } catch (Exception e) {
            return failure(e.getMessage());
        }
    }

    /**
     * 导入Excel
     *
     * @param file
     * @return
     */
    @ResponseBody
    @RequestMapping(value = "import")
    public ApiRest importFile(@RequestParam("file") MultipartFile file) {

        try {

            ImportExcel ei = new ImportExcel(file, 1, 0);
            List<QuExportDTO> list = ei.getDataList(QuExportDTO.class);

            // 校验数据
            this.checkExcel(list);

            // 导入数据条数
            baseService.importExcel(list);

            // 导入成功
            return super.success();

        } catch (IOException e) {

        } catch (InvalidFormatException e) {

        } catch (IllegalAccessException e) {

        } catch (InstantiationException e) {

        }

        return super.failure();
    }

    /**
     * 校验Excel
     *
     * @param list
     * @throws Exception
     */
    private void checkExcel(List<QuExportDTO> list) throws ServiceException {

        // 约定第三行开始导入
        int line = 3;
        StringBuffer sb = new StringBuffer();

        if (CollectionUtils.isEmpty(list)) {
            throw new ServiceException(1, "您导入的数据似乎是一个空表格！");
        }

        Integer quNo = null;
        for (QuExportDTO item : list) {

            System.out.println(item.getNo());
            if (StringUtils.isBlank(item.getNo())) {
                line++;
                continue;
            }

            System.out.println(item.getQContent());
            Integer no;

            try {
                no = Integer.parseInt(item.getNo());
            } catch (Exception e) {
                line++;
                continue;
            }

            if (no == null) {
                sb.append("第" + line + "行，题目序号不能为空！<br>");
            }

            if (quNo == null || !quNo.equals(no)) {

                if (item.getQuType() == null) {
                    sb.append("第" + line + "行，题目类型不能为空<br>");
                }

                if (StringUtils.isBlank(item.getQContent())) {
                    sb.append("第" + line + "行，题目内容不能为空<br>");
                }

                if (CollectionUtils.isEmpty(item.getRepoList())) {
                    sb.append("第" + line + "行，题目必须包含一个题库<br>");
                }
            }

            if (StringUtils.isBlank(item.getAIsRight())) {
                sb.append("第" + line + "行，选项是否正确不能为空<br>");
            }

            if (StringUtils.isBlank(item.getAContent()) && StringUtils.isBlank(item.getAImage())) {
                sb.append("第" + line + "行，选项内容和选项图片必须有一个不为空<br>");
            }

            quNo = no;
            line++;
        }

        // 存在错误
        if (!"".equals(sb.toString())) {
            throw new ServiceException(1, sb.toString());
        }
    }

    /**
     * 下载导入试题数据模板
     */
    @ResponseBody
    @RequestMapping(value = "import/template")
    public ApiRest importFileTemplate(HttpServletResponse response) {
        try {
            String fileName = "试题导入模板.xlsx";
            List<QuExportDTO> list = Lists.newArrayList();

            QuExportDTO l1 = new QuExportDTO();
            l1.setNo("正式导入，请删除此说明行：数字，相同的数字表示同一题的序列");
            l1.setQContent("问题内容");
            l1.setQAnalysis("整个问题的解析");
            l1.setQuType("只能填写1、2、3、4；1表示单选题，2表示多选题，3表示判断题，4表示主观题");
            l1.setQImage("题目图片，完整URL，多个用逗号隔开，限制10个");
            l1.setQVideo("题目视频，完整URL，只限一个");
            l1.setAImage("答案图片，完整URL，只限一个");
            l1.setRepoList(Arrays.asList(new String[]{"已存在题库的ID，多个用逗号隔开，题库ID错误无法导入"}));
            l1.setAContent("候选答案1");
            l1.setAIsRight("只能填写0或1，0表示否，1表示是");
            l1.setAAnalysis("这个项是正确的");


            QuExportDTO l2 = new QuExportDTO();
            l2.setQContent("找出以下可以被2整除的数（多选）");
            l2.setQAnalysis("最基本的数学题，不做过多解析");
            l2.setQuType("2");
            l2.setNo("1");
            l2.setAIsRight("1");
            l2.setAContent("数字：2");
            l2.setAAnalysis("2除以2=1，对的");

            QuExportDTO l3 = new QuExportDTO();
            l3.setNo("1");
            l3.setAIsRight("0");
            l3.setAContent("数字：3");
            l3.setAAnalysis("3除以2=1.5，不能被整除");

            QuExportDTO l4 = new QuExportDTO();
            l4.setNo("1");
            l4.setAIsRight("1");
            l4.setAContent("数字：6");
            l4.setAAnalysis("6除以2=3，对的");


            list.add(l1);
            list.add(l2);
            list.add(l3);
            list.add(l4);

            new ExportExcel("试题数据", QuExportDTO.class, 1).setDataList(list).write(response, fileName).dispose();
            return super.success();
        } catch (Exception e) {
            return super.failure("导入模板下载失败！失败信息：" + e.getMessage());
        }
    }

    @ResponseBody
    @RequestMapping(value = "import/template2")
    public void importTemplate(HttpServletResponse response) throws IOException {
        String fileName = encodeFileName("题目数据");
        String templatePath = getTemplatePath();
        final TemplateExportConfig<BaseEntity> config = TemplateExportConfig.builder().templatePath(templatePath).response(response).fileName(fileName).build();
        exportExcelFromTemplate(config);
    }

    private String getTemplatePath() {
        return "template/exam_questions_import_template.xlsx";
    }

    @PostMapping("/import2")
    public ApiRest importData(MultipartFile file, String repoId) throws Exception {
        if (StringUtils.isEmpty(repoId)) {
            return super.failure("未选择【所属题库】，导入失败！");
        }
        try {
            ImportExcel ie = new ImportExcel(file, 1, 0);
            Row row2 = ie.getRow(2);
            Object no = ie.getCellValue(row2, 0);
            Object quType = ie.getCellValue(row2, 1);
            Object qContent = ie.getCellValue(row2, 2);
            Object aIsRight = ie.getCellValue(row2, 3);
            Object aContent = ie.getCellValue(row2, 4);
            if (!"题目序号(必填项)".equals(no) || !"题目类型(必填项)".equals(quType) || !"题目内容(必填项)".equals(qContent) ||
                    !"是否正确项(必填项)".equals(aIsRight) || !"选项内容(必填项)".equals(aContent)) {
                return super.failure("请使用正确的单选、多选、判断题导入模板，并按要求填写相关信息！");
            }

            ImportExcel ie1 = new ImportExcel(file, 1, 1);
            Row row12 = ie1.getRow(2);
            Object no1 = ie1.getCellValue(row12, 0);
            Object qContent1 = ie1.getCellValue(row12, 1);
            Object aContent1 = ie1.getCellValue(row12, 2);
            Object aIsRight1 = ie1.getCellValue(row12, 3);
            if (!"题目序号(必填项)".equals(no1) || !"题目内容(必填项)".equals(qContent1) ||
                    !"填空答案(必填项)".equals(aContent1) || !"是否有次序要求(必填项)".equals(aIsRight1) ) {
                return super.failure("请使用正确的填空题导入模板，并按要求填写相关信息！");
            }

            ImportExcel ie2 = new ImportExcel(file, 1, 2);
            Row row22 = ie2.getRow(2);
            Object no2 = ie2.getCellValue(row22, 0);
            Object qContent2 = ie2.getCellValue(row22, 1);
            Object aContent2 = ie2.getCellValue(row22, 2);
            if (!"题目序号(必填项)".equals(no2) || !"题目内容(必填项)".equals(qContent2) ||
                    !"参考答案(必填项)".equals(aContent2)) {
                return super.failure("请使用正确的简答题导入模板，并按要求填写相关信息！");
            }
        } catch (Exception e) {
            return super.failure("请使用正确的导入模板，并按要求填写相关信息！");
        }
        final QuListener listener = new QuListener(baseService, repoId);
        EasyExcel.read(file.getInputStream(), QuImportNewDTO.class, listener).sheet(0)
                .headRowNumber(3).doRead();

        final QuFillListener listener1 = new QuFillListener(baseService, repoId);
        EasyExcel.read(file.getInputStream(), QuImportFillDTO.class, listener1).sheet(1)
                .headRowNumber(3).doRead();

        final QuSaqListener listener2 = new QuSaqListener(baseService, repoId);
        EasyExcel.read(file.getInputStream(), QuImportSaqDTO.class, listener2).sheet(2)
                .headRowNumber(3).doRead();

        long totalCount = listener.getTotalCount() + listener1.getTotalCount() + listener2.getTotalCount();

        return super.success("成功导入" + totalCount + "条数据");
    }
}
