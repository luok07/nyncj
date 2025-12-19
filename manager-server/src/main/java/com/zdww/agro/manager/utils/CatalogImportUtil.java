package com.zdww.agro.manager.utils;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Pattern;

/**
 * @Author: lixr
 * @Date: 2018/9/8 12:05
 * @Description: 目录导入工具类
 */
public final class CatalogImportUtil {
    private static Logger logger = LoggerFactory.getLogger(CatalogImportUtil.class);
    /**
     * 创建Workbook对象
     * @param multiFile
     * @return
     * @throws Exception
     */
    public static Workbook createWorkbook(MultipartFile multiFile) throws Exception {
        Workbook workbook;
        try {
            workbook = new HSSFWorkbook(new POIFSFileSystem(multiFile.getInputStream()));
            logger.info("针对Excel2003以前的版本创建HSSFWorkbook对象");
        } catch (Exception ex) {
            workbook = new XSSFWorkbook(multiFile.getInputStream());
            logger.info("针对Excel2007版本创建XSSFWorkbook对象");
        }
        return workbook;
    }

    /**
     * 根据Cell类型设置数据
     * @param cell
     * @return
     */
    public static String getCellFormatValue(Cell cell) {
        String cellValue = "";
        if (cell != null && cell.getCellTypeEnum() != CellType.BLANK) {
            CellType cellType = cell.getCellTypeEnum();
            // 判断当前Cell的Type
            if (cellType == CellType.NUMERIC) {
                // 数字
                cellValue = String.valueOf(cell.getNumericCellValue());
                cellValue = cellValue.substring(0,cellValue.lastIndexOf("."));
            } else if (cellType == CellType.FORMULA) {
                // 公式
                // 判断当前的cell是否为Date
                if (DateUtil.isCellDateFormatted(cell)) {
                    Date date = cell.getDateCellValue();
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    cellValue = sdf.format(date);
                }
                // 如果是纯数字
                else {
                    // 取得当前Cell的数值
                    cellValue = String.valueOf(cell.getNumericCellValue());
                    cellValue = cellValue.substring(0,cellValue.lastIndexOf("."));
                }
            } else if (cellType == CellType.STRING) {
                // 取得当前的Cell字符串
                cellValue = cell.getRichStringCellValue().getString();
            } else {
                cellValue = " ";
            }
        } else {
            cellValue = " ";
        }
        return cellValue;
    }

    /**
     * excel单元格数据存放到map
     * @param content
     * @return
     */
    public static List<Map<String, Object>> dealExcelData(Map<Integer,String> content) {
        List<Map<String, Object>> excelDataList = new ArrayList<>();
        try {
            // content数据 1---第一行数据  2----第二行数据 ...
            for (Integer in : content.keySet()) {
                Map<String, Object> reaMap = new HashMap<>(16);
                String cellValue = content.get(in);
                String[] cells = cellValue.split("--");
                // 目录名称
                reaMap.put("catalogName", cells[0]);
                // 目录简称
                reaMap.put("catalogShortName", cells[1]);
                // 目录摘要
                reaMap.put("catalogSummary", cells[2]);
                // 元数据分类
                reaMap.put("metadataTypeName", cells[3]);
                // 元数据名称
                reaMap.put("metadataName", cells[4]);
                // 表字段名称
                reaMap.put("fieldName", cells[5]);
                // 数据类型
                reaMap.put("dataType", cells[6]);
                // 数据长度
                reaMap.put("dataLength", cells[7]);
                // 字段排序
                reaMap.put("sort", cells[8]);

                // 表字段示例
                reaMap.put("fieldDescribe", cells[9]);
                // 机构名称
                reaMap.put("mechanismName", cells[10]);
                // 目录共享类型
                reaMap.put("catalogSharedType", cells[11]);
                // 目录共享条件
                reaMap.put("shareCondition", cells[12]);
                // 目录共享方式分类
                reaMap.put("shareModeType", cells[13]);
                // 目录共享方式类型
                reaMap.put("shareMode", cells[14]);
                // 目录是否向社会开放
                reaMap.put("openSociety", cells[15]);

                // 目录开放条件
                reaMap.put("openCondition", cells[16]);
                // 目录开放说明
                reaMap.put("openDescription", cells[17]);
                // 目录更新更新频度
                reaMap.put("updateFrequency", cells[18]);
                // 文件资源大类型
                reaMap.put("fileResourceType", cells[19]);
                // 文件资源小类型
                reaMap.put("fileResourceMiniType", cells[20]);
                // 目录更新时间
                reaMap.put("updateTime", cells[21]);
                // 业务分类
                reaMap.put("businessCategory", cells[22]);
                // 业务分类
                reaMap.put("businessCategoryName", cells[23]);

                // 主题名称
                reaMap.put("themeName", cells[24]);
                // 系统名称
                reaMap.put("systemName", cells[25]);
                // 数据库连接名称
                reaMap.put("databaseName", cells[26]);
                // 数据库IP地址
                reaMap.put("ipAddress", cells[27]);
                // 数据库类型
                reaMap.put("databaseType", cells[28]);
                // 目录分类名称
                reaMap.put("catalogTypeName", cells[29]);
                // 数据库表名称
                reaMap.put("tableName", cells[30]);
                excelDataList.add(reaMap);
            }
        } catch (Exception e) {
            logger.error("excel单元格数据存放到map异常：" + e.getMessage());
        }
        return excelDataList;
    }

