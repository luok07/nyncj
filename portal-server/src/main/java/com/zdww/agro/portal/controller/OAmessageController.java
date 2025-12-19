package com.zdww.agro.portal.controller;

import com.alibaba.fastjson.JSONObject;
import com.netflix.ribbon.proxy.annotation.Http;
import com.zdww.agro.portal.model.SysMessage;
import com.zdww.agro.portal.service.PortalAccessAppService;
import com.zdww.agro.portal.service.SysMessageService;
import com.zdww.agro.utils.JsonUtil;
import com.zdww.agro.utils.TimeHelper;
import com.zdww.agro.utils.UUIDTool;
import io.swagger.annotations.ApiOperation;
import org.apache.http.HttpEntity;
import org.apache.http.NameValuePair;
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
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/syncMessage")
public class OAmessageController {
    private Logger logger = LoggerFactory.getLogger(OAmessageController.class);
    @Autowired
    private SysMessageService sysMessageService;

    @GetMapping(value = "/getMessageTotal")
    @ApiOperation("从协同办公获取消息总数")
    public Map<String,Object> getMessageTotal(String userName){
        Map<String,Object> retMap = new HashMap<>();
        Map<String,Object> countMap = new HashMap<>();
        String apiUrl1 = "http://2.46.2.40:8501/oarest9V7/rest/oagxh/handle_getAllCount_tothird";
        StringBuilder param = new StringBuilder();
        param.append("{\"username\":").append("\"").append(userName).append("\"").append("}");
        Map<String,String> paramMap = new HashMap<>();
        paramMap.put("params",param.toString());
        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();
        HttpPost httpPost1 = new HttpPost(apiUrl1);
        List<NameValuePair> pairs = new ArrayList<NameValuePair>();
        for (Map.Entry<String, String> entry : paramMap.entrySet()) {
            pairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        }
        CloseableHttpResponse CloseableHttpResponse1 = null;
        int unhandleTotal = 0;
        int handleTotal = 0;
        int unreadTotal = 0;
        try{
            httpPost1.addHeader("Content-Type","application/x-www-form-urlencoded");
            httpPost1.setEntity(new UrlEncodedFormEntity(pairs, "UTF-8"));
            CloseableHttpResponse1 = closeableHttpClient.execute(httpPost1);
            if (CloseableHttpResponse1 != null && CloseableHttpResponse1.getStatusLine().getStatusCode() == 200) {
                HttpEntity entity = CloseableHttpResponse1.getEntity();
                String result = entityToString(entity);
                if (!StringUtils.isEmpty(result)) {
                    JSONObject jsonObject = JSONObject.parseObject(result);
                    String content = jsonObject.get("custom").toString();
                    if(!StringUtils.isEmpty(content)) {
                        Map<String, Object> dataMap = JsonUtil.readJsonMap(content);
                        Map<String, Object> totalMap = (Map<String, Object>) dataMap.get("countlist");
                        unhandleTotal = totalMap.get("unhandlecount") == null ? 0 : Integer.valueOf(totalMap.get("unhandlecount").toString());
                        handleTotal = totalMap.get("donecount") == null ? 0 : Integer.valueOf(totalMap.get("donecount").toString());
                        unreadTotal = totalMap.get("unreadcount") == null ? 0 : Integer.valueOf(totalMap.get("unreadcount").toString());

                    }
                }
            }
            countMap.put("unhandleTotal",unhandleTotal);
            countMap.put("handleTotal",handleTotal);
            countMap.put("unreadTotal",unreadTotal);
            sysMessageService.insetOrUpdateMessageTotal(userName,unhandleTotal,handleTotal,unreadTotal);
            retMap.put("code",1);
            retMap.put("msg","消息获取成功");
            retMap.put("data",countMap);
        }catch (Exception e){
            logger.error("从协同办公获取消息总数：{}", e.getMessage(), e);
        }
        return retMap;
    }


