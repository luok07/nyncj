package com.zdww.agro.gateway.security;

import com.google.common.collect.Sets;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.ReactiveAuthorizationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.provider.OAuth2Authentication;
import org.springframework.security.web.server.authorization.AuthorizationContext;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Set;

/**
 * @ClassName AccessManager
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/2/7
 * @Version V1.0
 **/
@Slf4j
@Component
public class AccessManager implements ReactiveAuthorizationManager<AuthorizationContext> {
    private Set<String> permitAll = Sets.newConcurrentHashSet();
    private static final AntPathMatcher antPathMatcher = new AntPathMatcher();


    public AccessManager (){
        permitAll.add("/");
        permitAll.add("/error");
        permitAll.add("/favicon.ico");
        //permitAll.add("/**/v2/api-docs/**");
        permitAll.add("/**/swagger-resources/**");
        permitAll.add("/webjars/**");
        permitAll.add("/doc.html");
        //permitAll.add("/swagger-ui.html");
        permitAll.add("/**/oauth/**");
        permitAll.add("/**/current/get");
        permitAll.add("/**/uaa/**");
        permitAll.add("/**/captcha/**");
        permitAll.add("/**/video/**");
        permitAll.add("/**/getAccountOfApplication/**");
        permitAll.add("/bi/easysight/biz/**");
        permitAll.add("/**/preview/**");
        permitAll.add("/**/getLabelMessageTotal/**");
        permitAll.add("/**/getVideoInputStream/**");
        // 放行考试系统首页标题
        permitAll.add("/**/exam/api/sys/config/detail");
        //放行用户注册路由
        permitAll.add("/**/smsSender/**");
        permitAll.add("/**/ssologin/**");
        permitAll.add("/**/getH5User/**");
        // 放行云问卷手机答题
        // 创建试卷: 生成paperId
        permitAll.add("/cloud-exam/**/api/paper/paper/create-paper");
        permitAll.add("/cloud-exam/**/api/paper/paper/create-paper-new");
        // 查询试卷详情 {"code":0,"data":{"createTime":"2022-11-02 16:49:29","departId":"","examId":"1356425140212076545","hasSaq":false,"id":"1587728588897406977","judgeList":[{"actualScore":10,"answer":"","answered":false,"id":"1587728589027430404","isRight":false,"paperId":"1587728588897406977","quId":"1461506028981055490","quType":3,"score":10,"sort":8},{"actualScore":10,"answer":"","answered":false,"id":"1587728589027430405","isRight":false,"paperId":"1587728588897406977","quId":"1461505894142570497","quType":3,"score":10,"sort":9}],"leftSeconds":1798,"limitTime":"2022-11-02 17:19:29","multiList":[{"actualScore":10,"answer":"","answered":false,"id":"1587728589027430402","isRight":false,"paperId":"1587728588897406977","quId":"1461505492353413121","quType":2,"score":10,"sort":6},{"actualScore":10,"answer":"","answered":false,"id":"1587728589027430403","isRight":false,"paperId":"1587728588897406977","quId":"1461505751183912961","quType":2,"score":10,"sort":7}],"objScore":0,"qualifyScore":80,"radioList":[{"actualScore":10,"answer":"","answered":false,"id":"1587728588964515841","isRight":false,"paperId":"1587728588897406977","quId":"1286857269660700674","quType":1,"score":10,"sort":0},{"actualScore":10,"answer":"","answered":false,"id":"1587728588964515842","isRight":false,"paperId":"1587728588897406977","quId":"1286859710305226754","quType":1,"score":10,"sort":1},{"actualScore":10,"answer":"","answered":false,"id":"1587728588964515843","isRight":false,"paperId":"1587728588897406977","quId":"1286856503755624449","quType":1,"score":10,"sort":2},{"actualScore":10,"answer":"","answered":false,"id":"1587728588964515844","isRight":false,"paperId":"1587728588897406977","quId":"1286859363650195458","quType":1,"score":10,"sort":3},{"actualScore":10,"answer":"","answered":false,"id":"1587728588964515845","isRight":false,"paperId":"1587728588897406977","quId":"1286858556779352066","quType":1,"score":10,"sort":4},{"actualScore":10,"answer":"","answered":false,"id":"1587728588964515846","isRight":false,"paperId":"1587728588897406977","quId":"1286860480865980417","quType":1,"score":10,"sort":5}],"state":0,"subjScore":0,"title":"演示考试","totalScore":100,"totalTime":30,"updateTime":"2022-11-02 16:49:29","userId":"mobile_exam_user_1df32732d86947078b8cbe9b9423bfeb","userScore":0,"userTime":0},"msg":"操作成功！","success":true}
        permitAll.add("/cloud-exam/**/api/paper/paper/paper-detail");
        // 切屏数据更新
        permitAll.add("/cloud-exam/**/api/paper/paper/updateUserSwitchNum");
        // 查询试卷题目详情: quId -> detail
        permitAll.add("/cloud-exam/**/api/paper/paper/qu-detail");
        // 填写题目答案并保存
        permitAll.add("/cloud-exam/**/api/paper/paper/fill-answer");
        // 交卷
        permitAll.add("/cloud-exam/**/api/paper/paper/hand-exam");
        // 考试结果页，显示成绩及答题情况
        permitAll.add("/cloud-exam/**/api/paper/paper/paper-result");
        // 问卷
        permitAll.add("/cloud-exam/wj/api/paper/paper/create-paper-new");
        permitAll.add("/cloud-exam/wj/api/paper/paper/paper-detail");
        permitAll.add("/cloud-exam/wj/api/paper/paper/handPageSave");

        permitAll.add("/governance/ssp-excellent-case/getImage64/**");


    }

    /**
     * 实现权限验证判断
     */
    @Override
    public Mono<AuthorizationDecision> check(Mono<Authentication> authenticationMono, AuthorizationContext authorizationContext) {
        ServerWebExchange exchange = authorizationContext.getExchange();
        //请求资源
        String requestPath = exchange.getRequest().getURI().getPath();
        // 是否直接放行
        if (permitAll(requestPath)) {
            return Mono.just(new AuthorizationDecision(true));
        }

        return authenticationMono.map(auth -> {
            return new AuthorizationDecision(checkAuthorities(exchange, auth, requestPath));
        }).defaultIfEmpty(new AuthorizationDecision(false));

    }

    /**
     * 校验是否属于静态资源
     * @param requestPath 请求路径
     * @return
     */
    private boolean permitAll(String requestPath) {
        return permitAll.stream()
                .filter(r -> antPathMatcher.match(r, requestPath)).findFirst().isPresent();
    }

    //权限校验
    private boolean checkAuthorities(ServerWebExchange exchange, Authentication auth, String requestPath) {
        if(auth instanceof OAuth2Authentication){
            OAuth2Authentication athentication = (OAuth2Authentication) auth;
            String clientId = athentication.getOAuth2Request().getClientId();
            log.info("clientId is {}",clientId);
        }

        //Object principal = auth.getPrincipal();
        //log.info("用户信息:{}",principal.toString());
        return true;
    }
}
