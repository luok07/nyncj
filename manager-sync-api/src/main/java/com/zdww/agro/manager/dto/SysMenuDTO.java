package com.zdww.agro.manager.dto;

/**
 * @ClassName SysMenuDTO
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/26
 * @Version V1.0
 **/

public class SysMenuDTO {

    private String component;
    private String createAt;
    private String createTime;
    private String delFlag;
    private String icon;
    private String menuId;
    private String method;
    private String name;
    private String parentId;
    private String path;
    private String permission;
    private String sort;
    private String sysRole;
    private String type;
    private String updateAt;
    private String updateTime;
    private String url;

    public String getComponent() {
        return component;
    }

    public void setComponent(String component) {
        this.component = component;
    }

    public String getCreateAt() {
        return createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getParentId() {
        return parentId;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getPermission() {
        return permission;
    }

    public void setPermission(String permission) {
        this.permission = permission;
    }

    public String getSort() {
        return sort;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }

    public String getSysRole() {
        return sysRole;
    }

    public void setSysRole(String sysRole) {
        this.sysRole = sysRole;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(String updateAt) {
        this.updateAt = updateAt;
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        return "SysMenuDTO{" +
                "component='" + component + '\'' +
                ", createAt='" + createAt + '\'' +
                ", createTime='" + createTime + '\'' +
                ", delFlag='" + delFlag + '\'' +
                ", icon='" + icon + '\'' +
                ", menuId='" + menuId + '\'' +
                ", method='" + method + '\'' +
                ", name='" + name + '\'' +
                ", parentId='" + parentId + '\'' +
                ", path='" + path + '\'' +
                ", permission='" + permission + '\'' +
                ", sort='" + sort + '\'' +
                ", sysRole='" + sysRole + '\'' +
                ", type='" + type + '\'' +
                ", updateAt='" + updateAt + '\'' +
                ", updateTime='" + updateTime + '\'' +
                ", url='" + url + '\'' +
                '}';
    }
}
