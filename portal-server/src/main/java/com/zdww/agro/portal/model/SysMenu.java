package com.zdww.agro.portal.model;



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
     * 更新时间
     */
    private String updateTime;
    /**
     * 所属应用Code
     */
    private String appCode;
    /**
     * 图标
     */
    private String menuIcon;
    /**
     * 门户快速访问应用下菜单状态：1：有效；0：无效
     */
    private String menuStatePortal;

    public SysMenu() {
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

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getAppCode() {
        return appCode;
    }

    public void setAppCode(String appCode) {
        this.appCode = appCode;
    }

    public String getMenuIcon() {
        return menuIcon;
    }

    public void setMenuIcon(String menuIcon) {
        this.menuIcon = menuIcon;
    }

    public String getMenuStatePortal() {
        return menuStatePortal;
    }

    public void setMenuStatePortal(String menuStatePortal) {
        this.menuStatePortal = menuStatePortal;
    }
}
