package com.zdww.agro.manager.controller.sms;
import javax.xml.namespace.QName;
import org.apache.axis.client.Call;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.apache.axis.client.Service;
public class ShortMessageUtils {

    private static final Logger log = LoggerFactory.getLogger(ShortMessageUtils.class);

    public static void main(String[] args) {
        String uid = "xxzx_nyncj";
        String pwd = "2b7308a53fa7eacd7b840365991054c0";
        String mobile = "18189513002";
        String content ="您的验证码是：342345，10分钟内有效，请勿泄露于他人";
        String url = "http://10.32.0.126:10020/SMSSerivceNew.asmx";
        String extensionNo = "2533";
        String namespace = "http://tempuri.org/"; // 域名，这是在server定义的--不知道的可以问接口提供方，他们一并提供这个
        sendMessage(uid, pwd, mobile, content, url, extensionNo, namespace);
    }

    /**
     *
     * @param uid 短信接口接入的uid，由服务提供方提供
     * @param pwd 短信接口接入的uid，由服务提供方提供
     * @param mobile 发送手机号
     * @param content 发送内容
     * @param url 短信接口接入的webservice地址，由服务提供方提供
     * @param extensionNo 短信接口接入的extensionNo，由服务提供方提供
     * @param namespace 短信接口接入的namespace，由服务提供方提供
     * @return
     */
    public static String sendMessage(String uid, String pwd, String mobile, String content, String url, String extensionNo, String namespace) {
        Service service = new Service();
        String result = null;
        try {
            Call call = (Call) service.createCall();
            call.setTargetEndpointAddress(url);
            // 设置要调用哪个方法
            call.setOperationName(new QName(namespace, "SendMessage"));
            // 设置要传递的参数-要和接口方提供的参数名一致
            call.addParameter(
                    new QName(namespace, "uid"),
                    org.apache.axis.encoding.XMLType.XSD_STRING,
                    javax.xml.rpc.ParameterMode.IN);
            call.addParameter(
                    new QName(namespace, "pwd"),
                    org.apache.axis.encoding.XMLType.XSD_STRING,
                    javax.xml.rpc.ParameterMode.IN);
            call.addParameter(
                    new QName(namespace, "tel"),
                    org.apache.axis.encoding.XMLType.XSD_STRING,
                    javax.xml.rpc.ParameterMode.IN);
            call.addParameter(
                    new QName(namespace, "content"),
                    org.apache.axis.encoding.XMLType.XSD_STRING,
                    javax.xml.rpc.ParameterMode.IN);
            call.addParameter(
                    new QName(namespace, "extensionNo"),
                    org.apache.axis.encoding.XMLType.XSD_STRING,
                    javax.xml.rpc.ParameterMode.IN);
            // 要返回的数据类型
            call.setReturnType(new QName(namespace, "SendMessage"), String.class);
            call.setUseSOAPAction(true);
            call.setSOAPActionURI(namespace + "SendMessage");
            // 超时时间
            //call.setTimeout(30000);
            Object[] params = new Object[5];
            params[0] = uid;
            params[1] = pwd;
            params[2] = mobile;
            params[3] = content;
            params[4] = extensionNo;
            log.info("sendMessage params:" + params);
            result = (String) call.invoke(params);
            log.info("sendMessage result:" + result);
        } catch (Exception e) {
            log.error("sendMessageFail", e);
            return result;
        }
        return result;
    }
}
