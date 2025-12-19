/**
 * Copyright 中国电信甘肃万维公司 All rights reserved.
 * 中国电信甘肃万维公司 专有/保密源代码,未经许可禁止任何人通过任何* 渠道使用、修改源代码.
 */
package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.service.SysAccountService;
import com.zdww.agro.manager.utils.CookieUtil;
import com.zdww.agro.manager.utils.JsonUtil;
import com.zdww.agro.manager.utils.StringHelper;
import com.zdww.agro.manager.utils.TimeHelper;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.binary.StringUtils;
import org.apache.http.HttpStatus;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.EntityUtils;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.*;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.HttpGet;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;


/**

 * <p>类描述 :大数据平台系统集成控制器         </p>
 *
 *
 * @version 1.0.0
 * @author <a href=" ">xiaoli</a>
 */

@RestController
public class SysJoinController{
	private static Logger logger = LoggerFactory.getLogger(SysJoinController.class);
	@Resource(name = "sysAccountServiceImpl")
	private SysAccountService sysAccountService;

	@RequestMapping(value = "/join", method = RequestMethod.GET)
	@ResponseBody
	public ModelAndView join(String code,Model model,HttpServletRequest request,HttpServletResponse response)  throws Exception {
		ModelAndView modelAndView = null;
		if(StringHelper.isNotBlack(code)) {
			try {
				/*String url = "http://localhost:8888/uaa/oauth/token?grant_type=authorization_code&code=" + code + "&client_id=MbZ3wH&client_secret=9690c471b34442b79b4f1f1d7681bb35&redirect_uri=http://localhost:8090/join";
				String ret = postMap(url, new HashMap<String, String>());
				logger.info("get request response info is :" + ret);

				Map<String, Object> map = JsonUtil.readJsonMap(ret);
				String accessToken = map.get("access_token").toString();
				logger.info("access_toke:" + accessToken);

				String userUrl = "http://localhost:8888/uaa/oauth/check_token";
				String param = "?token=" + accessToken;
				String userAccount = createBaiscStream(userUrl + param);

				logger.info("user_account:" + userAccount);
				Map<String, Object> userMap = JsonUtil.readJsonMap(userAccount);
				String userName = userMap.get("user_name").toString();

				logger.info("user_name:" + userName);
				// 获取用户的基本信息
				Map<String, Object> sysAccount = sysAccountService.getSysAccountByLoginName(userName);
				CookieUtil.addCookie("userName_MbZ3wH", sysAccount.get("userName").toString(), 1000, response);
				CookieUtil.addCookie("authorization_MbZ3wH", accessToken, 1000, response);
				CookieUtil.addCookie("account_MbZ3wH", userName, 1000, response);
				CookieUtil.addCookie("accountId_MbZ3wH", sysAccount.get("userAcctId").toString(), 1000, response);
				CookieUtil.addCookie("mechanismId_MbZ3wH", sysAccount.get("mechanismId").toString(), 1000, response);
				// 获取刷新token，token过期时间
				String refreshTokenUrl = "http://localhost:8091/refreshToken";
				String refreshTokenParam = "?userName=" + userName;
				String refreshToken = createBaiscStream(refreshTokenUrl + refreshTokenParam);
				Map<String, Object> refreshTokenMap = JsonUtil.readJsonMap(refreshToken);
				CookieUtil.addCookie("authorization_MbZ3wH", refreshTokenMap.get("authorization").toString(), 1000, response);
				CookieUtil.addCookie("refreshedtoken_MbZ3wH", refreshTokenMap.get("refreshedToken").toString(), 1000, response);
				CookieUtil.addCookie("expirationdate_MbZ3wH", refreshTokenMap.get("expirationdate").toString(), 1000, response);
				CookieUtil.addCookie("refreshedtokenexpirationdate_MbZ3wH", refreshTokenMap.get("refreshedtokenexpirationdate").toString(), 1000, response);*/
			} catch (Exception e) {
				logger.error("认证失败：" + e.getMessage());
			}
			modelAndView = new ModelAndView("redirect:http://localhost:8088/base/welcome");
		}
		return modelAndView;
	}

	/**
	 * 发送post请求，参数用map接收
	 * @param url 地址
	 * @param map 参数
	 * @return 返回值
	 */
	/*public String postMap(String url,Map<String,String> map) {
		String result = null;
		CloseableHttpClient httpClient = HttpClients.createDefault();
		HttpPost post = new HttpPost(url);
		List<NameValuePair> pairs = new ArrayList<NameValuePair>();
		for(Map.Entry<String,String> entry : map.entrySet())
		{
			pairs.add(new BasicNameValuePair(entry.getKey(),entry.getValue()));
		}
		CloseableHttpResponse response = null;
		try {
			post.setEntity(new UrlEncodedFormEntity(pairs,"UTF-8"));
			response = httpClient.execute(post);
			if(response != null && response.getStatusLine().getStatusCode() == 200)
			{
				HttpEntity entity = response.getEntity();
				result = entityToString(entity);
			}
			return result;
		} catch (UnsupportedEncodingException e) {
			logger.error(e.getMessage());
		} catch (ClientProtocolException e) {
			logger.error(e.getMessage());
		} catch (IOException e) {
			logger.error(e.getMessage());
		}finally {
			try {
				httpClient.close();
				if(response != null)
				{
					response.close();
				}
			} catch (IOException e) {
				logger.error(e.getMessage());
			}

		}
		return null;
	}*/

