package com.zdww.agro.governanceserver.controller;

import com.zdww.agro.utils.ResponseResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/9/6 18:47
 */
@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/testApi")
    public ResponseResult test(){
        String data = "请求成功";
        return ResponseResult.success(data);
    }
}
