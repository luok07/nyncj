package com.zdww.agro.portal.controller;



import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

/**
 * @Author: zhuyd
 * @Date: 2021/8/3 10:44
 * @Description: 写点注释吧！
 */
@Api(description = "用户信息API")
@RestController
@RequestMapping("/sys")
public class SysInfoController {

    private Logger log = LoggerFactory.getLogger(SysInfoController.class);

//    @Autowired
//    SysAccountClient sysAccountClient;
    @Autowired
    RestTemplate restTemplate;

    @Autowired
    @Qualifier(value = "remoteRestTemplate")
    private RestTemplate remoteRestTemplate;

    /**
     * 发送短信验证码
     */
    static final String SEND_SMS_Message = "http://message-center-server//message/sendSMS_Message";
    /**
     * 发送邮箱验证码
     */
    static final String SEND_Email_Message = "http://message-center-server//message/qqemailSend";

    // 验证码
    Map<String, Object> verifyCodeMap = null;

    private String generateCode () {
        Long codeL = System.nanoTime();
        String codeStr = Long.toString(codeL);
        codeStr = codeStr.substring(codeStr.length() - 6);
        return codeStr;
    }

    /**
     * 获取短信验证码
     *
     * @param phone
     * @throws Exception
     */
    @ApiOperation(value = "获取短信验证码", notes = "登录找回密码，获取短信验证码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "phone", value = "手机号", required = true, dataType = "String"),
            @ApiImplicitParam(name = "loginAccount", value = "登录账号", required = false, dataType = "String")
    })
    @GetMapping(value = "/user/getSmsMessage")
    public Map<String, Object> getSmsMessage(@RequestParam(value="phone") String phone,
                                           @RequestParam(value="loginAccount", required=false) String loginAccount) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        Map<String, Object> map = null;
        // 登录账号不为空是标识通过账号找回
        if (StringUtils.isNotBlank(loginAccount)) {
            map = checkAccount(loginAccount, phone, null);
            if (map==null || "0".equals(map.get("result"))) {
                resultMap.put("result", "0");
                resultMap.put("msg", "请输入已注册的手机号！");
                return resultMap;
            }
        }
        String captcha  = generateCode();
        String messageContent = "【苏州市农业农村云平台】 验证码：" + captcha ;
        HttpHeaders httpHeaders = new HttpHeaders();
        MediaType type = MediaType.parseMediaType("application/json;charset=UTF-8");
        httpHeaders.setContentType(type);
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("phone", phone);
        paramMap.put("messageTitle", "验证码");
        paramMap.put("messageContent", messageContent);
        HttpEntity<Map<String, Object>> objectHttpEntity = new HttpEntity<>(paramMap, httpHeaders);
        restTemplate.postForObject(SEND_SMS_Message, objectHttpEntity, String.class);
        System.out.println(messageContent);
        // 将生成的验证码保存在缓存中
        verifyCodeMap.put(phone, captcha);
        resultMap.put("result", "1");
        resultMap.put("msg", "验证码发送成功！");
        return resultMap;
    }

    /**
     * 获取邮箱验证码
     *
     * @param emailAddress
     * @throws Exception
     */
    @ApiOperation(value = "获取邮箱验证码", notes = "登录找回密码，获取邮箱验证码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "emailAddress", value = "邮箱地址", required = true, dataType = "String"),
            @ApiImplicitParam(name = "loginAccount", value = "登录账号", required = false, dataType = "String")
    })
    @GetMapping(value = "/user/getEmailMessage")
    public Map<String, Object> getEmailMessage(@RequestParam("emailAddress") String emailAddress,
                            @RequestParam(value="loginAccount", required=false) String loginAccount) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        Map<String, Object> map = null;
        // 登录账号不为空是标识通过账号找回
        if (StringUtils.isNotBlank(loginAccount)) {
            map = checkAccount(loginAccount, null, emailAddress);
            if (map==null || "0".equals(map.get("result"))) {
                resultMap.put("result", "0");
                resultMap.put("msg", "请输入已注册的邮箱！");
                return resultMap;
            }
        }
        String captcha  = generateCode();
        String mailContent = "【苏州市农业农村云平台】 验证码：" + captcha ;
        HttpHeaders httpHeaders = new HttpHeaders();
        MediaType type = MediaType.parseMediaType("application/json;charset=UTF-8");
        httpHeaders.setContentType(type);
        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("mailbox", "苏州市农业农村云平台");
        paramMap.put("emailAddress", emailAddress);
        paramMap.put("mailboxTitle", "验证码");
        paramMap.put("messageContent", mailContent);
        HttpEntity<Map<String, Object>> objectHttpEntity = new HttpEntity<>(paramMap, httpHeaders);
        restTemplate.postForObject(SEND_Email_Message, objectHttpEntity, String.class);
        System.out.println(mailContent);
        // 将生成的验证码保存在缓存中
        verifyCodeMap.put(emailAddress, captcha);
        resultMap.put("result", "1");
        resultMap.put("msg", "验证码发送成功！");
        return resultMap;
    }

    /**
     * 修改密码
     *
     * @param newPassword
     * @param loginAccount
     * @throws Exception
     */
    @ApiOperation(value = "根据用户账号修改密码", notes = "根据用户账号修改密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "newPassword", value = "新密码", required = true, dataType = "String"),
            @ApiImplicitParam(name = "loginAccount", value = "登录账号", required = true, dataType = "String"),
            @ApiImplicitParam(name = "verificationCode", value = "验证码", required = true, dataType = "String")
    })
    @PostMapping("/editUserInfo")
    public Map<String, Object> editUserInfo(@RequestParam("newPassword") String newPassword,
                               @RequestParam("loginAccount") String loginAccount,
                               @RequestParam("verificationCode") String verificationCode) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        if (StringUtils.isNotBlank(loginAccount.trim())) {
            StringBuilder sb = new StringBuilder();
            sb.append("http://manager-server//account/findByloginAccount?loginAccount=").append(loginAccount);
            return editPwd(newPassword, verificationCode, sb.toString(), null);
        } else {
            resultMap.put("msg", "手机号不能为空");
        }
        return resultMap;
    }

    /**
     * 修改密码
     *
     * @param newPassword
     * @param phone
     * @throws Exception
     */
    @ApiOperation(value = "根据手机号修改密码", notes = "根据手机号修改密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "newPassword", value = "新密码", required = true, dataType = "String"),
            @ApiImplicitParam(name = "phone", value = "手机号", required = true, dataType = "String"),
            @ApiImplicitParam(name = "verificationCode", value = "验证码", required = true, dataType = "String")
    })
    @PostMapping("/editPwdByPhone")
    public Map<String, Object> editPwdByPhone(@RequestParam("newPassword") String newPassword,
                                            @RequestParam("phone") String phone,
                                            @RequestParam("verificationCode") String verificationCode) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        if (StringUtils.isNotBlank(phone.trim())) {
            StringBuilder sb = new StringBuilder();
            sb.append("http://manager-server//account/findAccountByPhone?phone=").append(phone);
            return editPwd(newPassword, verificationCode, sb.toString(), phone);
        } else {
            resultMap.put("msg", "手机号不能为空");
        }
        return resultMap;
    }
    /**
     * 修改密码
     *
     * @param newPassword
     * @param email
     * @throws Exception
     */
    @ApiOperation(value = "根据邮箱修改密码", notes = "根据邮箱修改密码")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "newPassword", value = "新密码", required = true, dataType = "String"),
            @ApiImplicitParam(name = "email", value = "邮箱", required = true, dataType = "String"),
            @ApiImplicitParam(name = "verificationCode", value = "验证码", required = true, dataType = "String")
    })
    @PostMapping("/editPwdByEmail")
    public Map<String, Object> editPwdByEmail(@RequestParam("newPassword") String newPassword,
                                              @RequestParam("email") String email,
                                              @RequestParam("verificationCode") String verificationCode) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        if (StringUtils.isNotBlank(email.trim())) {
            StringBuilder sb = new StringBuilder();
            sb.append("http://manager-server//account/findAccountByEmail?email=").append(email);
            return editPwd(newPassword, verificationCode, sb.toString(), email);
        } else {
            resultMap.put("msg", "邮箱不能为空");
        }
        return resultMap;
    }

    private Map<String, Object> editPwd(String newPassword, String verificationCode, String url, String verifyCodeKey) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        try {
            if (StringUtils.isBlank(verificationCode)) {
                resultMap.put("result", "0");
                resultMap.put("msg", "验证码为空！");
                return resultMap;
            }
            if (verifyCodeMap.get(verifyCodeKey)!=null && verificationCode.equals(verifyCodeMap.get(verifyCodeKey))) {
                Map<String, Object> map = restTemplate.getForObject(url, Map.class);
                if (map!=null && map.get("USER_ACCT_ID")!=null) {
                    MultiValueMap<String, Object> paramMap = new LinkedMultiValueMap<String, Object>();
                    paramMap.add("newPassword", newPassword);
                    paramMap.add("userAcctId", map.get("USER_ACCT_ID"));
                    String resultStr = restTemplate.postForObject("http://manager-server//account/passwordEdit", paramMap, String.class);
                    if ("密码修改成功".equals(resultStr)) {
                        // 修改完成密码以后删除对应的验证码，释放内存
                        verifyCodeMap.remove(verifyCodeKey);
                        resultMap.put("result", "1");
                        resultMap.put("msg", "密码修改成功！");
                    }
                }
            } else {
                resultMap.put("result", "0");
                resultMap.put("msg", "请输入正确的验证码！");
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            resultMap.put("result", "0");
        }
        return resultMap;
    }

    /**
     * 检查用户名是否有效
     * @param loginAccount
     * @param phone
     * @param emailAddress
     * @return
     * @throws Exception
     */
    @ApiOperation(value = "检查用户名是否有效", notes = "检查用户名是否有效")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "loginAccount", value = "登录账号", required = true, dataType = "String"),
            @ApiImplicitParam(name = "phone", value = "手机号", required = false, paramType = "string"),
            @ApiImplicitParam(name = "emailAddress", value = "邮箱", required = false, paramType = "string")
    })
    @GetMapping("/checkAccount")
    public Map<String, Object> checkAccount(@RequestParam("loginAccount") String loginAccount,
                                            @RequestParam(value="phone", required=false) String phone,
                                            @RequestParam(value="emailAddress", required=false) String emailAddress) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        resultMap.put("result", "0");
        try {
            if (StringUtils.isNotBlank(loginAccount.trim())) {
                StringBuilder sb = new StringBuilder();
                if (StringUtils.isNotBlank(phone)) {
                    sb.append("&").append("phone=").append(phone);
                }
                if (StringUtils.isNotBlank(emailAddress)) {
                    sb.append("&").append("emailAddress=").append(emailAddress);
                }
                Map<String, Object> map = restTemplate.getForObject("http://manager-server//account/findByloginAccount?loginAccount="+loginAccount+sb, Map.class);
                if (map!=null) {
                    resultMap.put("result", "1");
                    resultMap.put("msg", map);
                } else {
                    resultMap.put("result", "0");
                    resultMap.put("msg", "该账号不存在！");
                }
            } else {
                resultMap.put("result", "0");
                resultMap.put("msg", "请输入账号！");
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return resultMap;
    }

}