    @GetMapping(value = "/getUnhandleList")
    @ApiOperation("从协同办公获取待办消息")
    public Map<String,Object> getUnhandleList(String userName,int page,int pageSize){
        Map<String,Object> retMap = new HashMap<>();
        String apiUrl1 = "http://2.46.2.40:8501/oarest9V7/rest/oagxh/handle_getunhandlelist_tothird";
        StringBuilder param = new StringBuilder();
        param.append("{\"username\":").append("\"").append(userName).append("\"").append(",\"currentpageindex\":").append(page).
                append(",\"pagesize\":").append(pageSize).append("}");
        Map<String,String> paramMap = new HashMap<>();
        paramMap.put("params",param.toString());
        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();
        HttpPost httpPost1 = new HttpPost(apiUrl1);
        List<NameValuePair> pairs = new ArrayList<NameValuePair>();
        for (Map.Entry<String, String> entry : paramMap.entrySet()) {
            pairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        }
        CloseableHttpResponse CloseableHttpResponse1 = null;
        List<Map<String,Object>> list = null;
        try{
            httpPost1.addHeader("Content-Type","application/x-www-form-urlencoded");
            httpPost1.setEntity(new UrlEncodedFormEntity(pairs, "UTF-8"));
            CloseableHttpResponse1 = closeableHttpClient.execute(httpPost1);
            if (CloseableHttpResponse1 != null && CloseableHttpResponse1.getStatusLine().getStatusCode() == 200) {
                HttpEntity entity = CloseableHttpResponse1.getEntity();
                String result = entityToString(entity);
                if(!StringUtils.isEmpty(result)){
                    JSONObject jsonObject=JSONObject.parseObject(result);
                    String content = jsonObject.get("custom").toString();
                    if(!StringUtils.isEmpty(content)){
                        Map<String,Object> dataMap = JsonUtil.readJsonMap(content);
                        list = (List<Map<String,Object>>)dataMap.get("unhandlelist");

                    }

                }
            }
            retMap.put("code",1);
            retMap.put("msg","消息获取成功");
            retMap.put("data",list);
        }catch (Exception e){
            retMap.put("code",0);
            retMap.put("msg","消息获取失败");
            logger.error("从协同办公获取待办消息：{}", e.getMessage(), e);
        }
        return retMap;
    }

    @GetMapping(value = "/getHandleList")
    @ApiOperation("从协同办公获取已办消息")
    public Map<String,Object> getHandleList(String userName,int page,int pageSize){
        Map<String,Object> retMap = new HashMap<>();
        String apiUrl2 = "http://2.46.2.40:8501/oarest9V7/rest/oagxh/handle_getDonehandlelist_tothird";
        StringBuilder param = new StringBuilder();
        param.append("{\"username\":").append("\"").append(userName).append("\"").append(",\"currentpageindex\":").append(page).
                append(",\"pagesize\":").append(pageSize).append("}");
        Map<String,String> paramMap = new HashMap<>();
        paramMap.put("params",param.toString());
        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();
        HttpPost httpPost1 = new HttpPost(apiUrl2);
        List<NameValuePair> pairs = new ArrayList<NameValuePair>();
        for (Map.Entry<String, String> entry : paramMap.entrySet()) {
            pairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        }
        CloseableHttpResponse CloseableHttpResponse1 = null;
        List<Map<String,Object>> list = null;
        try{
            httpPost1.addHeader("Content-Type","application/x-www-form-urlencoded");
            httpPost1.setEntity(new UrlEncodedFormEntity(pairs, "UTF-8"));
            CloseableHttpResponse1 = closeableHttpClient.execute(httpPost1);
            if (CloseableHttpResponse1 != null && CloseableHttpResponse1.getStatusLine().getStatusCode() == 200) {
                HttpEntity entity = CloseableHttpResponse1.getEntity();
                String result = entityToString(entity);
                if(!StringUtils.isEmpty(result)){
                    JSONObject jsonObject=JSONObject.parseObject(result);
                    String content = jsonObject.get("custom").toString();
                    if(!StringUtils.isEmpty(content)){
                        Map<String,Object> dataMap = JsonUtil.readJsonMap(content);
                        list = (List<Map<String,Object>>)dataMap.get("handlelist");

                    }

                }
            }
            retMap.put("code",1);
            retMap.put("msg","消息获取成功");
            retMap.put("data",list);
        }catch (Exception e){
            retMap.put("code",0);
            retMap.put("msg","消息获取失败");
            logger.error("从协同办公获取已办消息：{}", e.getMessage(), e);
        }
        return retMap;
    }

