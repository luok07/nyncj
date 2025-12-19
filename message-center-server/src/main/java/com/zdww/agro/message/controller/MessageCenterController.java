package com.zdww.agro.message.controller;

import com.alibaba.fastjson.JSONObject;

import com.alibaba.nacos.common.utils.ConvertUtils;
import com.zdww.agro.message.core.BaseController;
import com.zdww.agro.message.core.SendFileMail;
import com.zdww.agro.message.core.utils.*;
import com.zdww.agro.message.entity.DfmMessageJournal;
import com.zdww.agro.message.entity.MessageCenter;
import com.zdww.agro.message.entity.MessageQuota;
import com.zdww.agro.message.service.IDfmMessageJournalService;
import com.zdww.agro.message.service.IMessageCenterService;
import com.zdww.agro.message.service.IMessageQuotaService;
import org.apache.logging.log4j.util.PropertiesUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;


/**
 * 消息中心管理Controller
 *
 * @author tiancy
 * @date 2021-07-23
 */
@RestController
@RequestMapping("/message")
public class MessageCenterController extends BaseController
{
    @Autowired
    private IMessageCenterService messageCenterService;
    @Autowired
    private IMessageQuotaService messageQuotaService;
    @Autowired
    private IDfmMessageJournalService dfmMessageJournalService;

    @Value("${news.emailAddress}")
    private String emailAddres;
    @Value("${news.emailAddressPassword}")
    private String emailAddressPassword;
    @Value("${news.phone}")
    private String phone;
    @Value("${news.tocken}")
    private String tocken;
    @Value("${news.templateid}")
    private String templateid;
    @Value("${news.url}")
    private String url;
    /**
     * 查询消息中心管理列表
     */
    @GetMapping("/messageList")
    public TableDataInfo list(MessageCenter messageCenter)
    {
        startPage();
        List<MessageCenter> list = messageCenterService.selectMessageCenterList(messageCenter);
        return getDataTable(list);
    }


    /**
     * 获取消息中心管理详细信息
     */
    @GetMapping(value = "/{messageId}")
    public AjaxResult getInfo(@PathVariable("messageId") Long messageId)
    {
        return AjaxResult.success(messageCenterService.selectMessageCenterById(messageId));
    }
    /**
     * 新增消息中心管理
     * messageContent消息内容
     * messageTitle消息标题
     * receiver接收人
     * sendNum发送条数查询
     */
    @GetMapping("/addSystemMessage")
    public AjaxResult add(MessageCenter messageCenter, HttpServletRequest request)
    {
        int addSystemMessage=0;
        try {
            String file_name="send_method";
            Integer sendNum= messageCenterService.selectMessageCenterEmailAddress("系统消息",file_name);
            sendNum=  sendNum+1;
            messageCenter.setSendMethod("系统消息");
            messageCenter.setAppId(request.getHeader("appCode"));
            messageCenter.setAppName(request.getHeader("appName"));
            messageCenter.setSendNum(sendNum.longValue());
            messageCenter.setSendDate(new Date());
            messageCenter.setSendState("发送成功");
            messageCenter.setMessageType("系统消息");
            addSystemMessage=messageCenterService.insertMessageCenter(messageCenter);
        }catch (Exception e){
            logger.info("[新增加系统消息异常]" + ExceptionUtil.getExceptionMessage(e));
        }
        return toAjax(addSystemMessage);
    }

    /**
     * 修改消息中心管理
     */
    @PutMapping
    public AjaxResult edit(@RequestBody MessageCenter messageCenter)
    {
        return toAjax(messageCenterService.updateMessageCenter(messageCenter));
    }

    /**
     * 删除消息中心管理
     */
    @DeleteMapping("/{messageIds}")
    public AjaxResult remove(@PathVariable Long[] messageIds)
    {
        return toAjax(messageCenterService.deleteMessageCenterByIds(messageIds));
    }

