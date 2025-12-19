package com.zdww.agro.manager.model;

import java.util.List;

/**
 * 菜单实体
 *
 * @author lixr
 */
public class SysMenu {
    /**
     * 菜单ID
     */
    private String menuId;
    /**
     * 对接系统菜单ID
     */
    private String functionId;
    /**
     * 父菜单主键
     */
    private String parentMenuId;
    /**
     * 菜单名称
     */
    private String menuName;
    /**
     * 菜单地址
     */
    private String menuUrl;
    /**
     * 菜单图片
     */
    private String menuImg;
    /**
     * 0无效1有效'
     */
    private String menuState;
    /**
     * 是否是树节点：0否，1是
     */
    private String isTreenode;
    /**
     * 0 系统 1其他
     */
    private String menuType;
    /**
     * 排序
     */
    private int menuSeq;
    /**
     * 所属平台ID
     */
    private String platformId;
    /**
     * 所属应用ID
     */
    private String applicationId;
    /**
     * 所属父级菜单
     */
    private String parentMenu;
    /**
     * 所属父级菜单
     */
    private String menuIcon;

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    /**
     * 应用名称
     */
    private String appName;

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    private  String appCode;

    /**
     *平台实体
     */
    private SysPlatformInfo sysPlatformInfo;

    public SysPlatformInfo getSysPlatformInfo() {
        return sysPlatformInfo;
    }

    public void setSysPlatformInfo(SysPlatformInfo sysPlatformInfo) {
        this.sysPlatformInfo = sysPlatformInfo;
    }

    /**
     * 二级菜单
     */
    List<SysMenu> children;

    /**
     * 更新时间
     */
    private String createTime;

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public String getParentMenuId() {
        return parentMenuId;
    }

    public void setParentMenuId(String parentMenuId) {
        this.parentMenuId = parentMenuId;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public String getMenuUrl() {
        return menuUrl;
    }

    public void setMenuUrl(String menuUrl) {
        this.menuUrl = menuUrl;
    }

    public String getMenuImg() {
        return menuImg;
    }

    public void setMenuImg(String menuImg) {
        this.menuImg = menuImg;
    }

    public String getMenuState() {
        return menuState;
    }

    public void setMenuState(String menuState) {
        this.menuState = menuState;
    }

    public String getIsTreenode() {
        return isTreenode;
    }

    public void setIsTreenode(String isTreenode) {
        this.isTreenode = isTreenode;
    }

    public String getMenuType() {
        return menuType;
    }

    public void setMenuType(String menuType) {
        this.menuType = menuType;
    }

    public int getMenuSeq() {
        return menuSeq;
    }

    public void setMenuSeq(int menuSeq) {
        this.menuSeq = menuSeq;
    }

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public List<SysMenu> getChildren() {
        return children;
    }

    public void setChildren(List<SysMenu> children) {
        this.children = children;
    }
    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getParentMenu() {
        return parentMenu;
    }

    public void setParentMenu(String parentMenu) {
        this.parentMenu = parentMenu;
    }

    public String getMenuIcon() {
        return menuIcon;
    }

    public void setMenuIcon(String menuIcon) {
        this.menuIcon = menuIcon;
    }

    public String getFunctionId() {
        return functionId;
    }

    public void setFunctionId(String functionId) {
        this.functionId = functionId;
    }

    @Override
    public String toString() {
        return "SysMenu{" +
                "menuId='" + menuId + '\'' +
                ", parentMenuId='" + parentMenuId + '\'' +
                ", menuName='" + menuName + '\'' +
                ", menuUrl='" + menuUrl + '\'' +
                ", menuImg='" + menuImg + '\'' +
                ", menuState='" + menuState + '\'' +
                ", isTreenode='" + isTreenode + '\'' +
                ", menuType='" + menuType + '\'' +
                ", menuSeq=" + menuSeq +
                ", platformId='" + platformId + '\'' +
                ", children=" + children +
                '}';
    }
}
