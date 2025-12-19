package com.zdww.agro.manager.dto;

/**
 * @author lixr
 */
public class SysOperator {
    /**
     * 操作
     */
    private String operatorId;
    /**
     * 菜单ID
     */
    private String menuId;
    /**
     * 菜单实体
     */
    private SysMenu sysMenu;
    /**
     * 操作名称
     */
    private String operatorName;
    /**
     * 操作的名称地址
     */
    private String operatorUrl;
    /**
     * 操作按钮类型
     */
    private String operatorBtnType;
    /**
     * 操作排序
     */
    private int operatorLevel;
    /**
     * 状态：0无效1有效
     */
    private String operatorState;
    /**
     * 操作类型
     */
    private String operatorType;
    /**
     * 标签页
     */
    private String tabIndex;
    /**
     * 更新时间
     */
    private String updateTime;
    /**
     * 操作按钮图标
     */
    private String operatorIcon;
    /**
     * 行内按钮边框样式
     */
    private String operatorBtnStyle;

    public String getOperatorBtnType() {
        return operatorBtnType;
    }

    public void setOperatorBtnType(String operatorBtnType) {
        this.operatorBtnType = operatorBtnType;
    }

    public String getOperatorIcon() {
        return operatorIcon;
    }

    public void setOperatorIcon(String operatorIcon) {
        this.operatorIcon = operatorIcon;
    }

    public String getOperatorBtnStyle() {
        return operatorBtnStyle;
    }

    public void setOperatorBtnStyle(String operatorBtnStyle) {
        this.operatorBtnStyle = operatorBtnStyle;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(String operatorId) {
        this.operatorId = operatorId;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public SysMenu getSysMenu() {
        return sysMenu;
    }

    public void setSysMenu(SysMenu sysMenu) {
        this.sysMenu = sysMenu;
    }

    public String getOperatorName() {
        return operatorName;
    }

    public void setOperatorName(String operatorName) {
        this.operatorName = operatorName;
    }

    public String getOperatorUrl() {
        return operatorUrl;
    }

    public void setOperatorUrl(String operatorUrl) {
        this.operatorUrl = operatorUrl;
    }


    public int getOperatorLevel() {
        return operatorLevel;
    }

    public void setOperatorLevel(int operatorLevel) {
        this.operatorLevel = operatorLevel;
    }

    public String getOperatorState() {
        return operatorState;
    }

    public void setOperatorState(String operatorState) {
        this.operatorState = operatorState;
    }

    public String getOperatorType() {
        return operatorType;
    }

    public void setOperatorType(String operatorType) {
        this.operatorType = operatorType;
    }

    public String getTabIndex() {
        return tabIndex;
    }

    public void setTabIndex(String tabIndex) {
        this.tabIndex = tabIndex;
    }

    @Override
    public String toString() {
        return "SysOperator{" +
                "operatorId='" + operatorId + '\'' +
                ", menuId='" + menuId + '\'' +
                ", sysMenu=" + sysMenu +
                ", operatorName='" + operatorName + '\'' +
                ", operatorUrl='" + operatorUrl + '\'' +
                ", operatorLevel=" + operatorLevel +
                ", operatorState='" + operatorState + '\'' +
                ", operatorType='" + operatorType + '\'' +
                ", tabIndex='" + tabIndex + '\'' +
                '}';
    }
}