    @GetMapping(value = "/getUnreadList")
    @ApiOperation("从协同办公获取待阅消息")
    public Map<String,Object> getUnreadList(String userName,int page,int pageSize){
        Map<String,Object> retMap = new HashMap<>();
        String apiUrl3 = "http://2.46.2.40:8501/oarest9V7/rest/oagxh/handle_getunreadlist_tothird";
        StringBuilder param = new StringBuilder();
        param.append("{\"username\":").append("\"").append(userName).append("\"").append(",\"currentpageindex\":").append(page).
                append(",\"pagesize\":").append(pageSize).append("}");
        Map<String,String> paramMap = new HashMap<>();
        paramMap.put("params",param.toString());
        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();
        HttpPost httpPost1 = new HttpPost(apiUrl3);
        List<NameValuePair> pairs = new ArrayList<NameValuePair>();
        for (Map.Entry<String, String> entry : paramMap.entrySet()) {
            pairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        }
        CloseableHttpResponse CloseableHttpResponse1 = null;
        List<Map<String,Object>> list = null;
        try{
            httpPost1.addHeader("Content-Type","application/x-www-form-urlencoded");
            httpPost1.setEntity(new UrlEncodedFormEntity(pairs, "UTF-8"));
            CloseableHttpResponse1 = closeableHttpClient.execute(httpPost1);
            if (CloseableHttpResponse1 != null && CloseableHttpResponse1.getStatusLine().getStatusCode() == 200) {
                HttpEntity entity = CloseableHttpResponse1.getEntity();
                String result = entityToString(entity);
                if(!StringUtils.isEmpty(result)){
                    JSONObject jsonObject=JSONObject.parseObject(result);
                    String content = jsonObject.get("custom").toString();
                    if(!StringUtils.isEmpty(content)){
                        Map<String,Object> dataMap = JsonUtil.readJsonMap(content);
                        list = (List<Map<String,Object>>)dataMap.get("unreadlist");

                    }

                }
            }
            retMap.put("code",1);
            retMap.put("msg","消息获取成功");
            retMap.put("data",list);
        }catch (Exception e){
            retMap.put("code",0);
            retMap.put("msg","消息获取失败");
            logger.error("从协同办公获取待阅消息：{}", e.getMessage(), e);
        }
        return retMap;
    }

    @GetMapping(value = "/getMailList")
    @ApiOperation("从协同办公获取待阅邮件")
    public Map<String,Object> getMailList(String userName,int page,int pageSize){
        Map<String,Object> retMap = new HashMap<>();
        String apiUrl3 = "http://2.46.2.40:8501/oarest9V7/rest/oagxh/mail_getunreadlist_v7";
        StringBuilder param = new StringBuilder();
        param.append("{\"username\":").append("\"").append(userName).append("\"").append(",\"keyword\":")
                .append("\"\"").append(",\"currentpageindex\":").append("\"").append(page).append("\"").
                append(",\"pagesize\":").append("\"").append(pageSize).append("\"").append(",\"searchtype\":").append("\"\"").append("}");
        Map<String,String> paramMap = new HashMap<>();
        paramMap.put("params",param.toString());
        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();
        HttpPost httpPost1 = new HttpPost(apiUrl3);
        List<NameValuePair> pairs = new ArrayList<NameValuePair>();
        for (Map.Entry<String, String> entry : paramMap.entrySet()) {
            pairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        }
        CloseableHttpResponse CloseableHttpResponse1 = null;
        List<Map<String,Object>> list = null;
        try{
            httpPost1.addHeader("Content-Type","application/x-www-form-urlencoded");
            httpPost1.setEntity(new UrlEncodedFormEntity(pairs, "UTF-8"));
            CloseableHttpResponse1 = closeableHttpClient.execute(httpPost1);
            if (CloseableHttpResponse1 != null && CloseableHttpResponse1.getStatusLine().getStatusCode() == 200) {
                HttpEntity entity = CloseableHttpResponse1.getEntity();
                String result = entityToString(entity);
                if(!StringUtils.isEmpty(result)){
                    JSONObject jsonObject=JSONObject.parseObject(result);
                    String content = jsonObject.get("custom").toString();
                    if(!StringUtils.isEmpty(content)){
                        Map<String,Object> dataMap = JsonUtil.readJsonMap(content);
                        list = (List<Map<String,Object>>)dataMap.get("maillist");
                    }

                }
            }
            retMap.put("code",1);
            retMap.put("msg","未读邮件获取成功");
            retMap.put("data",list);
        }catch (Exception e){
            retMap.put("code",0);
            retMap.put("msg","未读邮件获取失败");
            logger.error("从协同办公获取未读邮件：{}", e.getMessage(), e);
        }
        return retMap;
    }

