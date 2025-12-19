package com.zdww.agro.exam.core.utils.easyexcel;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

@Builder
@Getter
@Setter
public class TemplateExportConfig<T extends BaseEntity> {
    private final String templatePath;
    private final HttpServletResponse response;
    private final String fileName;
    private final List<T> dataList;
    private final Map<String, Object> headerMap;
    private final List<List<String>> summary;

    public TemplateExportConfig(String templatePath, HttpServletResponse response, String fileName, List<T> dataList, Map<String, Object> headerMap, List<List<String>> summary) {
        this.templatePath = templatePath;
        this.response = response;
        this.fileName = fileName;
        this.dataList = dataList;
        this.headerMap = headerMap;
        this.summary = summary;
    }

    public String getTemplatePath() {
        return templatePath;
    }

    public HttpServletResponse getResponse() {
        return response;
    }

    public String getFileName() {
        return fileName;
    }

    public List<T> getDataList() {
        return dataList;
    }

    public Map<String, Object> getHeaderMap() {
        return headerMap;
    }

    public List<List<String>> getSummary() {
        return summary;
    }
}
