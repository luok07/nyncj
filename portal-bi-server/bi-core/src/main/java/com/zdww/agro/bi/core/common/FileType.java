package com.zdww.agro.bi.core.common;

import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;

public enum FileType {
    /** 文件类型： 名称、最小大小、最大大小；单位为BYTE */
    IMG("img",1024,2097152,"图片"),
    DASHBOARD("dashboard",204800,4194304,"仪表盘"),
    ICON("icon",0,2097152,"图标"),
    VIDEO("video",1024,104857600,"视频"),
    AUDIO("audio",1024,104857600,"音频"),
    FILE("file",0,104857600,"文件"),
    ;

    /**
     * 通过名称获取类型
     * @param name 名称
     * @return 文件类型
     */
    public static FileType getType(String name) {
        if (name == null) {
            return FILE;
        }
        return Arrays.stream(FileType.values()).filter(type -> StringUtils.equals(name, type.getName())).findFirst().orElse(FILE);
    }

    /** 名称 */
    private String name;
    /** 描述 */
    @SuppressWarnings("unused")
	private String desc;
    /** 最小大小 */
    private int min;
    /** 最大大小 */
    private int max;

    FileType(String name, int min, int max,String desc) {
        this.name = name;
        this.desc = desc;
        this.min = min;
        this.max = max;
    }

    public String getName() {
        return name;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

}