	/*
	 *  url： 请求的url
	 *  requestDTO： post请求的url
	 *  此处根据自己需求更改为post请求还是其他请求
	 */
	private String createBaiscStream(String url_str) {
		CloseableHttpClient httpclient = null;
		// 用户名:密码
		String encoding = new String(Base64.encodeBase64(StringUtils.getBytesUtf8("MbZ3wH:9690c471b34442b79b4f1f1d7681bb35")));
		JSONObject objs = null;
		try {
			httpclient = HttpClients.createDefault();
			HttpGet httpget = new HttpGet(url_str);
			// 向header中设置参数
			//httpget.addHeader("Authorization", "Basic " + encoding);
			CloseableHttpResponse response = httpclient.execute(httpget);
			int status = response.getStatusLine().getStatusCode();
			if (HttpStatus.SC_OK == status) {
				HttpEntity entity = response.getEntity();
				if (null == entity) {
					return "";
				}
				BufferedReader isr = new BufferedReader(new InputStreamReader(entity.getContent()));
				String line = null;
				StringBuilder sb = new StringBuilder();
				while ((line = isr.readLine()) != null) {
					sb.append(line);
				}
				// 接口返回的是json数据
				objs = new JSONObject(sb.toString());
			}
			httpclient.close();

		}catch(Exception ex){
			logger.error(ex.getMessage());
		}finally {
			if(httpclient != null){
				try {
					httpclient.close();
				}catch (IOException e){
					logger.error(e.getMessage());
				}

			}
		}
		String objStr = "";
		if(objs != null){
			objStr = objs.toString();
		}
		return objStr;
	}

	/*
	 *  url： 请求的url
	 *  requestDTO： post请求的url
	 *  此处根据自己需求更改为post请求还是其他请求
	 */
	private String createBearerStream(String url_str,String bearerString) {
		//我们可以使用一个Builder来设置UA字段，然后再创建HttpClient对象
		HttpClientBuilder builder = HttpClients.custom();
		//对照UA字串的标准格式理解一下每部分的意思
		builder.setUserAgent("Mozilla/5.0(Windows;U;Windows NT 5.1;en-US;rv:0.9.4)");
		CloseableHttpClient httpclient = builder.build();
		JSONObject objs = null;
		try {
			HttpGet httpget = new HttpGet(url_str);
			// 向header中设置参数
			httpget.addHeader("Authorization", "Bearer " + bearerString);
			CloseableHttpResponse response = httpclient.execute(httpget);
			int status = response.getStatusLine().getStatusCode();
			if (HttpStatus.SC_OK == status) {
				HttpEntity entity = response.getEntity();
				String respContent = EntityUtils.toString(entity , "GBK").trim();
				if (null == entity) {
					return "";
				}
				// Document doc = Jsoup.parse(entity.getContent(), "UTF-8", ""); 可直接用jsoup接收为网页
				// entity.getContent内容流, 该api返回的是json字符串
				BufferedReader isr = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(respContent.getBytes())));
				String line = null;
				StringBuilder sb = new StringBuilder();
				while ((line = isr.readLine()) != null) {
					sb.append(line);
				}
				// 接口返回的是json数据
				objs = new JSONObject(sb.toString());
			}
			httpclient.close();

		}catch(Exception ex){
			logger.error(ex.getMessage());
		}
		String objStr = "";
		if(objs != null){
			objStr = objs.toString();
		}
		return objStr;
	}


	private String entityToString(HttpEntity entity) throws IOException {
		String result = null;
		if(entity != null)
		{
			long lenth = entity.getContentLength();
			if(lenth != -1 && lenth < 2048)
			{
				result = EntityUtils.toString(entity,"UTF-8");
			}else {
				InputStreamReader reader1 = new InputStreamReader(entity.getContent(), "UTF-8");
				CharArrayBuffer buffer = new CharArrayBuffer(2048);
				char[] tmp = new char[1024];
				int l;
				while((l = reader1.read(tmp)) != -1) {
					buffer.append(tmp, 0, l);
				}
				result = buffer.toString();
			}
		}
		return result;
	}

	private String noPasswordLogin(String json){
		return "";
	}
}


