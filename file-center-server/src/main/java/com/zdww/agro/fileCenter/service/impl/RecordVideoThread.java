package com.zdww.agro.fileCenter.service.impl;

import org.bytedeco.ffmpeg.global.avcodec;
import org.bytedeco.ffmpeg.global.avutil;
import org.bytedeco.javacv.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.InputStream;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/9/4 14:14
 */
public class RecordVideoThread extends Thread{

    protected final Logger logger = LoggerFactory.getLogger(RecordVideoThread.class);

    private InputStream inputStream;

    private String filePath;// 文件路径

    private String fixPath;

    public RecordVideoThread(InputStream inputStream,String filePath,String fixPath){
        this.inputStream = inputStream;
        this.filePath = filePath;
        this.fixPath = fixPath;
    }



    @Override
    public void run() {
        avutil.av_log_set_level(avutil.AV_LOG_INFO);
        FFmpegLogCallback.set();

        FFmpegFrameGrabber grabber = new FFmpegFrameGrabber(inputStream);
        try{
            grabber.start();

            FFmpegFrameRecorder recorder = new FFmpegFrameRecorder(filePath, grabber.getImageWidth(), grabber.getImageHeight(), 1);

            recorder.setFormat("hls");
            recorder.setOption("hls_time", "5");
            recorder.setOption("hls_list_size", "0");
            recorder.setOption("hls_flags", "delete_segments");
            recorder.setOption("hls_delete_threshold", "1");
            recorder.setOption("hls_segment_type", "mpegts");
            recorder.setOption("hls_segment_filename", fixPath);
            //recorder.setOption("hls_key_info_file", infoUrl);

            // http属性
            recorder.setOption("method", "POST");

            recorder.setFrameRate(25);
            recorder.setGopSize(2 * 25);
            recorder.setVideoQuality(1.0);
            recorder.setVideoBitrate(10 * 1024);
            recorder.setVideoCodec(avcodec.AV_CODEC_ID_H264);
            recorder.setAudioCodec(avcodec.AV_CODEC_ID_AAC);
            recorder.start();

            Frame frame;
            while ((frame = grabber.grabImage()) != null) {
                try {
                    recorder.record(frame);
                } catch (FrameRecorder.Exception e) {
                    e.printStackTrace();
                }
            }
            recorder.setTimestamp(grabber.getTimestamp());
            recorder.close();
            grabber.close();
        }catch(Exception e){
            logger.error("视频文件转为m3u8格式文件异常{}",e.getMessage());
        }



    }
}
