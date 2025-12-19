package com.zdww.agro.manager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.zdww.agro.manager.utils.Contants;
import lombok.Data;

import javax.persistence.Id;
import javax.persistence.Table;


@Data
@Table(name = "szsn_gateway.t_app")
public class App {
    @Id
    private Integer id;

    private String code;

    private String name;

    private String discription;

    private Integer status;

    private String clientId;

    private String clientSecret;

    private String authorizedGrantTypes;

    private Integer accessTokenValidity;


    private String scope;

    private String createAt;

    private String createTime;

    private String updateAt;

    private String updateTime;

    private Integer delFlag;

    private Integer refreshTokenValidity;

    private String publicKey;

    private String privateKey;

    private String appType;

    private String webServerRedirectUri;

    private String appCode;

    private String iconPath;

    private String needMsgNotif;

    private String msgNotifUrl;

    private String autoapprove;

    private String deptmentId;

    private String deptCode;

    private String shortName;

    private Integer sort;

    private String isDirectVisit;

    @JsonIgnore
    public App getApp() {
        App app = new App();
        app.setName(this.name);
        app.setDiscription(this.discription);
        app.setStatus(this.status);
        app.setClientSecret(this.clientSecret);

        app.setAuthorizedGrantTypes(Contants.App.AUTHORIZED_GRANT_TYPES);
        if (this.accessTokenValidity == null) {
            app.setAccessTokenValidity(Contants.App.ACCESS_TOKEN_VALIDITY_DEFAULT);
        } else {
            app.setAccessTokenValidity(this.accessTokenValidity);
        }
        app.setPublicKey(this.publicKey);
        app.setPrivateKey(this.privateKey);
        app.setAppCode(this.appCode);
        app.setAppType(this.appType);
        app.setWebServerRedirectUri(this.webServerRedirectUri);
        app.setIconPath(this.iconPath);
        app.setNeedMsgNotif(needMsgNotif);
        app.setMsgNotifUrl(msgNotifUrl);
        return app;
    }
}
