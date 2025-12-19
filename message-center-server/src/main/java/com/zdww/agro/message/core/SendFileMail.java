package com.zdww.agro.message.core;

import com.sun.mail.util.MailSSLSocketFactory;
import com.zdww.agro.message.core.utils.ExceptionUtil;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.*;

public class SendFileMail {
        private static ch.qos.logback.classic.Logger logger;


    /**
     *
     * @param mailbox
     * @param mailContent
     * @param mailboxTitle
     * @throws GeneralSecurityException
     * @throws MessagingException
     */
    public static boolean mail(String mailbox, String mailContent,
           String mailboxTitle, String emailAddres,String emailAddressPassword){
            boolean bool=true;
            try {
                    Properties properties = new Properties();// 创建Properties对象
                    properties.setProperty("mail.transport.protocol", "smtp");// 设置传输协议
                       if(emailAddres.contains("qq")){
                               properties.put("mail.smtp.host", "smtp.qq.com");// 设置发信邮箱的smtp地址
                       }else if(emailAddres.contains("163")){
                               properties.put("mail.smtp.host", "smtp.163.com");// 设置发信邮箱的smtp地址
                       }
                    properties.put("mail.smtp.socketFactory.fallback", "false");
                   // properties.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
                    properties.put("mail.smtp.port", "25");
                    properties.put("mail.smtp.auth", "true"); // 验证
                    properties.put("mail.store.protocol" , "smtp");//设置协议
                    properties.put("mail.debug", "true");//便于调试
                    properties.put("mail.smtp.socketFactory.port", "25");
                    properties.put("mail.smtp.connectiontimeout", "15000");
                    properties.put("mail.smtp.timeout", "15000");
                    properties.put("mail.smtp.writetimeout", "15000");
                    MailSSLSocketFactory sf = new MailSSLSocketFactory();
                    sf.setTrustAllHosts(true);
                    properties.put("mail.smtp.ssl.enable", "false");
                    properties.put("mail.smtp.ssl.socketFactory", sf);
                    Session session = Session.getInstance(properties);
                    Message msg = new MimeMessage(session);
                    msg.setSubject(mailboxTitle);
                    StringBuilder builder = new StringBuilder();
                    builder.append(mailContent);
                    builder.append("\n发件人:"+emailAddres);
                    msg.setText(builder.toString());
                    msg.setFrom(new InternetAddress(emailAddres));
                    Transport transport = session.getTransport();
                    //密码在password里面开启
                    if(emailAddres.contains("qq")){
                        transport.connect("smtp.qq.com", emailAddres, emailAddressPassword);
                    }else if(emailAddres.contains("163")){
                        transport.connect("smtp.163.com", emailAddres, emailAddressPassword);
                    }
                    transport.sendMessage(msg, new Address[] { new InternetAddress(mailbox) });
                    transport.close();

            }catch (Exception e){
                   // logger.info("[发送邮件失败]" + e);
                    bool=false;
            }
            return bool;
        }
        public static String sendPost(String url, String param) {
                PrintWriter out = null;
                BufferedReader in = null;
                String result = "";
                try {
                        URL realUrl = new URL(url);
                        // 打开和URL之间的连接
                        URLConnection conn = realUrl.openConnection();
                        // 设置通用的请求属性
                        conn.setRequestProperty("accept", "*/*");
                        conn.setRequestProperty("connection", "Keep-Alive");
                        conn.setRequestProperty("user-agent",
                                "Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.1;SV1)");
                        // 发送POST请求必须设置如下两行
                        conn.setDoOutput(true);
                        conn.setDoInput(true);
                        // 获取URLConnection对象对应的输出流
                        out = new PrintWriter(conn.getOutputStream());
                        // 发送请求参数
                        out.print(param);
                        // flush输出流的缓冲
                        out.flush();
                        // 定义BufferedReader输入流来读取URL的响应
                        in = new BufferedReader(
                                new InputStreamReader(conn.getInputStream()));
                        String line;
                        while ((line = in.readLine()) != null) {
                                result += line;
                        }
                } catch (Exception e) {
                        System.out.println("发送 POST 请求出现异常！"+e);
                        logger.info("异常",e.getMessage());
                }
                //使用finally块来关闭输出流、输入流
                finally{
                        try{
                                if(out!=null){
                                        out.close();
                                }
                                if(in!=null){
                                        in.close();
                                }
                        }
                        catch(IOException ex){
                                logger.info("异常",ex.getMessage());
                        }
                }
                return result;
        }




        public static String getMD5String(String rawString){    //用来计算MD5的函数
                String[] hexArray = {"0","1","2","3","4","5","6","7","8","9","A","B","C","D","E","F"};
                try{
                        MessageDigest md = MessageDigest.getInstance("MD5");
                        md.update(rawString.getBytes());
                        byte[] rawBit = md.digest();
                        String outputMD5 = " ";
                        for(int i = 0; i<16; i++){
                                outputMD5 = outputMD5+hexArray[rawBit[i]>>>4& 0x0f];
                                outputMD5 = outputMD5+hexArray[rawBit[i]& 0x0f];
                        }
                        return outputMD5.trim();
                }catch(Exception e){
                        System.out.println("计算MD5值发生错误");
                        logger.info("异常",e.getMessage());
                }
                return null;
        }


        /**
         * 生成秘钥
         *
         * @param tm
         * @param key
         * @return
         */
        public static String createSign(TreeMap<String, String> tm, String key) {
                StringBuffer buf = new StringBuffer(key);
                for (Map.Entry<String, String> en : tm.entrySet()) {
                        String name = en.getKey();
                        String value = en.getValue();
                        if (!"sign".equals(name) && !"param".equals(name) && value != null && value.length() > 0 && !"null".equals(value)) {
                                buf.append(name).append('=').append(value).append('&');
                        }
                }
                String _buf = buf.toString();
                return _buf.substring(0, _buf.length() - 1);
        }

}



