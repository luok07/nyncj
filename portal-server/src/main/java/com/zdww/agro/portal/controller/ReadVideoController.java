package com.zdww.agro.portal.controller;

import com.zdww.agro.portal.model.PageResult;
import com.zdww.agro.portal.model.SysMessage;
import com.zdww.agro.portal.model.Video;
import com.zdww.agro.portal.service.VideoService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@RestController
@RequestMapping("/video")
public class ReadVideoController {

    private OkHttpClient client = new OkHttpClient();
    private Logger logger = LoggerFactory.getLogger(ReadVideoController.class);

    @Autowired
    private VideoService videoService;

    @GetMapping(value = "/videoPage")
    @ApiOperation("查询消息视频列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "int"),
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "int"),
            @ApiImplicitParam(name = "fileName", value = "fileName", required = true, paramType = "String"),
            @ApiImplicitParam(name = "videoType", value = "videoType", required = true, paramType = "String"),
            @ApiImplicitParam(name = "preType", value = "preType", required = true, paramType = "String")
    })
    public PageResult videoPage(@RequestParam("page")int page, @RequestParam("pageSize")int pageSize,@RequestParam("fileName")String fileName,@RequestParam("videoType")String videoType,@RequestParam("preType")String preType){
        PageResult pageResult = new PageResult();
        try{
            pageResult.setData(videoService.videoPage(preType,videoType,fileName,page*pageSize,pageSize));
            List<Video> videos = videoService.videoPage(preType,videoType,fileName,0,0);
            pageResult.setTotalCount(videos.size());
        }catch (Exception e){
            logger.error("查询消息视频列表异常：" + e.getMessage());
        }
        return pageResult;
    }

    @GetMapping("/getVideo")
    public void getVideo(HttpServletResponse response, String fileName) {
        File file = new File("/u01/video/" + fileName + ".mp4");
        //File file = new File("/app/video/" + fileName + ".mp4");
        ServletOutputStream out=null;
        BufferedInputStream buf = null;
        FileInputStream instream = null;
        try {
            instream=new FileInputStream(file);
            byte[] b=new byte[1024];
            int length=0;
            buf=new BufferedInputStream(instream);
            out=response.getOutputStream();
            BufferedOutputStream bot=new BufferedOutputStream(out);
            while((length=buf.read(b))!=-1) {
                bot.write(b,0, b.length);
            }
        } catch (Exception  e) {
            logger.error("读取视频信息异常：" + e.getMessage());
        }finally {
            if(buf != null){
                try{
                    buf.close();
                }catch (IOException e1){
                    logger.error("视频流关闭异常：" + e1.getMessage());
                }

            }
            if(instream != null){
                try {
                    instream.close();
                }catch (IOException e2){
                    logger.error("视频流关闭异常：" + e2.getMessage());
                }

            }
        }
    }


    @GetMapping(value = "/getVideoInfo")
    public Map<String,Object> getVideoInfo(){
        Map<String,Object> retMap = new HashMap<>();
        try {
            videoService.getVideoInfo();
            retMap.put("code","200");
            retMap.put("msg","保存成功");
        } catch (Exception e) {
            logger.error("从第三方获取视频信息异常：" + e.getMessage());
        }
        return retMap;
    }



//    @GetMapping("/playVideo")
//    public void playVideo(HttpServletResponse response, int id) {
//        Video video = videoService.getById(id);
//        OutputStream out = null;
//        HttpURLConnection conn = null;
//        InputStream ins = null;
//        ByteArrayOutputStream outStream = null;
//        try {
//            URL url = new URL(video.getVideoSrc());
//            conn = (HttpURLConnection) url.openConnection();
//            conn.setDoOutput(true);
//            conn.connect();
//            conn.setConnectTimeout(10000);
//            out = conn.getOutputStream();
//            System.out.println("out============="+out);
//            if (conn.getResponseCode() == HttpURLConnection.HTTP_OK) {
//                ins = conn.getInputStream();
//                outStream = new ByteArrayOutputStream();
//                byte[] data = new byte[1024];
//                int count = -1;
//                while ((count = ins.read(data, 0, 1024)) != -1) {
//                    outStream.write(data, 0, count);
//                }
//
//            }
//        } catch (Exception  e) {
//            logger.error("读取视频信息异常：" + e.getMessage());
//        }finally {
//
//            if (out != null) {
//                try {
//                    out.close();
//                }catch (IOException e1){
//                    logger.error("关闭流异常：" + e1.getMessage());
//                }
//
//            }
//            if (ins != null) {
//                try {
//                    ins.close();
//                }catch (IOException e1){
//                    logger.error("关闭流异常：" + e1.getMessage());
//                }
//
//            }
//            if (outStream != null) {
//                try {
//                    outStream.close();
//                }catch (IOException e1){
//                    logger.error("关闭流异常：" + e1.getMessage());
//                }
//
//            }
//            if (conn != null) {
//                conn.disconnect();
//            }
//        }
//    }


    @GetMapping("/playVideo")
    public void playVideo(HttpServletRequest request,HttpServletResponse response, int id) {
        Video video = videoService.getById(id);
        response.reset();
        //获取从那个字节开始读取文件
        String rangeString = request.getHeader("Range");
        OutputStream outputStream = null;
        RandomAccessFile targetFile = null;
        try {
            //获取响应的输出流
            outputStream = response.getOutputStream();
            File file = new File(video.getVideoSrc());
            System.out.println("file===="+file);
            if(file.exists()){
                System.out.println("fileExist");
                targetFile = new RandomAccessFile(file, "r");
                long fileLength = targetFile.length();
                //播放
                if(rangeString != null){

                    long range = Long.valueOf(rangeString.substring(rangeString.indexOf("=") + 1, rangeString.indexOf("-")));
                    //设置内容类型
                    response.setHeader("Content-Type", "video/mp4");
                    //设置此次相应返回的数据长度
                    response.setHeader("Content-Length", String.valueOf(fileLength - range));
                    //设置此次相应返回的数据范围
                    response.setHeader("Content-Range", "bytes "+range+"-"+(fileLength-1)+"/"+fileLength);
                    //返回码需要为206，而不是200
                    response.setStatus(HttpServletResponse.SC_PARTIAL_CONTENT);
                    //设定文件读取开始位置（以字节为单位）
                    targetFile.seek(range);
                }
                byte[] cache = new byte[1024 * 300];
                int flag;
                while ((flag = targetFile.read(cache))!=-1){
                    outputStream.write(cache, 0, flag);
                }
            }else {
                String message = "video:"+video.getFileName()+" not exists";
                //解决编码问题
                response.setHeader("Content-Type","application/json");
                outputStream.write(message.getBytes(StandardCharsets.UTF_8));
            }

            outputStream.flush();
            outputStream.close();

        } catch (FileNotFoundException e) {
            logger.error("文件不存在：" + e.getMessage());
        } catch (IOException e) {
            logger.error("读取视频流异常：" + e.getMessage());
        }finally {
            try{
                if(outputStream != null){
                    outputStream.close();
                }

            }catch (IOException e1){
                logger.error("流关闭异常",e1);
            }
            try{
                if(targetFile != null){
                    targetFile.close();
                }
            }catch (IOException e2){
                logger.error("流关闭异常",e2);
            }
        }
    }
}
