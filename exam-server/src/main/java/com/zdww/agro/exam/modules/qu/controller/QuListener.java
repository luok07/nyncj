package com.zdww.agro.exam.modules.qu.controller;

import com.alibaba.excel.context.AnalysisContext;
import com.zdww.agro.exam.core.exception.UtilException;
import com.zdww.agro.exam.core.utils.easyexcel.AbstractImportListener;
import com.zdww.agro.exam.modules.qu.dto.QuImportNewDTO;
import com.zdww.agro.exam.modules.qu.dto.export.QuExportDTO;
import com.zdww.agro.exam.modules.qu.service.QuService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.*;
import java.util.stream.Collectors;


/**
 * 有个很重要的点 DemoDataListener 不能被spring管理，要每次读取excel都要new,然后里面用到spring可以构造方法传进去
 */
@Slf4j
public class QuListener extends AbstractImportListener<QuImportNewDTO> {

    private final QuService baseService;
    private List<String> repoList;

    public QuListener(QuService baseService, String repoId) {
        this.baseService = baseService;
        this.repoList = Arrays.asList(repoId);
    }

    @Override
    protected QuImportNewDTO wrapDataIfNecessary(QuImportNewDTO data) {
        return data;
    }

    @Override
    protected boolean checkIfDataValid(QuImportNewDTO data) {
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
    protected void saveData(List<QuImportNewDTO> dataList) {
        log.info("{}条数据，开始存储数据库！", dataList.size());
        //需要优化为
        //dataList.forEach(qrCodeLabelDataNewService::updateQrCodeLabelDataNewByQrAndApplicationId);
        if (dataList != null && !dataList.isEmpty()) {
            Map<Object, List<QuImportNewDTO>> groupByNoMap = dataList.stream().collect(Collectors.groupingBy(QuImportNewDTO::getNo));
            if (groupByNoMap != null && !groupByNoMap.isEmpty()) {
                groupByNoMap.forEach((key, subList) -> {
//                    System.out.println(key);
                    String quType = "";
//                    String qContent = "";
//                    String aIsRight = "";
//                    String aContent = "";
                    List<String> quTypeList = subList.stream().map(QuImportNewDTO::getQuType).collect(Collectors.toList());
                    if (quTypeList != null && !quTypeList.isEmpty()) {
                        Set<String> quTypeSet = new HashSet<>(quTypeList);
                        if (quTypeSet.size() == 1) {
                            List<String> quTypeSetList = new ArrayList(quTypeSet);
                            quType = quTypeSetList.get(0);
                        } else {
                            throw new UtilException("导入失败：【题目序号】为" + key + "的试题数据有误！同一个【题目序号】只能对应【单选题】、【多选题】、【判断题】中的一种题型");
                        }
                    }
                    List<String> qContentList = subList.stream().map(QuImportNewDTO::getQContent).collect(Collectors.toList());
                    if (qContentList != null && !qContentList.isEmpty()) {
                        Set<String> qContentSet = new HashSet<>(qContentList);
                        if (qContentSet.size() > 1) {
                            throw new UtilException("导入失败：【题目序号】为" + key + "的试题数据有误！同一个【题目序号】只能对应同一道【题目内容】");
                        }
                    }
                    List<String> aIsRightList = subList.stream().map(QuImportNewDTO::getAIsRight).collect(Collectors.toList());
                    if (aIsRightList != null && !aIsRightList.isEmpty()) {
                        if ("单选题".equals(quType)) {
                            if(aIsRightList != null && !aIsRightList.isEmpty()) {
                                int yesNum = 0;
                                for (String s : aIsRightList) {
                                    if("是".equals(s)){
                                        yesNum += 1;
                                    }
                                }
                                if(yesNum>1){
                                    throw new UtilException("导入失败：【题目序号】为" + key + "的试题数据有误！【单选题】有且仅有一个正确选项");
                                }
                            }
                        } else if ("多选题".equals(quType)) {
                            if(aIsRightList != null && !aIsRightList.isEmpty()) {
                                int yesNum = 0;
                                for (String s : aIsRightList) {
                                    if("是".equals(s)){
                                        yesNum += 1;
                                    }
                                }
                                if(yesNum<2){
                                    throw new UtilException("导入失败：【题目序号】为" + key + "的试题数据有误！【多选题】至少有两个正确选项");
                                }
                            }
                        } else if ("判断题".equals(quType)) {
                            if(aIsRightList != null && !aIsRightList.isEmpty()) {
                                int yesNum = 0;
                                for (String s : aIsRightList) {
                                    if("是".equals(s)){
                                        yesNum += 1;
                                    }
                                }
                                if(yesNum>1){
                                    throw new UtilException("导入失败：【题目序号】为" + key + "的试题数据有误！【判断题】有且仅有一个正确选项");
                                }
                            }
                        }
                    }
                    List<String> aContentList = subList.stream().map(QuImportNewDTO::getAContent).collect(Collectors.toList());
                    if (aContentList != null && !aContentList.isEmpty()) {
                        Set<String> aContentSet = new HashSet<>(aContentList);
                        if (aContentSet.size() < subList.size()) {
                            throw new UtilException("导入失败：【题目序号】为" + key + "的试题数据有误！同一个【题目序号】的【选项内容】不能重复");
                        }
                    }
//                    System.out.println(quTypeList);
//                    System.out.println(qContentList);
//                    System.out.println(aIsRightList);
//                    System.out.println(aContentList);
                });
            }
            List<QuExportDTO> list = new ArrayList<>();
            for (QuImportNewDTO d : dataList) {
                QuExportDTO dto = new QuExportDTO();
                dto.setNo(d.getNo());
                dto.setQuType(d.getQuType());
                dto.setQContent(d.getQContent());
//                dto.setQAnalysis(d.getQAnalysis());
                dto.setRepoList(this.repoList);
                dto.setAIsRight(d.getAIsRight());
                dto.setAContent(d.getAContent());
//                dto.setAAnalysis(d.getAAnalysis());
                list.add(dto);
            }
            baseService.importExcelNew(list);
            log.info("存储数据库成功！");
        } else {
            log.info("0条数据，无需存储数据库！");
        }
    }

    @Override
    protected String validateFieldsAndShowMsg(QuImportNewDTO data, int rowNum) {
        rowNum = rowNum + 1;
        String no = data.getNo();
        String quType = data.getQuType();
        String qContent = data.getQContent();
//        String qAnalysis = data.getQAnalysis();
        String aIsRight = data.getAIsRight();
        String aContent = data.getAContent();
//        String aAnalysis = data.getAAnalysis();

        if (StringUtils.isAnyBlank(no)) {
            return "【单选、多选、判断题】第" + rowNum + "行【题目序号】不能为空！";
        } else {
            int noInt = Integer.parseInt(no);
            if (noInt < 1 || noInt > 9999) {
                return "【单选、多选、判断题】第" + rowNum + "行【题目序号】允许输入的字符长度范围是1~9999，请勿超出此范围！";
            }
        }

        if (StringUtils.isAnyBlank(quType)) {
            return "【单选、多选、判断题】第" + rowNum + "行【题目类型】不能为空！";
        } else {
            if (quType.length() != 3 || !("单选题".equals(quType) || "多选题".equals(quType) || "判断题".equals(quType))) {
                return "【单选、多选、判断题】第" + rowNum + "行【题目类型】只能选择[单选题]、[多选题]、[判断题]中的一种！";
            }
        }

        if (StringUtils.isAnyBlank(qContent)) {
            return "【单选、多选、判断题】第" + rowNum + "行【题目内容】不能为空！";
        } else {
            if (qContent.length() > 200) {
                return "【单选、多选、判断题】第" + rowNum + "行【题目内容】不能超过200个字！";
            }
        }

//        if (StringUtils.isAnyBlank(qAnalysis)) {
//            // 非必填可以为空
//        } else {
//            // 不为空时，长度最多500
//            if (qAnalysis.length() > 500) {
//                return "第" + rowNum + "行【题目解析】不能超过500个字！";
//            }
//        }

        if (StringUtils.isAnyBlank(aIsRight)) {
            return "【单选、多选、判断题】第" + rowNum + "行【是否正确项】不能为空！";
        } else {
            if (aIsRight.length() != 1 || !("是".equals(aIsRight) || "否".equals(aIsRight))) {
                return "【单选、多选、判断题】第" + rowNum + "行【是否正确项】只能选择[是]或[否]！";
            }
        }

        if (StringUtils.isAnyBlank(aContent)) {
            return "【单选、多选、判断题】第" + rowNum + "行【选项内容】不能为空！";
        } else {
            if (aContent.length() > 200) {
                return "【单选、多选、判断题】第" + rowNum + "行【选项内容】不能超过200个字！";
            }
        }

//        if (StringUtils.isAnyBlank(aAnalysis)) {
//            // 非必填可以为空
//        }else {
//            // 不为空时，长度最多500
//            if (aAnalysis.length() > 500) {
//                return "第" + rowNum + "行【选项解析】不能超过500个字！";
//            }
//        }

        return "success";
    }
}