    @GetMapping(value = "/getOATotalMail")
    @ApiOperation("从协同办公获取未读邮件总数")
    public Map<String,Object> getOATotalMail(String userName){
        Map<String,Object> retMap = new HashMap<>();
        Map<String,Object> countMap = new HashMap<>();
        String apiUrl1 = "http://2.46.2.40:8501/oarest9V7/rest/oagxh/mail_getunreceivecount_v7";
        StringBuilder param = new StringBuilder();
        param.append("{\"username\":").append("\"").append(userName).append("\"").append("}");
        Map<String,String> paramMap = new HashMap<>();
        paramMap.put("params",param.toString());
        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();
        HttpPost httpPost1 = new HttpPost(apiUrl1);
        List<NameValuePair> pairs = new ArrayList<NameValuePair>();
        for (Map.Entry<String, String> entry : paramMap.entrySet()) {
            pairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        }
        CloseableHttpResponse CloseableHttpResponse1 = null;
        int unreadTotal = 0;
        try{
            httpPost1.addHeader("Content-Type","application/x-www-form-urlencoded");
            httpPost1.setEntity(new UrlEncodedFormEntity(pairs, "UTF-8"));
            CloseableHttpResponse1 = closeableHttpClient.execute(httpPost1);
            if (CloseableHttpResponse1 != null && CloseableHttpResponse1.getStatusLine().getStatusCode() == 200) {
                HttpEntity entity = CloseableHttpResponse1.getEntity();
                String result = entityToString(entity);
                if (!StringUtils.isEmpty(result)) {
                    JSONObject jsonObject = JSONObject.parseObject(result);
                    String content = jsonObject.get("custom").toString();
                    if(!StringUtils.isEmpty(content)) {
                        Map<String, Object> dataMap = JsonUtil.readJsonMap(content);
                        unreadTotal = dataMap.get("totalnumcount") == null ? 0 : Integer.valueOf(dataMap.get("totalnumcount").toString());
                    }
                }
            }
            countMap.put("unreadMailTotal",unreadTotal);
            sysMessageService.updateMailTotal(userName,unreadTotal);
            retMap.put("code",1);
            retMap.put("msg","未读邮件总数获取成功");
            retMap.put("data",countMap);
        }catch (Exception e){
            logger.error("从协同办公获取未读邮件总数：{}", e.getMessage(), e);
        }
        return retMap;
    }

