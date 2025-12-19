package com.zdww.agro.exam.modules.qu.controller;

import com.alibaba.excel.context.AnalysisContext;
import com.zdww.agro.exam.core.utils.easyexcel.AbstractImportListener;
import com.zdww.agro.exam.modules.qu.dto.QuImportFillDTO;
import com.zdww.agro.exam.modules.qu.dto.export.QuExportDTO;
import com.zdww.agro.exam.modules.qu.service.QuService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/**
 * 有个很重要的点 DemoDataListener 不能被spring管理，要每次读取excel都要new,然后里面用到spring可以构造方法传进去
 */
@Slf4j
public class QuFillListener extends AbstractImportListener<QuImportFillDTO> {

    private final QuService baseService;
    private List<String> repoList;

    public QuFillListener(QuService baseService, String repoId) {
        this.baseService = baseService;
        this.repoList = Arrays.asList(repoId);
    }

    @Override
    protected QuImportFillDTO wrapDataIfNecessary(QuImportFillDTO data) {
        return data;
    }

    @Override
    protected boolean checkIfDataValid(QuImportFillDTO data) {
        return true;
    }

    /**
     * 所有数据解析完成了 都会来调用
     *
     * @param context
     */
    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        super.doAfterAllAnalysed(context);
    }

    @Override
    protected void saveData(List<QuImportFillDTO> dataList) {
        log.info("{}条数据，开始存储数据库！", dataList.size());
        //需要优化为
        //dataList.forEach(qrCodeLabelDataNewService::updateQrCodeLabelDataNewByQrAndApplicationId);
        if (dataList != null && !dataList.isEmpty()) {

            List<QuExportDTO> list = new ArrayList<>();
            for (QuImportFillDTO d : dataList) {
                QuExportDTO dto = new QuExportDTO();
                dto.setNo(d.getNo());
                dto.setQuType("4");
                dto.setQContent(d.getQContent());
//                dto.setQAnalysis(d.getQAnalysis());
                dto.setRepoList(this.repoList);
                dto.setAIsRight(d.getAIsRight());
                dto.setAContent(d.getAContent());
//                dto.setAAnalysis(d.getAAnalysis());
                list.add(dto);
            }
            baseService.importExcelFill(list);
            log.info("存储数据库成功！");
        } else {
            log.info("0条数据，无需存储数据库！");
        }
    }

    @Override
    protected String validateFieldsAndShowMsg(QuImportFillDTO data, int rowNum) {
        rowNum = rowNum + 1;
        String no = data.getNo();
        String qContent = data.getQContent();
        String aContent = data.getAContent();
        String aIsRight = data.getAIsRight();

        if (StringUtils.isAnyBlank(no)) {
            return "【填空题】第" + rowNum + "行【题目序号】不能为空！";
        } else {
            int noInt = Integer.parseInt(no);
            if (noInt < 1 || noInt > 9999) {
                return "【填空题】第" + rowNum + "行【题目序号】允许输入的字符长度范围是1~9999，请勿超出此范围！";
            }
        }

        if (StringUtils.isAnyBlank(qContent)) {
            return "【填空题】第" + rowNum + "行【题目内容】不能为空！";
        } else {
            if (qContent.length() > 200) {
                return "【填空题】第" + rowNum + "行【题目内容】不能超过200个字！";
            }
        }

        if (StringUtils.isAnyBlank(aContent)) {
            return "【填空题】第" + rowNum + "行【填空答案】不能为空！";
        } else {
            if (aContent.length() > 200) {
                return "【填空题】第" + rowNum + "行【填空答案】不能超过200个字！";
            }
        }

        if (StringUtils.isAnyBlank(aIsRight)) {
            return "【填空题】第" + rowNum + "行【是否有次序要求】不能为空！";
        } else {
            if (aIsRight.length() != 1 || !("是".equals(aIsRight) || "否".equals(aIsRight))) {
                return "【填空题】第" + rowNum + "行【是否有次序要求】只能选择[是]或[否]！";
            }
        }

        return "success";
    }
}
