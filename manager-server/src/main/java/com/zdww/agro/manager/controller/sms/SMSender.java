package com.zdww.agro.manager.controller.sms;
import cn.hutool.crypto.asymmetric.RSA;
import com.zdww.agro.manager.dto.UserDTO;
import com.zdww.agro.manager.service.NoticeService;
import com.zdww.agro.manager.service.SysAccountService;
import com.zdww.agro.manager.service.SysAcctApplicationRelService;
import com.zdww.agro.manager.utils.Contants;
import com.zdww.agro.manager.utils.HutoolRsaUtil;
import com.zdww.agro.manager.utils.RSAUsing;
import com.zdww.agro.manager.utils.RedisUtil;
import com.zdww.agro.utils.AjaxResult;
import com.zdww.agro.utils.StringUtils;
import com.zdww.agro.utils.TimeHelper;
import com.zdww.agro.utils.UUIDTool;
import org.apache.http.ParseException;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestBody;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.*;


@RestController
@RequestMapping("/smsSender")
public class SMSender {
    private Logger logger = LoggerFactory.getLogger(SMSender.class);
    private static int rotationNumber = 1;
    @Autowired
    private RedisUtil redisUtil;

    @Autowired
    private SMProperties smProperties;

    @Autowired
    private SysAccountService sysAccountService;

    @Autowired
    private NoticeService noticeService;

    @Autowired
    private SysAcctApplicationRelService sysAcctApplicationRelService;

    private final String REGISTER_PHONE_PREFIX = "REGISTER_PHONE:";

    @PostConstruct
    protected void init(){
        logger.info("短信发送初始化完成:userid={} ,vendorUrl={}",smProperties.getUserId(),smProperties.getVendorDomain());
    }

