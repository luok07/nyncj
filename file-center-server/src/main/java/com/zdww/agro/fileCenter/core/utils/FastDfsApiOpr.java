package com.zdww.agro.fileCenter.core.utils;

import org.csource.fastdfs.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.math.BigDecimal;

public class FastDfsApiOpr {
    private static ch.qos.logback.classic.Logger logger;
    public static String CONF_FILENAME  = "fast_client.conf";//FastDfsApiOpr.class.getClassLoader().getResource("fast_client.conf").getFile();

    /**
     * 上传文件
     */
    public static  String upload(String path,String extName) {
        try {
            ClientGlobal.init(CONF_FILENAME);
            TrackerClient tracker = new TrackerClient();
            TrackerServer trackerServer = tracker.getConnection();
            StorageServer storageServer = null;
            StorageClient storageClient = new StorageClient(trackerServer, storageServer);
            String fileIds[] = storageClient.upload_file(path, extName,null);
            System.out.println(fileIds.length);
            System.out.println("组名：" + fileIds[0]);
            System.out.println("路径: " + fileIds[1]);
            return  "/"+fileIds[0]+"/"+fileIds[1];
        } catch (Exception e) {
            logger.info("[文件上传异常]" + ExceptionUtil.getExceptionMessage(e));
            return  null;
        }
    }

    /**
     * 下载文件
     */
    public static byte[] download(String groupName,String fileName) {
        try {
            ClientGlobal.init(CONF_FILENAME);
            TrackerClient tracker = new TrackerClient();
            TrackerServer trackerServer = tracker.getConnection();
            StorageServer storageServer = null;
            StorageClient storageClient = new StorageClient(trackerServer, storageServer);
            byte[] b = storageClient.download_file(groupName, fileName);
            return  b;
        } catch (Exception e) {
            logger.info("[文件下载异常]" + ExceptionUtil.getExceptionMessage(e));
            return  null;
        }
    }

    /**
     * 删除文件
     */
    public static int  delete(String groupName,String fileName){
        try {
            ClientGlobal.init(CONF_FILENAME);
            TrackerClient tracker = new TrackerClient();
            TrackerServer trackerServer = tracker.getConnection();
            StorageServer storageServer = null;
            StorageClient storageClient = new StorageClient(trackerServer, storageServer);
            int i = storageClient.delete_file(groupName,fileName);
            System.out.println( i==0 ? "删除成功" : "删除失败:"+i);
            return i;
        } catch (Exception e) {
            throw  new RuntimeException("[删除异常]"+e.getMessage());
        }
    }


    /**
     * MultipartFile 转 File
     *
     * @param file
     * @throws Exception
     */
    public static File multipartFileToFile(MultipartFile file) throws Exception {

        File toFile = null;
        if (file.equals("") || file.getSize() <= 0) {
            file = null;
        } else {
            InputStream ins = null;
            ins = file.getInputStream();
            toFile = new File(file.getOriginalFilename());
            inputStreamToFile(ins, toFile);
            ins.close();
        }
        return toFile;
    }

    //获取流文件
    private static void inputStreamToFile(InputStream ins, File file) {
        OutputStream fileOs = null;
        try {
            fileOs = new FileOutputStream(file);
            int bytesRead = 0;
            byte[] buffer = new byte[8192];
            while ((bytesRead = ins.read(buffer, 0, 8192)) != -1) {
                fileOs.write(buffer, 0, bytesRead);
            }
            if(fileOs !=null){
                fileOs.close();
            }
            if(ins !=null){
                ins.close();
            }
        } catch (Exception e) {
            logger.info("[获取文件流异常]" + ExceptionUtil.getExceptionMessage(e));
        }finally {
            try{
                if(fileOs != null){
                    fileOs.close();
                }
            }catch (IOException e1){
                logger.info("流关闭异常",e1);
            }
        }
    }

    /**
     * 删除本地临时文件
     * @param file
     */
    public static void delteTempFile(File file) {
        if (file != null) {
            File del = new File(file.toURI());
            del.delete();
        }
    }
    /**
     * 判断文件大小
     *
     * @param len
     *            文件长度
     * @param size
     *            限制大小
     * @return
     */
    public static boolean checkFileSize(Long len, Double size) {
        long mb = 1024 * 1024;
        size=size*mb;
        BigDecimal b=new BigDecimal(len);
        Double doubleValue=b.setScale(2,   BigDecimal.ROUND_HALF_UP).doubleValue();
        if(len>size){
            return false;
        }
        return true;
    }

}