    /**
     * 通知类短信
     * param=手机号1|参数1|参数2@手机号2|参数1|参数2&rece
     * @param request
     * @param response
     * @param receiver 接收人
     * @param messageTitle
     * @param messageContent
     * @return
     * @throws ServletException
     * @throws IOException
     */
    @GetMapping(value = "/sendSMS_Message")
    public Map<String ,Object> getVerificationCode(HttpServletRequest request, HttpServletResponse response,
                                                   @RequestParam String receiver, @RequestParam String messageTitle, @RequestParam String messageContent) throws ServletException, IOException {
        MessageCenter messageCenter=new MessageCenter();
        Map<String ,Object> map=new HashMap<String ,Object>();
        String sendStatus="发送成功";
        try {
            //获取引用名称和id
            String appCode=request.getHeader("appCode");
            String appName=request.getHeader("appName");
            String sendStatu="";
            if(StringUtils.isEmpty(appCode)){
                sendStatu="请填写appCode";
                map.put("code",1);
                map.put("msg",sendStatu);
                return map;
            }
            MessageQuota messageQuota= new MessageQuota();
            messageQuota.setAppId(appCode);
            List<MessageQuota> messageQuotaList=messageQuotaService.selectMessageQuotaList(messageQuota);
            if(messageQuotaList.size()<1){
                sendStatu="请先给应用配额";
                map.put("code",1);
                map.put("msg",sendStatu);
                return map;
            }
            messageQuota=messageQuotaList.get(0);
            if(messageQuota.getSurplus()==0) {
                sendStatu = "配额空间不足";
                map.put("code", 1);
                map.put("msg", sendStatu);
                return map;
            }
            JSONObject json = new JSONObject();
            //短信发送
            long timestamp = System.currentTimeMillis();
            System.out.println(timestamp);
            //请求乐讯通API
            String beforSign = "action=sendtemplate&username="+phone+"&password="+SendFileMail.getMD5String(phone)+"&token="+tocken+"&timestamp="+timestamp;
            String postData = "action=sendtemplate&username="+phone+"&password="+SendFileMail.getMD5String(phone)+"&token="+tocken+"&templateid="+templateid+"&param="+receiver+"|"+messageContent+"&rece=json&timestamp="+timestamp+"&sign="+SendFileMail.getMD5String(beforSign);
            String result = SendFileMail.sendPost(url,postData);
            json = JSONObject.parseObject(result);
            //返回状态code
            int code=json.getIntValue("code");
            sendStatu=json.getString("remark");
            map.put("code",code);
            if(json.getIntValue("code") != 0){
                sendStatus="发送失败";
                map.put("msg",sendStatu);
                map.put("code",code);
                /*return map;*/
            }
            map.put("code",code);
            messageCenter.setMessageType("短信");
            messageCenter.setSendDate(new Date());
            messageCenter.setSendState(sendStatus);
            messageCenter.setSendMethod("短信");
            messageCenter.setPhone(phone);
            messageCenter.setAppId(appCode);
            messageCenter.setAppName(appName);
            messageCenter.setReceiver(receiver);
            messageCenter.setMessageTitle(messageTitle);
            messageCenter.setMessageContent(messageContent);
            String file_name="receiver";
            Integer sendNum= messageCenterService.selectMessageCenterEmailAddress(receiver,file_name);
            sendNum=  sendNum+1;
            messageCenter.setSendNum(sendNum.longValue());

            messageCenter.setSendNum(sendNum.longValue());
            //保存发送信息，内容接收人，记录条数
            int row=messageCenterService.insertMessageCenter(messageCenter);
                DfmMessageJournal messageJournal=new DfmMessageJournal();
                messageJournal.setAppId(messageCenter.getAppId());
                messageJournal.setAppName(messageCenter.getAppName());
                messageJournal.setContent(messageCenter.getMessageContent());
                messageJournal.setSendDate(new Date());
                messageJournal.setTypeName("短信");
                dfmMessageJournalService.insertDfmMessageJournal(messageJournal);
                if(code==0){
                    messageQuota.setSurplus(messageQuota.getSurplus()-1);
                    messageQuota.setUsedQuantity(messageQuota.getUsedQuantity()+1);
                    messageQuotaService.updateMessageQuota(messageQuota);
                    map.put("code",code);
                    sendStatus="发送成功";
                    map.put("msg",sendStatus);
                }else{
                    sendStatus="发送失败,";
                    map.put("code",code);
                    map.put("msg",sendStatu);
                }
        } catch (Exception e) {
            logger.info("[发送短信验证码失败]" + ExceptionUtil.getExceptionMessage(e));
        }
        renderData(response, "fail");
        return map;
    }

