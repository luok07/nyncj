package com.zdww.agro.fileCenter.core.utils;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/31 8:46
 */
public class UpLoadConstant {
    private  final static  String uploading="Uploading:";



    private  final  static String file=uploading+"file:";

    //记录当前文件上传了多少片
    public   final static  String uploadChunkNum=file+"chunkNum:";

    //当前文件上传到fastdfs路径
    public final static String fastDfsPath=file+"fastDfsPath:";




    //默认分组
    public final static  String DEFAULT_GROUP = "group1";
}
