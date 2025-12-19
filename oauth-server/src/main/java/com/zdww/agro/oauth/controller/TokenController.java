package com.zdww.agro.oauth.controller;

import com.zdww.agro.manager.client.SysAccountClient;
import com.zdww.agro.oauth.config.RedisUtil;
import com.zdww.agro.oauth.utils.HutoolRsaUtil;
import com.zdww.agro.utils.AjaxResult;
import com.zdww.agro.utils.JsonUtil;
import com.zdww.agro.utils.RestResult;
import com.zdww.agro.utils.StringHelper;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @ClassName TokenController
 * @Description TODO
 * @Author shiwh
 * @Date 2021/7/31 10:45
 * @Version V1.0
 **/
@RestController
public class TokenController{

    private Logger logger = LoggerFactory.getLogger(TokenController.class);
    @Autowired
    private IdentifyingCode identifyingCode;

    @Resource
    private RedisUtil redisUtil;
    @Autowired
    private SysAccountClient sysAccountClient;

    /**
     * 获取验证码 q
     * @param response
     * @param dateTime
     */
    @GetMapping("/identifyingCode")
    public Map<String,String> identifyingCode(HttpServletRequest request, HttpServletResponse response, String dateTime) {
        // 设置相应类型,告诉浏览器输出的内容为图片
        //response.setContentType("image/jpeg");
        // 设置响应头信息，告诉浏览器不要缓存此内容
        //response.setHeader("Pragma", "No-cache");
        //response.setHeader("Cache-Control", "no-cache");
        //response.setDateHeader("Expire", 0);
        response.setContentType("application/json;charset=UTF-8");
        Map<String, String> retMap = null;
        try {
            // 输出图片方法
            retMap = identifyingCode.getRandCode(request,response);

        } catch (Exception e) {
            logger.error("获取验证码异常：{}", e);
        }
        return retMap;
    }

    /**
     * 校验前台输入的验证码与后台存储的是否一致
     * @param validKaptcha
     * @return
     */
    @PostMapping("/validCode")
    public String validCode(HttpServletRequest request,@RequestBody Map<String, String> validKaptcha) {
        try {
            //String codeValue = (String) redisUtil.get("RANDOM_VALIDATE_CODE_KEY");
            HttpSession session = request.getSession();
            String codeValue = (String)session.getAttribute(session.getId());
            String parameter = validKaptcha.get("vrifyCode");
            if (StringUtils.isEmpty(codeValue) || !codeValue.equals(parameter)) {
                return "false";
            } else {
                return "success";
            }
        } catch (Exception e) {
            logger.error("验证码校验异常：{}", e);
            return "false";
        }

    }


    @PostMapping("/getOauthToken")
    public RestResult getOauthToken(HttpServletRequest request,@RequestBody Map<String, String> reqMap) throws Exception {
        RestResult<Map<String,Object>> restResult = new RestResult<Map<String,Object>>();
        String msg = "";
        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Basic")) {
            msg = "请求头中缺少参数";
            restResult.setSuccess(RestResult.SUCCESS_ENUM.ERROR.getValue());
            restResult.setMsg(msg);
            return restResult;
        }
        String verifyCode = reqMap.get("verifyCode");
        String username = reqMap.get("username");
        String password = reqMap.get("password");
        String imageId = reqMap.get("imageId");
        String appCode = reqMap.get("appCode");
        String publicKey = reqMap.get("publicKey");
        if(StringUtils.isEmpty(publicKey)){
            msg = "publicKey不能为空";
            restResult.setSuccess(RestResult.SUCCESS_ENUM.ERROR.getValue());
            restResult.setMsg(msg);
            return restResult;
        }
        if(StringUtils.isEmpty(verifyCode)){
            msg = "验证码缺失";
            restResult.setSuccess(RestResult.SUCCESS_ENUM.ERROR.getValue() );
            restResult.setMsg(msg);
            return restResult;
        }
        String codeValue = redisUtil.get(imageId)+"";
        if (StringUtils.isEmpty(codeValue) ) {
            msg = "验证码已经过期";
            restResult.setSuccess(RestResult.SUCCESS_ENUM.ERROR.getValue());
            restResult.setMsg(msg);
            return restResult;
        }

