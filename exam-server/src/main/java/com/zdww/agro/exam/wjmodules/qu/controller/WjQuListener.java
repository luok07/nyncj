package com.zdww.agro.exam.wjmodules.qu.controller;

import com.alibaba.excel.context.AnalysisContext;
import com.zdww.agro.exam.core.exception.UtilException;
import com.zdww.agro.exam.core.utils.easyexcel.AbstractImportListener;
import com.zdww.agro.exam.wjmodules.qu.dto.WjQuImportNewDTO;
import com.zdww.agro.exam.wjmodules.qu.dto.export.QuExportDTO;
import com.zdww.agro.exam.wjmodules.qu.service.WjQuService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.*;
import java.util.stream.Collectors;


/**
 * 有个很重要的点 DemoDataListener 不能被spring管理，要每次读取excel都要new,然后里面用到spring可以构造方法传进去
 */
@Slf4j
public class WjQuListener extends AbstractImportListener<WjQuImportNewDTO> {

    private final WjQuService baseService;
    private List<String> repoList;

    public WjQuListener(WjQuService baseService, String repoId) {
        this.baseService = baseService;
        this.repoList = Arrays.asList(repoId);
    }

    @Override
    protected WjQuImportNewDTO wrapDataIfNecessary(WjQuImportNewDTO data) {
        return data;
    }

    @Override
    protected boolean checkIfDataValid(WjQuImportNewDTO data) {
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
    protected void saveData(List<WjQuImportNewDTO> dataList) {
        log.info("{}条数据，开始存储数据库！", dataList.size());
        //需要优化为
        //dataList.forEach(qrCodeLabelDataNewService::updateQrCodeLabelDataNewByQrAndApplicationId);
        if (dataList != null && !dataList.isEmpty()) {
            Map<Object, List<WjQuImportNewDTO>> groupByNoMap = dataList.stream().collect(Collectors.groupingBy(WjQuImportNewDTO::getNo));
            if (groupByNoMap != null && !groupByNoMap.isEmpty()) {
                groupByNoMap.forEach((key, subList) -> {
                    List<String> quTypeList = subList.stream().map(WjQuImportNewDTO::getQuType).collect(Collectors.toList());
                    if (quTypeList != null && !quTypeList.isEmpty()) {
                        Set<String> quTypeSet = new HashSet<>(quTypeList);
                        if (quTypeSet.size() > 1) {
                            throw new UtilException("导入失败：【问题序号】为" + key + "的问题数据有误！同一个【问题序号】只能对应【单选题】、【多选题】、【判断题】中的一种题型");
                        }
                    }
                    List<String> qContentList = subList.stream().map(WjQuImportNewDTO::getQContent).collect(Collectors.toList());
                    if (qContentList != null && !qContentList.isEmpty()) {
                        Set<String> qContentSet = new HashSet<>(qContentList);
                        if (qContentSet.size() > 1) {
                            throw new UtilException("导入失败：【问题序号】为" + key + "的问题数据有误！同一个【问题序号】只能对应同一道【问题内容】");
                        }
                    }
                    List<String> aContentList = subList.stream().map(WjQuImportNewDTO::getAContent).collect(Collectors.toList());
                    if (aContentList != null && !aContentList.isEmpty()) {
                        Set<String> aContentSet = new HashSet<>(aContentList);
                        if (aContentSet.size() < subList.size()) {
                            throw new UtilException("导入失败：【问题序号】为" + key + "的问题数据有误！同一个【问题序号】的【选项内容】不能重复");
                        }
                    }
//                    System.out.println(quTypeList);
//                    System.out.println(qContentList);
//                    System.out.println(aIsRightList);
//                    System.out.println(aContentList);
                });
            }
            List<QuExportDTO> list = new ArrayList<>();
            for (WjQuImportNewDTO d : dataList) {
                QuExportDTO dto= new QuExportDTO();
                dto.setNo(d.getNo());
                dto.setQuType(d.getQuType());
                dto.setQContent(d.getQContent());
                dto.setRepoList(this.repoList);
                dto.setAContent(d.getAContent());
                list.add(dto);
            }
            baseService.importExcelNew(list);
            log.info("存储数据库成功！");
        } else {
            log.info("0条数据，无需存储数据库！");
        }
    }

    @Override
    protected String validateFieldsAndShowMsg(WjQuImportNewDTO data, int rowNum) {
        rowNum = rowNum + 1;
        String no = data.getNo();
        String quType = data.getQuType();
        String qContent = data.getQContent();
        String aContent = data.getAContent();

        if (StringUtils.isAnyBlank(no)) {
            return "第" + rowNum + "行【问题序号】不能为空！";
        }else{
            int noInt = Integer.parseInt(no);
            if(noInt<1 || noInt>9999){
                return "第" + rowNum + "行【问题序号】允许输入的字符长度范围是1~9999，请勿超出此范围！";
            }
        }

        if (StringUtils.isAnyBlank(quType)) {
            return "第" + rowNum + "行【问题类型】不能为空！";
        } else {
            if (quType.length() != 3 || !("单选题".equals(quType) || "多选题".equals(quType) || "判断题".equals(quType))) {
                return "第" + rowNum + "行【问题类型】只能选择[单选题]、[多选题]、[判断题]三种类型中的一种！";
            }
        }

        if (StringUtils.isAnyBlank(qContent)) {
            return "第" + rowNum + "行【问题内容】不能为空！";
        } else {
            if (qContent.length() > 200) {
                return "第" + rowNum + "行【问题内容】不能超过200个字！";
            }
        }

        if (StringUtils.isAnyBlank(aContent)) {
            return "第" + rowNum + "行【选项内容】不能为空！";
        }else {
            if (aContent.length() > 500) {
                return "第" + rowNum + "行【选项内容】不能超过500个字！";
            }
        }

        return "success";
    }
}