    @GetMapping(value = "/getTodayHandleTotal")
    @ApiOperation("从协同办公获取今日已办消息总数")
    public Map<String,Object> getTodayHandleTotal(String userName,int page,int pageSize){
        Map<String,Object> retMap = new HashMap<>();
        String apiUrl2 = "http://2.46.2.40:8501/oarest9V7/rest/oagxh/handle_getDonehandlelist_tothird";
        StringBuilder param = new StringBuilder();
        param.append("{\"username\":").append("\"").append(userName).append("\"").append(",\"currentpageindex\":").append(page).
                append(",\"pagesize\":").append(pageSize).append("}");
        Map<String,String> paramMap = new HashMap<>();
        paramMap.put("params",param.toString());
        CloseableHttpClient closeableHttpClient = HttpClients.createDefault();
        HttpPost httpPost1 = new HttpPost(apiUrl2);
        List<NameValuePair> pairs = new ArrayList<NameValuePair>();
        for (Map.Entry<String, String> entry : paramMap.entrySet()) {
            pairs.add(new BasicNameValuePair(entry.getKey(), entry.getValue()));
        }
        CloseableHttpResponse CloseableHttpResponse1 = null;
        List<Map<String,Object>> list = null;
        int total = 0;
        try{
            httpPost1.addHeader("Content-Type","application/x-www-form-urlencoded");
            httpPost1.setEntity(new UrlEncodedFormEntity(pairs, "UTF-8"));
            CloseableHttpResponse1 = closeableHttpClient.execute(httpPost1);
            if (CloseableHttpResponse1 != null && CloseableHttpResponse1.getStatusLine().getStatusCode() == 200) {
                HttpEntity entity = CloseableHttpResponse1.getEntity();
                String result = entityToString(entity);
                if(!StringUtils.isEmpty(result)){
                    JSONObject jsonObject=JSONObject.parseObject(result);
                    String content = jsonObject.get("custom").toString();
                    if(!StringUtils.isEmpty(content)){
                        Map<String,Object> dataMap = JsonUtil.readJsonMap(content);
                        list = (List<Map<String,Object>>)dataMap.get("handlelist");
                        logger.info("已办消息数量===="+list.size());
                        total = getTotalNum(list);
                        logger.info("今日已办消息数量===="+total);
                        sysMessageService.updateTodayHandleNum(userName,total);
                    }

                }
            }
            retMap.put("code",1);
            retMap.put("msg","从协同办公获取今日已办消息");
            retMap.put("data",total);
        }catch (Exception e){
            retMap.put("code",0);
            retMap.put("msg","消息获取失败");
            logger.error("从协同办公获取今日已办消息：{}", e.getMessage(), e);
        }
        return retMap;
    }

    private synchronized int getTotalNum(List<Map<String,Object>> list){
        int num = 0;
        for(Map<String,Object> map : list){
            if(map.get("generatedate").toString().substring(0,10).equals(TimeHelper.getCurrentDate())){
               num ++;
            }
        }
        return num;
    }
//    @GetMapping(value = "/getOAMessageTotal")
//    @ApiOperation("从协同办公获取消息总数")
//    public List<Map<String,Object>> getOAMessageTotal(HttpServletRequest request){
//        String userId = request.getHeader("uid");
//        List<Map<String,Object>> retList = new ArrayList<>();
//        try{
//            String loginAccount = accessAppService.getAccountByUserId(userId);
//            Map<String,Object> map1 = getMessageTotal(loginAccount);
//            Map<String,Object> map2 = getOATotalMail(loginAccount);
//            Map<String,Object> newMap1 = new HashMap<>();
//            newMap1.put("item","待办消息");
//            newMap1.put("num",map1.get("unhandleTotal"));
//            Map<String,Object> newMap2 = new HashMap<>();
//            newMap2.put("item","已办消息");
//            newMap2.put("num",map1.get("handleTotal"));
//            Map<String,Object> newMap3 = new HashMap<>();
//            newMap3.put("item","待阅消息");
//            newMap3.put("num",map1.get("unreadTotal"));
//            Map<String,Object> newMap4 = new HashMap<>();
//            newMap4.put("item","待阅邮件");
//            newMap4.put("num",map2.get("unreadMailTotal"));
//            retList.add(newMap1);
//            retList.add(newMap2);
//            retList.add(newMap3);
//            retList.add(newMap4);
//        }catch (Exception e){
//            logger.error("从协同办公获取消息总数异常：{}", e.getMessage(), e);
//        }
//        return retList;
//    }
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
