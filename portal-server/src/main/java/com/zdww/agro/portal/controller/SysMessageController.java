package com.zdww.agro.portal.controller;

import com.zdww.agro.manager.client.MessageCenterClient;
import com.zdww.agro.manager.dto.message.MessageCenter;
import com.zdww.agro.manager.dto.message.TableDataInfo;
import com.zdww.agro.portal.model.PageResult;
import com.zdww.agro.portal.model.SysMessage;
import com.zdww.agro.portal.service.PortalAccessAppService;
import com.zdww.agro.portal.service.SysMessageService;
import com.zdww.agro.utils.TimeHelper;
import com.zdww.agro.utils.UUIDTool;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

/**
 * TODO
 * [概述]: 系统消息类
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@RestController
@RequestMapping("/msg")
public class SysMessageController {
    private Logger logger = LoggerFactory.getLogger(SysMessageController.class);
    @Autowired
    private SysMessageService sysMessageService;
    @Autowired
    private MessageCenterClient messageCenterClient;
    @Autowired
    private PortalAccessAppService accessAppService;

    @GetMapping(value = "/getMessageFromMessageCenter")
    @ApiOperation("从消息中心获取消息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String")
    })
    public List<SysMessage> getMessageFromMessageCenter(@RequestParam("userAcctId") String userAcctId){
        List<SysMessage> messageList = new ArrayList<>();
        try{
//            List<Map<String,Object>> appsInfo = accessAppService.getAuthrizeApplication(userAcctId);
//            if(!CollectionUtils.isEmpty(appsInfo)){
//                for(Map map : appsInfo){
//                    TableDataInfo messageCenters = messageCenterClient.messageList(map.get("app_code").toString(),"系统消息");
//                    List<LinkedHashMap<String,Object>> messageCenterList = (List<LinkedHashMap<String,Object>>)messageCenters.getRows();
//                    for(int i=0;i<messageCenterList.size();i++){
//                        SysMessage sysMessage = new SysMessage();
//                        sysMessage.setUserId(userAcctId);
//                        sysMessage.setCreateTime(TimeHelper.getCurrentTime());
//                        sysMessage.setAgencyMatterName(messageCenterList.get(i).get("messageTitle")==null?"":messageCenterList.get(i).get("messageTitle").toString());
//                        sysMessage.setAgencyMatterContent(messageCenterList.get(i).get("messageContent")==null?"":messageCenterList.get(i).get("messageContent").toString());
//                        sysMessage.setMatterType(messageCenterList.get(i).get("messageType")==null?"":messageCenterList.get(i).get("messageType").toString());
//                        sysMessage.setMatterStatus("1");
//                        sysMessage.setMessageId(UUIDTool.getUUID());
//                        sysMessageService.save(sysMessage);
//                        messageList.add(sysMessage);
//                    }
//                }
//            }

        }catch (Exception e){
            logger.error("从消息中心获取消息异常：" + e.getMessage());
        }
        return messageList;
    }

    @GetMapping(value = "/getMessageByAccount")
    @ApiOperation("获取首页消息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String"),
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "String")
    })
    public Map<String,Object> getMessageByAccount(@RequestParam("loginAccount") String loginAccount,@RequestParam("page") int page,@RequestParam("pageSize") int pageSize){
        Map<String,Object> retMap = new HashMap<>();
        Map<String,Object> map = new HashMap<>();
        try{
            List<SysMessage> unhandleList = sysMessageService.getUnhandleList(loginAccount,page*pageSize,pageSize);
            List<SysMessage> unReadList = sysMessageService.getUnReadList(loginAccount,page*pageSize,pageSize);
            int unhandleNum = unhandleList != null && unhandleList.size() > 0 ? unhandleList.size() : 0;
            int unReadNum = unReadList != null && unReadList.size() > 0 ? unReadList.size() : 0;
            map.put("unhandleList",generateData(unhandleList));
            map.put("unReadList",generateData(unReadList));
            retMap.put("data",map);
            retMap.put("total",unhandleNum+unReadNum);
            //retMap.put("dataList",getMessageList(unhandleNum>=unReadNum?unReadNum:unhandleNum,unhandleNum>=unReadNum?unhandleNum:unReadNum,unhandleList,unReadList,unhandleNum>=unReadNum));
            //retMap.put("total",unhandleNum+unReadNum);
        }catch (Exception e){
            logger.error("获取首页消息异常：" + e.getMessage());
        }
        return retMap;
    }
    private List<List<String>> generateData(List<SysMessage> messageList){
        List<List<String>> retList = new ArrayList<>();
        for(SysMessage sysMessage : messageList){
            List<String> subList = new ArrayList<>();
            subList.add("<i class=\"sd\"></i><span class=\"only_font\">"+sysMessage.getAgencyMatterName()+"</span><i class=\"in\"></i>");
            retList.add(subList);
        }
        return retList;
    }
    private List<List<String>> getMessageList(int minNum,int maxNum,List<SysMessage> unhandleList,List<SysMessage> unReadList,boolean flag){
        List<List<String>> retList = new ArrayList<>();
        for (int i=0;i<maxNum;i++){
            List<String> subList = new ArrayList<>();
            if(minNum>i){
                subList.add("<i class=\"sd\"></i><span class=\"only_font\">"+unhandleList.get(i).getAgencyMatterName()+"</span><i class=\"in\"></i>");
                subList.add("<i class=\"sd\"></i><span class=\"only_font\">"+unReadList.get(i).getAgencyMatterName()+"</span><i class=\"in\"></i>");
            }else{
                if(flag){
                    subList.add("<i class=\"sd\"></i><span class=\"only_font\">"+unhandleList.get(i).getAgencyMatterName()+"</span><i class=\"in\"></i>");
                    subList.add("<i class=\"sd\"></i><span class=\"only_font\"></span><i class=\"in\"></i>");
                }else{
                    subList.add("<i class=\"sd\"></i><span class=\"only_font\"></span><i class=\"in\"></i>");
                    subList.add("<i class=\"sd\"></i><span class=\"only_font\">"+unReadList.get(i).getAgencyMatterName()+"</span><i class=\"in\"></i>");
                }

            }
            retList.add(subList);
        }
        return retList;
    }
    @GetMapping(value = "/getMessageByUserId")
    @ApiOperation("获取首页消息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String")
    })
    public Map<String,Object> getMessageByUserId(String userAcctId){
        Map<String,Object> retMap = new HashMap<>();
        List<List<String>> retList = new ArrayList<>();
        try{
            List<SysMessage> messageList = sysMessageService.getMessageByUserId(userAcctId,"");
            if(!CollectionUtils.isEmpty(messageList)){
                for(int i = 0; i < messageList.size(); i++){
                    List<String> strList = null;
                    boolean state = false;
                    if(i%2 == 0){
                        state = true;
                        strList = new ArrayList<>(2);
                    }else{
                        state = false;
                        strList = retList.get(retList.size()-1);
                    }
                    StringBuilder sb = new StringBuilder();

                    if("1".equals(messageList.get(i).getMatterStatus())){
                        sb.append("<i class=\"sd\" id="+messageList
                                .get(i).getMessageId()+"></i><span class=\"only_font\">").append(messageList.get(i).getAgencyMatterName()).append("</span><i class=\"in\"></i>");
                    }else{
                        sb.append("<i class=\"yidu\" id=" + messageList.get(i).getMessageId()+"></i><span class=\"yiduText\">").append(messageList.get(i).getAgencyMatterName()).append("</span><i class=\"in\"></i>");
                    }
                    strList.add(sb.toString());
                    if(state){
                        retList.add(strList);
                    }
                }
            }
            retMap.put("dataList",retList);
            retMap.put("total",messageList.size());
        }catch (Exception e){
            logger.error("获取首页消息异常：" + e.getMessage());
        }

        return retMap;
    }
    /**
     * 修改状态
     * @param messageId
     * @throws Exception
     */
    @GetMapping(value = "/updateSysMsg")
    @ApiOperation("修改状态")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "messageId", value = "messageId", required = true, paramType = "String")
    })
    public String updateSysMsg(@RequestParam("messageId") String messageId){
        StringBuilder msg = new StringBuilder();
        try{
            SysMessage userMsg = sysMessageService.getUserMsg(messageId);
            if (null == userMsg){
                msg.append("用户不存在");
                return msg.toString();
            }
            userMsg.setMatterStatus("0");
            sysMessageService.updateUserMsgStatus(userMsg);
            msg.append("状态修改成功");
        }catch (Exception e){
            logger.error("查询异常：" + e.getMessage());
        }
        return msg.toString();
    }



    /**
     * 查询消息列表
     * @throws Exception
     */
    @GetMapping(value = "/getMessageList")
    @ApiOperation("查询消息列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "page", required = true, paramType = "int"),
            @ApiImplicitParam(name = "pageSize", value = "pageSize", required = true, paramType = "int"),
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String"),
            @ApiImplicitParam(name = "agencyType", value = "agencyType", required = true, paramType = "String"),
            @ApiImplicitParam(name = "status", value = "status", required = true, paramType = "String"),
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "String"),
    })
    public PageResult getMessageList(@RequestParam("page") int page,@RequestParam("pageSize") int pageSize,@RequestParam("userAcctId") String userAcctId,@RequestParam("agencyType") String agencyType,@RequestParam("status") String status,@RequestParam("loginAccount") String loginAccount){

        PageResult pageResult = new PageResult();
        try{
            pageResult.setData(sysMessageService.getMessageList(loginAccount,userAcctId,agencyType,status,pageSize, page * pageSize));
            List<SysMessage> totalCount = sysMessageService.getMessageList(loginAccount,userAcctId,agencyType,status,0, 0);
            pageResult.setTotalCount(totalCount.size());
        }catch (Exception e){
            logger.error("查询消息列表异常：" + e.getMessage());
        }
        return pageResult;
    }

    @GetMapping(value = "/getMessageTotal")
    @ApiOperation("查询消息总数")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "userAcctId", value = "userAcctId", required = true, paramType = "String"),
            @ApiImplicitParam(name = "loginAccount", value = "loginAccount", required = true, paramType = "String"),
            @ApiImplicitParam(name = "agencyType", value = "agencyType", required = true, paramType = "String"),
    })
    public int getMessageTotal(@RequestParam("loginAccount") String loginAccount,@RequestParam("userAcctId") String userAcctId,@RequestParam("agencyType") String agencyType){
        int total = 0;
        try{
            List<SysMessage> totalCount = sysMessageService.getMessageList(loginAccount,userAcctId,agencyType,"",0, 0);
            if(!CollectionUtils.isEmpty(totalCount)){
                total = totalCount.size();
            }
        }catch (Exception e){
            logger.error("查询消息总数异常：" + e.getMessage());
        }
        return total;
    }

    public static void main(String[] args) {
        int a = 1;
        int b = 2;
        int c = 3;
        int d = 4;
        System.out.println("a==="+a%2);
        System.out.println("b==="+b%2);
        System.out.println("c==="+c%2);
        System.out.println("d==="+d%2);

    }
}
