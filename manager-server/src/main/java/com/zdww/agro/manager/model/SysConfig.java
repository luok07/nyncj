package com.zdww.agro.manager.model;

/**
 * Created by yj on 2018/4/11.
 * @author yj
 */
public class SysConfig {
    /**
     * 主键
     */
    private String configId;

    /**
     * 页面配置描述
     */
    private String pageConfigDescription;

    /**
     * 文件ID
     */
    private String fileId;

    /**
     * 平台ID
     */
    private String platformId;

    /**
     * 状态
     */
    private String state;

    /**
     * 创建时间
     */
    private String createTime;

    /**
     * 参数类型ID
     */
    private String paraTypeId;

    /**
     * 参数ID
     */
    private String paraId;

    /**
     * 参数编码
     */
    private String paraCode;

    public SysConfig() {
    }

    public SysConfig(String configId, String pageConfigDescription, String fileId, String platformId, String state, String createTime, String paraTypeId, String paraId, String paraCode) {
        this.configId = configId;
        this.pageConfigDescription = pageConfigDescription;
        this.fileId = fileId;
        this.platformId = platformId;
        this.state = state;
        this.createTime = createTime;
        this.paraTypeId = paraTypeId;
        this.paraId = paraId;
        this.paraCode = paraCode;
    }

    public String getConfigId() {
        return configId;
    }

    public void setConfigId(String configId) {
        this.configId = configId;
    }

    public String getPageConfigDescription() {
        return pageConfigDescription;
    }

    public void setPageConfigDescription(String pageConfigDescription) {
        this.pageConfigDescription = pageConfigDescription;
    }

    public String getFileId() {
        return fileId;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getParaTypeId() {
        return paraTypeId;
    }

    public void setParaTypeId(String paraTypeId) {
        this.paraTypeId = paraTypeId;
    }

    public String getParaId() {
        return paraId;
    }

    public void setParaId(String paraId) {
        this.paraId = paraId;
    }

    public String getParaCode() {
        return paraCode;
    }

    public void setParaCode(String paraCode) {
        this.paraCode = paraCode;
    }
}
