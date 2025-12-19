package com.zdww.agro.exam.modules.qu.controller;

import com.alibaba.excel.context.AnalysisContext;
import com.zdww.agro.exam.core.utils.easyexcel.AbstractImportListener;
import com.zdww.agro.exam.modules.qu.dto.QuImportSaqDTO;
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
public class QuSaqListener extends AbstractImportListener<QuImportSaqDTO> {

    private final QuService baseService;
    private List<String> repoList;

    public QuSaqListener(QuService baseService, String repoId) {
        this.baseService = baseService;
        this.repoList = Arrays.asList(repoId);
    }

    @Override
    protected QuImportSaqDTO wrapDataIfNecessary(QuImportSaqDTO data) {
        return data;
    }

    @Override
    protected boolean checkIfDataValid(QuImportSaqDTO data) {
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
    protected void saveData(List<QuImportSaqDTO> dataList) {
        log.info("{}条数据，开始存储数据库！", dataList.size());
        //需要优化为
        //dataList.forEach(qrCodeLabelDataNewService::updateQrCodeLabelDataNewByQrAndApplicationId);
        if (dataList != null && !dataList.isEmpty()) {
            // 可以添加校验
            List<QuExportDTO> list = new ArrayList<>();
            for (QuImportSaqDTO d : dataList) {
                QuExportDTO dto = new QuExportDTO();
                dto.setNo(d.getNo());
                dto.setQuType("5");
                dto.setQContent(d.getQContent());
//                dto.setQAnalysis(d.getQAnalysis());
                dto.setRepoList(this.repoList);
                dto.setAIsRight("1");
                dto.setAContent(d.getAContent());
//                dto.setAAnalysis(d.getAAnalysis());
                list.add(dto);
            }
            baseService.importExcelSaq(list);
            log.info("存储数据库成功！");
        } else {
            log.info("0条数据，无需存储数据库！");
        }
    }

    @Override
    protected String validateFieldsAndShowMsg(QuImportSaqDTO data, int rowNum) {
        rowNum = rowNum + 1;
        String no = data.getNo();
        String qContent = data.getQContent();
        String aContent = data.getAContent();

        if (StringUtils.isAnyBlank(no)) {
            return "【简答题】第" + rowNum + "行【题目序号】不能为空！";
        } else {
            int noInt = Integer.parseInt(no);
            if (noInt < 1 || noInt > 9999) {
                return "【简答题】第" + rowNum + "行【题目序号】允许输入的字符长度范围是1~9999，请勿超出此范围！";
            }
        }

        if (StringUtils.isAnyBlank(qContent)) {
            return "【简答题】第" + rowNum + "行【题目内容】不能为空！";
        } else {
            if (qContent.length() > 1000) {
                return "【简答题】第" + rowNum + "行【题目内容】不能超过1000个字！";
            }
        }

        if (StringUtils.isAnyBlank(aContent)) {
            return "【简答题】第" + rowNum + "行【参考答案】不能为空！";
        } else {
            if (aContent.length() > 2000) {
                return "【简答题】第" + rowNum + "行【参考答案】不能超过2000个字！";
            }
        }

        return "success";
    }
}