    /**
     * 数据库类型转换
     * @param dataType
     * @return
     */
    public static String switchDataType(String dataType) {
        String type = "";
        try {
            switch (dataType) {
                case "字符串型C" :
                    type = "zfc";
                    break;
                case "日期型D" :
                    type = "zfc";
                    break;
                case "日期时间型T" :
                    type = "zfc";
                    break;
                case "逻辑型L" :
                    type = "zf";
                    break;
                case "备注型M" :
                    type = "wb";
                    break;
                case "通用型G" :
                    type = "zfc";
                    break;
                case "双精度型B" :
                    type = "fds";
                    break;
                case "整型I" :
                    type = "zs";
                    break;
                case "浮点型F" :
                    type = "fds";
                    break;
                case "二进制blob" :
                    type = "wb";
                    break;
                case "长文本text" :
                    type = "wb";
                    break;
                default:
                    logger.info("未知的数据类型");
            }
        } catch (Exception e) {
            logger.error("数据库类型转换异常：" + e.getMessage());
        }
        return type;
    }

    /**
     * 目录更新频度转换
     * @param updateFrequency
     * @return
     */
    public static String switchUpdateFrequency(String updateFrequency){
        String frequency = "";
        try {
            switch (updateFrequency) {
                case "实时" :
                    frequency = "1";
                    break;
                case "每日" :
                    frequency = "2";
                    break;
                case "每3日" :
                    frequency = "3";
                    break;
                case "每5日" :
                    frequency = "4";
                    break;
                case "每周" :
                    frequency = "5";
                    break;
                case "每月" :
                    frequency = "6";
                    break;
                case "每季" :
                    frequency = "7";
                    break;
                case "每半年" :
                    frequency = "8";
                    break;
                case "每年" :
                    frequency = "9";
                    break;
                default:
                    logger.info("未知的更新频度");
            }
        } catch (Exception e) {
            logger.error("目录更新频度转换异常：" + e.getMessage());
        }
        return frequency;
    }

    /**
     * 目录文件类型转换
     * @param fileResourceType
     * @return
     */
    public static String switchResourceType(String fileResourceType) {
        String resourceType = "";
        try {
            switch (fileResourceType) {
                case "电子文件" :
                    resourceType = "d3b495edaf2411e882ee005056c00001";
                    break;
                case "电子表格" :
                    resourceType = "b85af445af2511e882ee005056c00001";
                    break;
                case "数据库" :
                    resourceType = "91756aefaf2711e882ee005056c00001";
                    break;
                case "图形图像" :
                    resourceType = "68ffcb16af2911e882ee005056c00001";
                    break;
                case "流媒体" :
                    resourceType = "ac9e4e37af2911e882ee005056c00001";
                    break;
                case "自描述格式" :
                    resourceType = "d3b4c691af2911e882ee005056c00001";
                    break;
                default:
                    logger.info("未知的目录文件类型");
            }
        } catch (Exception e) {
            logger.error("目录文件类型转换异常：" + e.getMessage());
        }
        return resourceType;
    }

    /**
     * 生成导入批次号
     * @return
     */
    public static String createBatchNum() {
        String batchNum = "";
        try {
            Date curr = new Date();
            SimpleDateFormat formatter  = new SimpleDateFormat("yyyyMMdd");
            String currentDate = formatter.format(curr);
            String fourNum = RandomStringUtils.randomNumeric(4);
            batchNum = currentDate + fourNum;
        } catch (Exception e) {
            logger.error("生成导入批次号异常：" + e.getMessage());
        }
        return batchNum;
    }

    /**
     * 浮点数长度格式校验
     * @param value
     */
    public static String decimalDataCheck(String value) {
        final String returnMsg = "必须为m,n的格式(英文逗号)，m、n都为整数，(1<= m <= 15),(0<= n <= 2)且(n+1 <= m)";
        String msg = "";
        try {
            int index = value.indexOf(",");
            if (index != -1) {
                String pre = value.substring(0, index);
                String suffix = value.substring(index + 1);
                String patternPre = "^([1-9]|(1[0-5]))$";
                String patternSuffix = "^([0-2])$";
                if ((!Pattern.matches(patternPre, pre)) || (!Pattern.matches(patternSuffix, suffix)) || ((Integer.parseInt(suffix) + 1) > (Integer.parseInt(pre)))) {
                    msg = returnMsg;
                }
            } else {
                msg = returnMsg;
            }
        } catch (Exception e) {
            logger.info("浮点数长度格式校验异常：" + e.getMessage());
        }
        return msg;
    }

    /**
     * 判断是否为整数
     * @param s
     * @return
     */
    public final static boolean isNumeric(String s) {
        if (s != null && !"".equals(s.trim())) {
            return s.matches("^[0-9]*$");
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        String random = RandomStringUtils.randomNumeric(4);
        System.out.println(random);
    }
}