        if(!codeValue.equals(verifyCode)) {
            lockUser(username);
            String judgeMsg = judgeLockState(username);
            if (!"pass".equals(judgeMsg)) {
                return lockInfo(restResult, judgeMsg);
            }
            msg = "验证码错误";
            restResult.setSuccess(RestResult.SUCCESS_ENUM.ERROR.getValue());
            restResult.setMsg(msg);
            return restResult;
        }else{
            String judgeMsg = judgeLockState(username);
            if (!"pass".equals(judgeMsg)) {
                return lockInfo(restResult, judgeMsg);
            }
        }
        String publicKeyPEM = publicKey
                .replace("`-----BEGIN PUBLIC KEY-----", "")
                .replaceAll("\r\n", "")
                .replace("-----END PUBLIC KEY-----`", "");
        String rawPd = HutoolRsaUtil.decryptBase64Redis(publicKeyPEM, password);
        Map<String,Object> accountMap = sysAccountClient.getAccountByloginAccount(username);
        if(accountMap == null){
            lockUser(username);
            String judgeMsg = judgeLockState(username);
            if (!"pass".equals(judgeMsg)) {
                return lockInfo(restResult, judgeMsg);
            }
            msg = "用户名或密码错误";
            restResult.setSuccess(RestResult.SUCCESS_ENUM.ERROR.getValue());
            restResult.setMsg(msg);
            return restResult;
        }
        String encodePassword = (String)accountMap.get("loginPassword");
        if(!new BCryptPasswordEncoder().matches(rawPd,encodePassword.substring(8))){
            lockUser(username);
            String judgeMsg = judgeLockState(username);
            if (!"pass".equals(judgeMsg)) {
                return lockInfo(restResult, judgeMsg);
            }
            msg = "用户名或密码错误";
            restResult.setSuccess(RestResult.SUCCESS_ENUM.ERROR.getValue());
            restResult.setMsg(msg);
            return restResult;
        }
        String url = "http://localhost:" + request.getServerPort() + "/uaa/oauth/token";
        logger.info("url======="+url);
        Map parMap = new HashMap<String, String>();
        parMap.put("username",username);
        parMap.put("password",password);
        parMap.put("grant_type","password");
        parMap.put("scope","all");
        parMap.put("appCode",appCode);
        parMap.put("publicKey",publicKey);


        String ret  = postMap(url, parMap,header);
        logger.info("ret+++++++++======="+ret);
        if ( StringHelper.isNotBlack(ret)) {
            restResult.setData(JsonUtil.readJsonMap(ret));
            msg = "登录成功";
            redisUtil.remove(imageId);
            restResult.setSuccess(RestResult.SUCCESS_ENUM.SUCCESS.getValue());
            restResult.setMsg(msg);
            return restResult;
        }
        return restResult;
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
     * redis存储锁定用户前缀
     */
    public static final String USER_LOCK_PREFIX = "lock:";
    /**
     * 用户锁定时长： 10分钟
     */
    public static final Long USER_LOCK_SECONDS = 10 * 60L;
    /**
     * 30分钟内，输错密码或验证码 USER_LOCK_COUNT次将锁定用户 USER_LOCK_SECONDS秒
     * eg. USER_LOCK_STATE_SECONDS = 30 * 60L && USER_LOCK_COUNT = 5 && USER_LOCK_SECONDS = 10 * 60L
     * 表示 在30分钟内，输错密码或验证码5次将锁定用户10分钟
     */
    public static final Long USER_LOCK_STATE_SECONDS = 30 * 60L;
    /**
     * 用户登录错误导致账号锁定的次数, 最小值为2
     */
    public static final int USER_LOCK_COUNT = 5;

