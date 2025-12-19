package com.zdww.agro.exam.core.api.controller;


import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.zdww.agro.exam.core.api.ApiError;
import com.zdww.agro.exam.core.api.ApiRest;
import com.zdww.agro.exam.core.exception.ServiceException;
import com.zdww.agro.exam.core.utils.easyexcel.BaseEntity;
import com.zdww.agro.exam.core.utils.easyexcel.TemplateExportConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.CollectionUtils;

import javax.servlet.http.HttpServletResponse;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

/**
 * 基础控制器
 * @author Dav
 */
@Slf4j
public class BaseController {

    /**
     * 成功默认消息
     */
    private static final Integer CODE_SUCCESS = 0;
    private static final String MSG_SUCCESS = "操作成功！";

    /**
     * 失败默认消息
     */
    private static final Integer CODE_FAILURE = 1;
    private static final String MSG_FAILURE = "请求失败！";


    /**
     * 完成消息构造
     * @param code
     * @param message
     * @param data
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> message(Integer code, String message, T data){
        ApiRest<T> response = new ApiRest<>();
        response.setCode(code);
        response.setMsg(message);
        if(data!=null) {
            response.setData(data);
        }
        return response;
    }

    /**
     * 请求成功空数据
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> success(){
        return message(0, "请求成功！", null);
    }



    /**
     * 请求成功，通用代码
     * @param message
     * @param data
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> success(String message, T data){
        return message(CODE_SUCCESS, message, data);
    }


    /**
     * 请求成功，仅内容
     * @param data
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> success(T data){
        return message(CODE_SUCCESS, MSG_SUCCESS, data);
    }


    /**
     * 请求失败，完整构造
     * @param code
     * @param message
     * @param data
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> failure(Integer code, String message, T data){
        return message(code, message, data);
    }

    /**
     * 请求失败，消息和内容
     * @param message
     * @param data
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> failure(String message, T data){
        return message(CODE_FAILURE, message, data);
    }

    /**
     * 请求失败，消息
     * @param message
     * @return
     */
    protected <T> ApiRest<T> failure(String message){
        return message(CODE_FAILURE, message, null);
    }

    /**
     * 请求失败，仅内容
     * @param data
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> failure(T data){
        return message(CODE_FAILURE, MSG_FAILURE, data);
    }


    /**
     * 请求失败，仅内容
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> failure(){
        return message(CODE_FAILURE, MSG_FAILURE, null);
    }



    /**
     * 请求失败，仅内容
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> failure(ApiError error, T data){
        return message(error.getCode(), error.msg, data);
    }



    /**
     * 请求失败，仅内容
     * @param ex
     * @param <T>
     * @return
     */
    protected <T> ApiRest<T> failure(ServiceException ex){
        ApiRest<T> apiRest = message(ex.getCode(), ex.getMsg(), null);
        return apiRest;
    }

    /**
     * 从模板文件导出excel数据
     * @param templateExportConfig 导出配置
     * @param <T> 数据实体
     * @throws FileNotFoundException 模板文件不存在
     */
    protected <T extends BaseEntity> void exportExcelFromTemplate(TemplateExportConfig<T> templateExportConfig) throws FileNotFoundException {
        configResponse(templateExportConfig.getResponse(), templateExportConfig.getFileName());
        fillExportDataIndex(templateExportConfig.getDataList());
        // 方案1
        try (ExcelWriter excelWriter = EasyExcel.write(templateExportConfig.getResponse().getOutputStream()).withTemplate(new ClassPathResource(templateExportConfig.getTemplatePath()).getInputStream()).build()) {
            WriteSheet writeSheet = EasyExcel.writerSheet().build();
            // 直接写入数据
            excelWriter.fill(templateExportConfig.getDataList(), writeSheet);
            if(!CollectionUtils.isEmpty(templateExportConfig.getHeaderMap())){
                excelWriter.fill(templateExportConfig.getHeaderMap(), writeSheet);
            }
//            // list 后面还有个统计 想办法手动写入
//            // 这里偷懒直接用list 也可以用对象
//            List<List<String>> totalListList = ListUtils.newArrayList();
//            List<String> totalList = ListUtils.newArrayList();
//            totalListList.add(totalList);
//            totalList.add(null);
//            totalList.add(null);
//            totalList.add(null);
//            // 第四列
//            totalList.add("统计:1000");
//            // 这里是write 别和fill 搞错了
            if(!CollectionUtils.isEmpty(templateExportConfig.getSummary())){
                excelWriter.write(templateExportConfig.getSummary(), writeSheet);
            }
            // 总体上写法比较复杂 但是也没有想到好的版本 异步的去写入excel 不支持行的删除和移动，也不支持备注这种的写入，所以也排除了可以
            // 新建一个 然后一点点复制过来的方案，最后导致list需要新增行的时候，后面的列的数据没法后移，后续会继续想想解决方案

        } catch (IOException e) {
            log.error(e.getMessage(),e);
        }
    }

    protected void configResponse(HttpServletResponse response, String fileName) {
        // 这里注意 有同学反应使用swagger 会导致各种问题，请直接用浏览器或者用postman
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
    }

    protected String encodeFileName(String rawName) throws UnsupportedEncodingException {
        return URLEncoder.encode(rawName, "UTF-8").replaceAll("\\+", "%20");
    }

    protected int exportDataIndexStart(){
        return 1;
    }
    protected <T extends BaseEntity> void fillExportDataIndex(List<T> dataList){
        if(!CollectionUtils.isEmpty(dataList)){
            int start=exportDataIndexStart();
            for (int i=0;i<dataList.size();i++){
                dataList.get(i).setIndex(start+i);
            }
        }
    }
}
