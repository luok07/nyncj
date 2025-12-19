package com.zdww.agro.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.security.SecureRandom;

/**
 * @author dj
 * @date 2018/8/28 13:57
 */
public class BASE64DecodedMultipartFile implements MultipartFile {

    private Logger logger = LoggerFactory.getLogger(BASE64DecodedMultipartFile.class);

    private final byte[] imgContent;
    private final String header;

    public BASE64DecodedMultipartFile(byte[] imgContent, String header) {
        if(imgContent ==null){
            this.imgContent=null;
        }else {
            this.imgContent = imgContent.clone();
        }
        this.header = header.split(";")[0];
    }

    @Override
    public String getName() {
        return System.currentTimeMillis() + new SecureRandom().nextDouble() + "." + header.split("/")[1];
    }

    @Override
    public String getOriginalFilename() {
        SecureRandom random = new SecureRandom();
        return System.currentTimeMillis() + random.nextInt(10000) + "." + header.split("/")[1];
    }

    @Override
    public String getContentType() {
        return header.split(":")[1];
    }

    @Override
    public boolean isEmpty() {
        return imgContent == null || imgContent.length == 0;
    }

    @Override
    public long getSize() {
        return imgContent.length;
    }

    @Override
    public byte[] getBytes() throws IOException {
        if(imgContent ==null){
            byte[] num = new byte[1];
            return num;
        }else {
            return imgContent.clone();
        }
    }

    @Override
    public InputStream getInputStream() throws IOException {
        return new ByteArrayInputStream(imgContent);
    }

    @Override
    public void transferTo(File dest) throws IOException{
        FileOutputStream outputStream=new FileOutputStream(dest);
        try {
            outputStream.write(imgContent);

        } catch (IOException e) {
            logger.error(e.getMessage());
        }finally {
            outputStream.close();
        }
    }
}