    /**
     * 锁定用户
     *
     * @param userName
     * @return
     */
    private void lockUser(String userName) {
        String key = USER_LOCK_PREFIX + userName;
        if (redisUtil.exists(key)) {
            int loginErrorCount = (int) redisUtil.get(key);
            if (USER_LOCK_COUNT > 1 && loginErrorCount == USER_LOCK_COUNT - 1) {
                redisUtil.set(key, USER_LOCK_COUNT, USER_LOCK_SECONDS);
            } else {
                redisUtil.incr(key, 1);
            }
        } else {
            redisUtil.set(key, 1, USER_LOCK_STATE_SECONDS);
        }
    }

    private String judgeLockState(String userName) {
        String key = USER_LOCK_PREFIX + userName;
        // 判断是否有记录
        if (redisUtil.exists(key)) {
            // redis有记录
            int loginErrorCount = (int) redisUtil.get(key);
            if (loginErrorCount < USER_LOCK_COUNT) {
                // 当前获取到的次数小于限制，则继续
                return "pass";
            } else {
                // 大于或等于则锁定，禁止登录，提示多长时间后解锁
                long expireSeconds = redisUtil.getExpire(key);
                if (expireSeconds < 0) {
                    redisUtil.remove(key);
                    return "1秒";
                }
                return parseSecondsHumanity(expireSeconds);
            }
        } else {
            // 无记录，通过
            return "pass";
        }
    }

    private RestResult lockInfo(RestResult restResult, String judgeMsg) {
        restResult.setSuccess(RestResult.SUCCESS_ENUM.ERROR.getValue());
        restResult.setMsg("密码或验证码输入错误" + USER_LOCK_COUNT + "次，用户已锁定！请于" + judgeMsg + "后重新登录，用户锁定将自动解除！");
        return restResult;
    }

    private String parseSecondsHumanity(long seconds) {
        StringBuilder stringBuilder = new StringBuilder();
        int hours = (int) (seconds / 60 / 60);
        int minutes = (int) (seconds / 60 % 60);
        int remainingSeconds = (int) (seconds % 60);
        if (hours > 0) {
            stringBuilder.append(hours).append("时");
        }
        if (minutes > 0) {
            stringBuilder.append(minutes).append("分");
        }
        if (remainingSeconds > 0) {
            stringBuilder.append(remainingSeconds).append("秒");
        }
        return stringBuilder.toString();
    }


    /**
     * 发送post请求，参数用map接收
     * @param url 地址
     * @param map  参数
     * @return 返回值
     */
    public String postMap(String url, Map<String, String> map,String header) {
        String result = null;
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpPost post = new HttpPost(url);
        List<NameValuePair> pairs = new ArrayList<NameValuePair>();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            pairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        }
        CloseableHttpResponse response = null;
        try {
            post.addHeader("Authorization", header);
            post.setEntity(new UrlEncodedFormEntity(pairs, "UTF-8"));
            response = httpClient.execute(post);
            if (response != null && response.getStatusLine().getStatusCode() == 200) {
                HttpEntity entity = response.getEntity();
                result = entityToString(entity);
            }
            return result;
        } catch (UnsupportedEncodingException e) {
            logger.error("获取Token的Post请求异常：{}", e);
        } catch (ClientProtocolException e) {
            logger.error("获取Token的Post请求异常：{}", e);
        } catch (IOException e) {
            logger.error("获取Token的Post请求异常：{}", e);
        } finally {
            try {
                httpClient.close();
                if (response != null) {
                    response.close();
                }
            } catch (IOException e) {
                logger.error("获取Token的Post请求异常：{}", e);
            }

        }
        return null;
    }

    private String entityToString(HttpEntity entity) throws IOException {
        String result = null;
        if (entity != null) {
            long lenth = entity.getContentLength();
            if (lenth != -1 && lenth < 2048) {
                result = EntityUtils.toString(entity, "UTF-8");
            } else {
                InputStreamReader reader1 = new InputStreamReader(entity.getContent(), "UTF-8");
                CharArrayBuffer buffer = new CharArrayBuffer(2048);
                char[] tmp = new char[1024];
                int l;
                while ((l = reader1.read(tmp)) != -1) {
                    buffer.append(tmp, 0, l);
                }
                result = buffer.toString();
            }
        }
        return result;
    }





}
