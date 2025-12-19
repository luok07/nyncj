package com.zdww.agro.oauth.controller;

import com.zdww.agro.oauth.config.RedisUtil;
import com.zdww.agro.utils.UUIDTool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import sun.misc.BASE64Encoder;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

/**
 * @Author: lixr
 * @Date: 2018/9/13 17:15
 * @Description: 加減法验证码生成类
 */
@Component
public class IdentifyingCode {

    private Logger logger = LoggerFactory.getLogger(IdentifyingCode.class);

    @Resource
    private RedisUtil redisUtil;
    /**
     * 放到redis中的key
     */
    public static final String RANDOM_CODE_KEY = "RANDOM_VALIDATE_CODE_KEY";
    private static final Character PLUS = '+';
    private static final Character LESS = '-';
    private static final Character EQUAL = '=';
    private SecureRandom random = new SecureRandom();
    private String randString = "0123456789";
    private String randFH = "+-";

    /**
     * 图片宽
     */
    private int width = 100;
    /**
     * 图片高
     */
    private int height = 33;
    /**
     * 干扰线数量
     */
    private int lineSize = 40;
    /**
     * 随机产生字符数量
     */
    private int stringNum = 1;


    /**
     * 生成随机图片
     */
    public Map<String,String> getRandCode(HttpServletRequest request, HttpServletResponse response) {
        // BufferedImage类是具有缓冲区的Image类,Image类是用于描述图像信息的类
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_BGR);
        // 产生Image对象的Graphics对象,该对象可以在图像上进行各种绘制操作
        Graphics g = image.getGraphics();
        g.fillRect(0, 0, width, height);
        g.setFont(new Font("Times New Roman", Font.ROMAN_BASELINE, 18));
        g.setColor(getRandColor(110, 133));
        // 绘制干扰线
        for (int i = 0; i <= lineSize; i++) {
            drawLine(g);
        }
        // 绘制随机字符
        String randomString = "";
        for (int i = 1; i <= stringNum; i++) {
            randomString = drawString(g, randomString, i);
        }
        Integer index = null;
        Integer end = randomString.indexOf(EQUAL);
        Integer num = null;
        Integer numOther = null;
        if (randomString.indexOf(PLUS) != -1) {
            index = randomString.indexOf(PLUS);
            num = Integer.parseInt(randomString.substring(0, index));
            numOther = Integer.parseInt(randomString.substring(index+1, end));
            randomString = String.valueOf(num + numOther);
        } else if (randomString.indexOf(LESS) != -1) {
            index = randomString.indexOf(LESS);
            num = Integer.parseInt(randomString.substring(0, index));
            numOther = Integer.parseInt(randomString.substring(index+1, end));
            randomString = String.valueOf(num - numOther);
        }
        Map<String,String> keyMap = new HashMap<>();
        String uuid = UUIDTool.getUUID();
        //String publicKey = RSAUtil.generateBase64PublicKey();
        //String privateKey = RSAUtil.generateBase64PrivateKey();
        //keyMap.put("image",randomString);
        //keyMap.put("privateKey",privateKey);
        redisUtil.set(uuid, randomString, 1800L);
        g.dispose();
        Map<String,String> map = new HashMap<>();
        String base64 = null;

        try {
            ByteArrayOutputStream os = new ByteArrayOutputStream();
            // 将内存中的图片通过流的形式输出到客户端
            ImageIO.write(image, "JPEG", os);
            byte[] bytes = os.toByteArray();
            base64 =  new BASE64Encoder().encodeBuffer(bytes).trim();

            map.put("image",base64);
            map.put("imageId",uuid);
            //map.put("publicKey",publicKey);
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return map;
    }

    /**
     * 绘制随机字符
     * @param g
     * @param randomString
     * @param i
     * @return
     */
    private String drawString(Graphics g, String randomString, int i) {
        g.setFont(getFont());
        g.setColor(new Color(random.nextInt(101), random.nextInt(111), random.nextInt(121)));
        int randLen = randString.length() * 2;
        String randStr1 = getRandomString(random.nextInt(randLen));
        String rand1 = String.valueOf(randStr1);
        String randStr2 = getRandomString(random.nextInt(randLen));
        String rand2 = String.valueOf(randStr2);
        String rand3 = String.valueOf(getRandomStringFH(random.nextInt(randFH.length())));
        randomString += rand1 + rand3 + rand2;
        g.translate(random.nextInt(2), random.nextInt(2));
        if (randomString.indexOf(LESS) != -1) {
            int index = randomString.indexOf('-');
            String str = randomString.substring(0, index);
            int num = Integer.parseInt(str);
            String strOther = randomString.substring(index + 1);
            int numOther = Integer.parseInt(strOther);
            if (num > numOther) {
                randomString = str + "-" + strOther + "= ?";
            } else if (num < numOther) {
                randomString = strOther + "-" + str + "= ?";
            } else {
                randomString = str + "-" + strOther + "= ?";
            }
        } else {
            randomString += "= ?";
        }
        g.drawString(randomString, 13 * i, 24);
        return randomString;
    }

    /**
     * 获得字体
     * @return
     */
    private Font getFont() {
        return new Font("FixedSys", Font.BOLD, 20);
    }

    /**
     * 获得颜色
     * @param fc
     * @param bc
     * @return
     */
    private Color getRandColor(int fc, int bc) {
        if (fc > 255) {
            fc = 255;
        }
        if (bc > 255) {
            bc = 255;
        }
        int r = fc + random.nextInt(bc - fc - 16);
        int g = fc + random.nextInt(bc - fc - 14);
        int b = fc + random.nextInt(bc - fc - 18);
        return new Color(r, g, b);
    }

    /**
     * 绘制干扰线
     * @param g
     */
    private void drawLine(Graphics g) {
        int x = random.nextInt(width);
        int y = random.nextInt(height);
        int xl = random.nextInt(13);
        int yl = random.nextInt(15);
        g.drawLine(x, y, x + xl, y + yl);
    }

    /**
     * 获取随机的字符
     * @param num
     * @return
     */
    public String getRandomString(int num) {
        return String.valueOf(num);
    }

    /**
     * 获取随机的运算符号
     * @param num
     * @return
     */
    public String getRandomStringFH(int num) {
        return String.valueOf(randFH.charAt(num));
    }
}
