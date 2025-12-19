package com.zdww.agro.manager.dto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @author rongpengfei
 */
@Data
@EqualsAndHashCode()
public class ServiceApiDTO implements Serializable {

    private String apiCode;

    private String apiType;


    private String apiTypeName;

    private String appName;

    private String businessArea;


    private String cacheConfigJson;

    private String cataId;

    private String contact;
    private String createAt;
    private String createTime;
    private String delStatus;
    private String departmentName;
    private String deptCodePath;
    private String deptId;
    private String deptLevel;
    private String deptmentId;
    private String description;
    private String documentUrl;
    private String externalBusinessId;
    private String failedTemplate;
    private String filePath;
    private String filters;
    private String id;
    private String ids;
    private String innerAgreement;
    private String innerMethod;
    private String innerResultType;
    private String innerTimeout;
    private String innerUrl;
    private String isEncryption;
    private String level;
    private String name;
    private String nationCode;
    private String openAgreement;
    private String openPath;
    private String phone;
    private String planOffStatus;
    private String planOffTime;
    private String predicates;
    private String resource;
    private String resourceValue;
    private String rowId;
    private String serviceApiParameters;
    private String serviceCode;
    private String serviceName;
    private String status;
    private String successTemplate;
    private String testIdentification;
    private String unifiedAuth;
    private String unit;
    private String updateAt;
    private String updateTime;
    private String version;
}
