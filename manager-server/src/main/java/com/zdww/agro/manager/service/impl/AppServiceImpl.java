package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.AppMapper;
import com.zdww.agro.manager.model.App;
import com.zdww.agro.manager.service.AppService;
import com.zdww.agro.manager.utils.Contants;
import com.zdww.agro.manager.utils.sm2.SM2KeyPair;
import com.zdww.agro.manager.utils.sm2.Sm2Utils;
import com.zdww.agro.utils.TimeHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import sun.misc.BASE64Encoder;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.*;


@Service
public class AppServiceImpl implements AppService {

    @Autowired
    private AppMapper appMapper;

    @Override
    public List<App> getAppList(int start, int pageSize, String name) {
        return appMapper.selectAppList(start,pageSize,name);
    }

    @Override
    public int add(App app) {
        app.setClientId(app.getAppCode());
        app.setClientSecret(Contants.App.DEFAULT_PASS);
        app.setCode(getBase64Encode(app.getClientId(), app.getClientSecret()));
        app.setClientSecret(new BCryptPasswordEncoder().encode(app.getClientSecret()));
        app.setRefreshTokenValidity(Contants.App.ACCESS_TOKEN_VALIDITY);
        app.setAuthorizedGrantTypes(Contants.App.AUTHORIZED_GRANT_TYPES);
        app.setAccessTokenValidity(Contants.App.ACCESS_TOKEN_VALIDITY_DEFAULT);
        SM2KeyPair keyPair = Sm2Utils.generateKeyPair();
        app.setPublicKey(keyPair.getPublicKey());
        app.setPrivateKey(keyPair.getPrivateKey());
        app.setCreateTime(TimeHelper.getCurrentTime());
        app.setUpdateTime(TimeHelper.getCurrentTime());
        app.setStatus(0);
        app.setDelFlag(0);
        app.setScope("all");
        app.setAutoapprove("true");
        app.setDeptCode("10001");
        app.setCreateAt("nyxxzx");
        app.setIconPath(getImageUrl());
        app.setIsDirectVisit(app.getIsDirectVisit());
        return appMapper.insert(app);
    }

    @Override
    public void update(App app) {
        App oldApp = appMapper.selectByPrimaryKey(app.getId());
        if(oldApp != null){
            oldApp.setName(app.getName());
            oldApp.setAppType(app.getAppType());
            oldApp.setStatus(app.getStatus());
            oldApp.setIconPath(app.getIconPath());
            oldApp.setDiscription(app.getDiscription());
            oldApp.setWebServerRedirectUri(app.getWebServerRedirectUri());
            oldApp.setNeedMsgNotif(app.getNeedMsgNotif());
            oldApp.setMsgNotifUrl(app.getMsgNotifUrl());
            oldApp.setUpdateTime(TimeHelper.getCurrentTime());
            oldApp.setShortName(app.getShortName());
            oldApp.setSort(app.getSort());
        }
        appMapper.updateApp(oldApp);
    }

    @Override
    public void lockApplication(Integer id) {
        App oldApp = appMapper.selectByPrimaryKey(id);
        if(oldApp != null){
            oldApp.setStatus(1);
        }
        appMapper.updateApp(oldApp);
    }

    @Override
    public void unLockApplication(Integer id) {
        App oldApp = appMapper.selectByPrimaryKey(id);
        if(oldApp != null){
            oldApp.setStatus(0);
        }
        appMapper.updateApp(oldApp);
    }


    @Override
    public void delete(int id) {
        App oldApp = appMapper.selectByPrimaryKey(id);
        if(oldApp != null){
            oldApp.setDelFlag(1);
        }
        appMapper.updateApp(oldApp);
    }

    @Override
    public int uniqueName(String name) {
        App app = new App();
        app.setName(name);
        return appMapper.selectCount(app);
    }

    @Override
    public Map<String, Object> findByClientId(String clientId) {
        return appMapper.findByClientId(clientId);
    }

    public String getBase64Encode(String clientId, String clientSecret) {
        try {
            String encodeBuffer = new BASE64Encoder().encodeBuffer((clientId + ":" + clientSecret).getBytes(StandardCharsets.UTF_8));
            if (encodeBuffer.endsWith(Contants.App.R + Contants.App.N)) {
                return encodeBuffer.substring(0, encodeBuffer.length() - 2);
            } else if (encodeBuffer.endsWith(Contants.App.R)) {
                return encodeBuffer.substring(0, encodeBuffer.length() - 1);
            } else if (encodeBuffer.endsWith(Contants.App.N)) {
                return encodeBuffer.substring(0, encodeBuffer.length() - 1);
            }
            return encodeBuffer;
        } catch (Exception e) {
            return "";
        }
    }

    private String getImageUrl(){
        List<String> stringList = Arrays.asList("/28befd20a58fd676a2ca7523cfd769da/编组6.png",
                                                "/972585a81924f9cb03f9fb3bdf14fcd3/编组6.png",
                                                "/4436ea7cc54531271683c60f0ffc06c1/icon1.png",
                                                "/e9cf834150212faaa2256af45925d0fc/sanzi.png",
                                                "/061c054178fa4d4b42b92f563dcc88b0/编组24.png",
                                                "/c803a34a44952504e6d5bbe4381f414a/编组19.png",
                                                "/6b50e0288e832bb279371d21ff53109f/编组13.png",
                                                "/6b7b1543fdac815c08e0718b20e514f2/编组17.png",
                                                "/76c55987855836945cc602d20fe88633/编组16.png",
                                                "/4655be5f61029f6751f891845d3b0cef/编组14.png",
                                                "/3762016343927015176387d89e658cf8/编组15.png",
                                                "/0e327e3028fc9eda4ee2eb7d6dfbb198/编组11.png",
                                                "/86720970c51193fdcf666ae4ac67f98f/编组23.png",
                                                "/d3bd3fae6676342a93333f55566d7fa1/编组6.png",
                                                "/1249408b5de3cacac463d629b4fd7109/编组7.png",
                                                "/28d733d2cb49b6517ee99fc984e17312/编组18.png",
                                                "/ef840aa1ecf00864d82ec7f75eb16a0b/编组9.png",
                                                "/62df8ad488863e8715da8c4311df5f20/编组22.png");

        SecureRandom ranGen = new SecureRandom();
        String randomElement = stringList.get(ranGen.nextInt(stringList.size()));
        return randomElement;
    }
}