    /**
     * 转发短信，设置字符格式
     * @param response
     * @param data
     */
    public void renderData(HttpServletResponse response, String data){
        try {
            response.setContentType("text/plain;charset=UTF-8");
            response.getWriter().write(data);
            response.reset();
        } catch (Exception e) {
            logger.info("[转发验证码失败]" +  ExceptionUtil.getExceptionMessage(e));
        }
    }
    /**
     * 邮箱发送
     * @param request
     * @param mailbox 接收人邮箱
     * @param mailContent 邮箱标题
     * @param mailboxTitle 邮箱内容
     * @return
     */
    @GetMapping(value = "/emailSend")
    public Map<String ,Object> emailSend(HttpServletRequest request,@RequestParam String mailbox,@RequestParam String mailContent,
                                         @RequestParam String mailboxTitle) {
        MessageCenter me=new MessageCenter();
        Map<String ,Object> map=new HashMap<String ,Object>();
        boolean bool=true;
        int code=1;
        String mailboxSendingStatus="发送成功";
        String appCode=request.getHeader("appCode");
        String appName=request.getHeader("appName");
        if(StringUtils.isEmpty(appCode)) {
            map.put("code", 1);
            map.put("msg", "请填写appCode");
            return map;
        }
        try {
            //调用邮箱工具类返回true和false
            bool= SendFileMail.mail(mailbox,mailContent,mailboxTitle,emailAddres,emailAddressPassword);
            if(bool){
                code=1;
                mailboxSendingStatus="发送成功";
                map.put("mailboxSendingStatus",mailboxSendingStatus);
                // return map;
            }else{
                code=0;
                mailboxSendingStatus="发送失败";
                map.put("mailboxSendingStatus",mailboxSendingStatus);
            }
            me.setMessageTitle(mailboxTitle);
            me.setMessageContent(mailContent);
            me.setMessageType("邮件发送");
            me.setSendMethod("邮箱");
            me.setReceiver(mailbox);
            me.setEmailAddress(emailAddres);
            me.setSendDate(new Date());
            me.setAppName(appName);
            me.setAppId(appCode);
            me.setSendState(mailboxSendingStatus);
            //根据接收人记录次数
            String file_name="receiver";
            Integer sendNum= messageCenterService.selectMessageCenterEmailAddress(mailbox,file_name);
            sendNum=  sendNum+1;
            me.setSendNum(sendNum.longValue());
            messageCenterService.insertMessageCenter(me);
            DfmMessageJournal messageJournal=new DfmMessageJournal();
            messageJournal.setAppId(me.getAppId());
            messageJournal.setAppName(me.getAppName());
            messageJournal.setContent(me.getMessageContent());
            messageJournal.setSendDate(new Date());
            messageJournal.setTypeName("邮箱");
            dfmMessageJournalService.insertDfmMessageJournal(messageJournal);
            /*int row=
            if (row>0){
                code=1;
                mailboxSendingStatus="发送成功";
                map.put("code",code);
                map.put("msg",mailboxSendingStatus);
            }else{
                mailboxSendingStatus="发送失败";
                map.put("code",0);
                map.put("msg",mailboxSendingStatus);
            }*/

        } catch (Exception e) {
            logger.info("[发送邮件失败]" + ExceptionUtil.getExceptionMessage(e));
            map.put("code",0);
            map.put("msg","发送失败");
        }
        return map;
    }

    /**
     * 根据appCode查询消息
     * @param appCode
     * @return
     */
    @GetMapping("/getMessageByIdList")
    public List<MessageCenter> getMessageByIdList(String appCode)
    {
        String sql="select * from dfm_message_center where app_id='"+appCode+"' and send_state in ('未发送','发送失败','')";
        List<MessageCenter> list=new ArrayList<MessageCenter>();
        try {
            list = messageCenterService.selectMessageByIdList(sql);
        }catch (Exception e){
            logger.info("[根据应用id查询未完成已完成，未发送 异常]" +ExceptionUtil.getExceptionMessage(e));
        }
        return list;
    }