    /**
     * 发送短信
     */
    @GetMapping(value = "/sendSms")
    public AjaxResult sendShortMessagea(String phonenumber,String imageId,String imageCaptcha) {
        CloseableHttpClient httpclient = HttpClients.createDefault();
        //获取一个长度为6的验证码
        Integer code = getRandomStr(6, 1);
        String msg = null;

        try {
            //验证图形验证码是否有效
            AjaxResult result = checkImageCaptcha(imageId,imageCaptcha);
            if((int)result.get("code") != 200){
                return AjaxResult.error("图形"+result.get("msg").toString());
            }
            //每天每个号码限制发送5次
            if(redisUtil.exists(REGISTER_PHONE_PREFIX+phonenumber)){
                Integer sendNum = (Integer)redisUtil.get(REGISTER_PHONE_PREFIX+phonenumber);
                if(sendNum < Contants.PER_DAY_REGISTER_NUM){
                    sendNum ++;
                    redisUtil.increment(REGISTER_PHONE_PREFIX+phonenumber,1);
                }else{
                    return new AjaxResult(201,"今天已发送超过"+Contants.PER_DAY_REGISTER_NUM+"次，请明天再试",sendNum);
                }
            }else{
                redisUtil.set(REGISTER_PHONE_PREFIX+phonenumber,1,24 * 3600L);
            }
            // 保存验证码信息
            String verifyKey = Contants.APP_CAPTCHA_CODE_KEY + phonenumber;
            redisUtil.set(verifyKey,code.toString(),Contants.CAPTCHA_EXPIRATION);
            String content = "您的验证码是："+ code.toString() +"，10分钟内有效，请勿泄露于他人";

            String res = ShortMessageUtils.sendMessage(smProperties.getUserId(),smProperties.getUserSecret(),phonenumber,content,
                    smProperties.getVendorDomain(),smProperties.getExtno(),smProperties.getNamespace());
            String[] resArray = res.split("&");
            String[] resDesc = resArray[1].split("=");
            msg = resDesc[1];

        } catch (ParseException e) {
            e.printStackTrace();
            return AjaxResult.error("短信发送失败!");
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("短信发送失败!");
        } finally {
            // 关闭连接,释放资源
            try {
                httpclient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            //logger.info("===发送结果代码："+result[0]+";"+result[1]);
        }
        return AjaxResult.success(msg);
    }





    @GetMapping(value = "/test")
    public AjaxResult test(String phonenumber,String imageId,String imageCaptcha) {
        //获取一个长度为6的验证码
        //Integer code = getRandomStr(6, 1);
        //Integer code = 012531;
        Integer code = getRandomStr(6, 1);
        //Integer code = 012531;
        try {
            //验证图形验证码是否有效
            AjaxResult result = checkImageCaptcha(imageId,imageCaptcha);
            if((int)result.get("code") != 200){
                return AjaxResult.error("图形"+result.get("msg").toString());
            }
//            AjaxResult result = checkImageCaptcha(imageId,imageCaptcha);
//            if((int)result.get("code") != 200){
//                return AjaxResult.error("图形"+result.get("msg").toString());
//            }
            //每天每个号码限制发送5次
            if(redisUtil.exists(phonenumber)){
                Integer sendNum = (Integer)redisUtil.get(phonenumber);
                if(sendNum <= Contants.PER_DAY_REGISTER_NUM){
                    sendNum ++;
                    redisUtil.set(phonenumber,sendNum);
                }else{
                    return new AjaxResult(201,"今天已发送超过"+Contants.PER_DAY_REGISTER_NUM+"次，请明天再试",sendNum);
                }
            }else{
                redisUtil.set(phonenumber,1,24 * 3600L);
            }
            // 保存验证码信息
            String verifyKey = Contants.APP_CAPTCHA_CODE_KEY + phonenumber;
            redisUtil.set(verifyKey,code.toString(),Contants.CAPTCHA_EXPIRATION);
            String content= URLEncoder.encode("登录验证码是："+ code.toString() +"，5分钟内有效，请勿转发他人，否则将导致账号被盗或财产损失","GBK");
            String paramStr = "u="+smProperties.getUserId()+"&m="+phonenumber+"&b="+rotationExtendNum()+"&c="+content;
            String checkValue = MD5.GetMD5Code(smProperties.getUserSecret()+paramStr);
            String uri = smProperties.getVendorDomain()+"?"+paramStr+"&z="+checkValue;
            System.out.println("uri===="+uri);

        }catch (Exception e) {
            logger.error("短信发送失败"+e.getMessage());
            return AjaxResult.error("短信发送失败!");
        }
        return AjaxResult.success("短信发送成功");
    }



    private  String strNum;

    private  String rotationExtendNum(){
        if (rotationNumber < 999) {
            strNum = "00" + ++rotationNumber;
            strNum = strNum.substring(strNum.length() % 3);
        }else{
            strNum = "00" + (rotationNumber=1);
        }
        return strNum;
    }

    /**
     * 获取验证码
     *
     * @param strSize 验证码长度
     * @param size    获取个数
     * @return
     */
    public Integer getRandomStr(int strSize, int size) {
        List<Character> list = Arrays.asList('1', '2', '3', '4', '5', '6', '7', '8', '9', '0');
        int a = 0;
        List<String> resultList = new ArrayList<>();
        StringBuilder str = new StringBuilder();
        int lSize = list.size();
        for (int s = 0; s < size; s++) {
            str.delete(0, strSize);
            for (int j = 0; j < strSize; j++) {
                SecureRandom ranGen = new SecureRandom();
                a = (ranGen.nextInt() * lSize);
                a = ranGen.nextInt(lSize);
                str.append(list.get(a));
            }
            resultList.add(str.toString());
        }
        return Integer.valueOf(resultList.get(0));
    }

    /**
     * 获取短信验证码前查询该手机号已发送短信次数
     * @param phonenumber
     * @return
     */
    @GetMapping(value = "/checkSendNum")
    public AjaxResult checkSendNum(String phonenumber){
        Integer sendNum = 0;
        if(redisUtil.exists(REGISTER_PHONE_PREFIX+phonenumber)){
            sendNum = (Integer)redisUtil.get(REGISTER_PHONE_PREFIX+phonenumber);
            if(sendNum < Contants.PER_DAY_REGISTER_NUM){
                return new AjaxResult(200,"可以发送短信");
            }else{
                return new AjaxResult(201,"今日已发送"+sendNum+"次，请明天再试",sendNum);
            }
        }
        return new AjaxResult(200,"可以发送短信");
    }


    /**
     * 检查图形验证码是否有效
     * @param imageId
     * @param imageCaptcha
     * @return
     */
    @GetMapping(value = "/checkImageCaptcha")
    public AjaxResult checkImageCaptcha(String imageId, String imageCaptcha){
        if (StringUtils.isEmpty(imageCaptcha)) {
            return new AjaxResult(100,"验证码不能为空","fail");
        }
        String codeValue = (String)redisUtil.get(imageId);
        if (StringUtils.isEmpty(codeValue)) {
            return new AjaxResult(100,"验证码已失效","fail");
        }
        if(!codeValue.equals(imageCaptcha)){
            return new AjaxResult(100,"验证码错误","fail");
        }
        return new AjaxResult(200,"验证成功","success");
    }
    /**
     * 校验验证码
     */
    @GetMapping(value = "/checkCaptcha")
    public AjaxResult checkCaptcha(String imageId,String code, String phonenumber){
        if (StringUtils.isEmpty(code)) {
            return new AjaxResult(100,"验证码不能为空","fail");
        }
        String verifyKey = Contants.APP_CAPTCHA_CODE_KEY + phonenumber;
        String captcha = (String)redisUtil.get(verifyKey);
        if (StringUtils.isEmpty(captcha)) {
            return new AjaxResult(100,"验证码已失效","fail");
        }

        if (!code.equalsIgnoreCase(captcha)) {
            return new AjaxResult(100,"验证码错误","fail");
        }
        return new AjaxResult(200,"验证成功","success");
    }


    /**
     * 用户注册
     * @param userDTO
     * @return
     */
    @PostMapping(value = "/registerUser")
    public AjaxResult registerUser(@RequestBody UserDTO userDTO){
        final String RSA_PREFIX = "RSA:";
        try{
            if(redisUtil.exists(RSA_PREFIX + userDTO.getPublicKey())){
                String password = HutoolRsaUtil.decryptBase64Redis(userDTO.getPublicKey(),userDTO.getPassword());
                userDTO.setPassword(password);
                redisUtil.remove(RSA_PREFIX + userDTO.getPublicKey());
                redisUtil.remove(Contants.APP_CAPTCHA_CODE_KEY + userDTO.getMobile());
                redisUtil.remove(userDTO.getImageId());
            }
            userDTO.setAppCode(userDTO.getAppCode());
//            if(redisUtil.exists(RSA_PREFIX + userDTO.getAppCodePublicKey())){
//                String appCode = HutoolRsaUtil.decryptBase64Redis(userDTO.getAppCodePublicKey(),userDTO.getAppCode());
//                userDTO.setAppCode(appCode);
//                redisUtil.remove(RSA_PREFIX + userDTO.getAppCodePublicKey());
//            }
            //查询是否已经注册
            Map<String,Object> user = sysAccountService.getUserInfoByLoginAccount(userDTO.getMobile());
            if(user != null){
                return AjaxResult.error("该号码已注册");
            }
            Map<String,Object> newMap = new HashMap<>();
            newMap.put("createDate", TimeHelper.getCurrentTime());
            newMap.put("appCode", userDTO.getAppCode());
            newMap.put("userId", com.zdww.agro.manager.utils.UUIDTool.getUUID());
            newMap.put("loginPassword","{bcrypt}" + new BCryptPasswordEncoder().encode(userDTO.getPassword()));
            newMap.put("loginAccount",userDTO.getMobile());

            newMap.put("userName",userDTO.getUserName());
            newMap.put("userSex","1");
            newMap.put("userTele",userDTO.getMobile());
            newMap.put("userType","3");
            newMap.put("delState","0");
            newMap.put("userState","1");
            newMap.put("isSuzhoudao","0");
            sysAccountService.insertAccount(newMap);
            if(!"AM1424666308422799360".equals(userDTO.getAppCode())){
                //通知消息
                //List<String> appCodes = new ArrayList<>();
                //List<String> paraList = new ArrayList<>();
                //appCodes.add(userDTO.getAppCode());
                //paraList.add("accountInfo");
                //noticeService.noticeUser(appCodes,paraList);
                List<String> appCodeLists = new ArrayList<>();
                appCodeLists.add(userDTO.getAppCode());
                sysAcctApplicationRelService.insertUserInApp(appCodeLists,newMap.get("userId").toString(),TimeHelper.getCurrentTime());
            }

        }catch (Exception e){
            logger.error("用户注册失败"+e.getMessage());
            return AjaxResult.error("注册失败");
        }
        return AjaxResult.success("注册成功");
    }


    /**
     * 忘记密码修改
     * @param userDTO
     * @return
     */
    @PostMapping(value = "/updatePassword")
    public AjaxResult updatePassword(@RequestBody UserDTO userDTO){
        final String RSA_PREFIX = "RSA:";
        try{
            if(redisUtil.exists(RSA_PREFIX + userDTO.getPublicKey())){
                String password = HutoolRsaUtil.decryptBase64Redis(userDTO.getPublicKey(),userDTO.getPassword());
                userDTO.setPassword(password);
                redisUtil.remove(RSA_PREFIX + userDTO.getPublicKey());
                redisUtil.remove(Contants.APP_CAPTCHA_CODE_KEY + userDTO.getMobile());
                redisUtil.remove(userDTO.getImageId());
            }

            //查询是否已经注册
            Map<String,Object> user = sysAccountService.getUserInfoByLoginAccount(userDTO.getMobile());
            Map<String,Object> phoneUser = sysAccountService.findAccountByPhone(userDTO.getMobile());
            boolean flag = false;
            if(user != null){
                updatePasswordByMobile(userDTO.getMobile(),userDTO.getPassword());
                flag = true;
            }
            if(phoneUser != null){
                updatePasswordByPhone(userDTO.getMobile(),userDTO.getPassword());
                flag = true;
            }
            if(!flag){
                return AjaxResult.error("该号码没有注册");
            }
        }catch (Exception e){
            logger.error("密码更新失败"+e.getMessage());
            return AjaxResult.error("密码更新失败");
        }
        return AjaxResult.success("密码更新成功");
    }

    private void updatePasswordByMobile(String phone,String password){
        String pwd = "{bcrypt}" + new BCryptPasswordEncoder().encode(password);
        sysAccountService.updatePasswordByLoginAccount(phone,pwd);
    }
    private void updatePasswordByPhone(String phone,String password){
        String pwd = "{bcrypt}" + new BCryptPasswordEncoder().encode(password);
        sysAccountService.updatePasswordByPhone(phone,pwd);
    }

    /**
     * 获取RSA秘钥
     * @return
     */
//    @GetMapping(value = "/getSecretKey")
//    public AjaxResult getSecretKey(){
//        RSA rsa = new RSA();
//        String publicKey = rsa.getPublicKeyBase64();
//        String privateKey = rsa.getPrivateKeyBase64();
//        String keyUuid = UUIDTool.getUUID();
//        redisUtil.set(keyUuid,privateKey,Contants.CAPTCHA_EXPIRATION);
//        Map<String,String> map = new HashMap<>();
//        map.put("publicKey",publicKey);
//        map.put("keyUuid",keyUuid);
//        return new AjaxResult(200,"获取秘钥成功",map);
//    }


    @GetMapping(value = "/getSecretKey")
    public AjaxResult getSecretKey(){
        String publicKey = HutoolRsaUtil.generateBase64PublicKeyRedis();
        return new AjaxResult(200,"获取秘钥成功",publicKey);
    }








}