    /**
     * 根据id修改发送状态
     * @param messageCenter 消息对象
     * @param id
     * @param sendStatus 消息发送状态
     * @return
     */
    @GetMapping("/messageModification")
    public int messageModification(MessageCenter messageCenter, Integer id, String sendStatus)
    {
        int modifyState=0;
        try {
            messageCenter.setMessageId(id.longValue());
            messageCenter.setSendState(sendStatus);
            modifyState=messageCenterService.updateMessageCenter(messageCenter);
        }catch (Exception e){
            logger.info("[根据应用id修改状态]" + ExceptionUtil.getExceptionMessage(e));
        }
        return modifyState;
    }

    /**
     * 根据messageIds批量修改消息状态
     * @param messageCenter 消息对象
     * @param messageIds 消息的多个ID
     * @param sendState 消息的发送状态
     * @return
     */
    @GetMapping("/bachMessageModification")
    public int  bachMessageModification(MessageCenter messageCenter, Long[] messageIds,String sendState )
    {
        int i=0;
        try {
            messageCenter.setSendState(sendState);
            for (int j=0;j<messageIds.length;j++){
                Long id=messageIds[j];
                messageCenter.setMessageId(id);
                i=messageCenterService.updateMessageCenter(messageCenter);
                if(i==0){
                    i=0;
                }else{
                    i++;
                }
            }
        }catch (Exception e){
            logger.info("[根据messageIds批量修改发送状态失败]" +  ExceptionUtil.getExceptionMessage(e));
        }
        return i;
    }

    /**
     * 获取统计数据
     *
     */
    @GetMapping("/getMouthData")
    public Map<String,Object> getMouthData()
    {
        Calendar date = Calendar.getInstance();
        Map<String,Object> j=new HashMap<String,Object>();
        String year = String.valueOf(date.get(Calendar.YEAR));
        try {
            Map<String,Object> dataMap=messageCenterService.getMouthDataEm(year,"邮件发送");
            String [] dataMapArr=new String[dataMap.size()];
            if(dataMap.size()>0){
                dataMapArr[0]= dataMap.get("1").toString();
                dataMapArr[1]= dataMap.get("2").toString();
                dataMapArr[2]= dataMap.get("3").toString();
                dataMapArr[3]= dataMap.get("4").toString();
                dataMapArr[4]= dataMap.get("5").toString();
                dataMapArr[5]= dataMap.get("6").toString();
                dataMapArr[6]= dataMap.get("7").toString();
                dataMapArr[7]= dataMap.get("8").toString();
                dataMapArr[8]= dataMap.get("9").toString();
                dataMapArr[9]= dataMap.get("10").toString();
                dataMapArr[10]= dataMap.get("11").toString();
                dataMapArr[11]= dataMap.get("12").toString();
            }
            Map<String,Object> dataPhMap=messageCenterService.getMouthDataEm(year,"短信");
            String [] dataPhMapArr=new String[dataPhMap.size()];
            if(dataPhMap.size()>0){
                dataPhMapArr[0]= dataPhMap.get("1").toString();
                dataPhMapArr[1]= dataPhMap.get("2").toString();
                dataPhMapArr[2]= dataPhMap.get("3").toString();
                dataPhMapArr[3]= dataPhMap.get("4").toString();
                dataPhMapArr[4]= dataPhMap.get("5").toString();
                dataPhMapArr[5]= dataPhMap.get("6").toString();
                dataPhMapArr[6]= dataPhMap.get("7").toString();
                dataPhMapArr[7]= dataPhMap.get("8").toString();
                dataPhMapArr[8]= dataPhMap.get("9").toString();
                dataPhMapArr[9]= dataPhMap.get("10").toString();
                dataPhMapArr[10]= dataPhMap.get("11").toString();
                dataPhMapArr[11]= dataPhMap.get("12").toString();
                j.put("dataMapArr",dataMapArr);
                j.put("dataPhMapArr",dataPhMapArr);
            }
        }catch (Exception e){
            logger.info("[数据统计获取异常]" + ExceptionUtil.getExceptionMessage(e));
        }
        return j;
    }
    /**
     *统计每个APP发送消息次数
     * @return
     */
    @GetMapping("/getAppData")
    public  List<Map<String,Object>>  getAppData(){
        List<Map<String,Object>> appDataList=new ArrayList<Map<String,Object>>();
        try {
            appDataList=messageCenterService.getAppDataList();
        }catch (Exception e){
            logger.info("[数据统计获取异常]" + ExceptionUtil.getExceptionMessage(e));
        }
        return appDataList;
    }



}
