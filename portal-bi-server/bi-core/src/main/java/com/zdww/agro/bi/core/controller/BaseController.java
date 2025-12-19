package com.zdww.agro.bi.core.controller;


import com.zdww.agro.bi.core.base.PublicResultConstant;
import com.zdww.agro.bi.core.common.Constant;
import com.zdww.agro.bi.core.vo.ResultEntity;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;

import java.beans.PropertyEditorSupport;
import java.text.ParseException;
import java.util.Date;

public class BaseController {
  private Logger logger = LoggerFactory.getLogger(this.getClass());
  protected final String NAME_CONNECT_CHAR = "/";//上下级名称链接符
  protected final String ID_CONNECT_CHAR = ",";//上下级名称链接符
  protected final int DEFAULT_PAGE_SIZE = 50;
  protected final String DEFAULT_STRING_PAGE_SIZE = "50";
  private static String[] parsePatterns = {"yyyy-MM-dd",
          "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm", "yyyy-MM", "yyyy/MM/dd",
          "yyyy/MM/dd HH:mm:ss", "yyyy/MM/dd HH:mm", "yyyy/MM", "yyyy.MM.dd",
          "yyyy.MM.dd HH:mm:ss", "yyyy.MM.dd HH:mm", "yyyy.MM"};

  protected ResultEntity returnSuccess() {
    ResultEntity t = new ResultEntity();
    t.setCode(Constant.RESULT_STATUS_SUCC);
    t.setData("");
    return t;
  }

  protected ResultEntity returnSuccess(Object data) {
    ResultEntity t = new ResultEntity();
    t.setCode(Constant.RESULT_STATUS_SUCC);
    t.setData(data);
    return t;
  }

  protected ResultEntity returnFail(String msg, Object data) {
    ResultEntity t = new ResultEntity();
    t.setCode(Constant.RESULT_STATUS_FAIL);
    t.setMsg(msg);
    t.setData(data);
    return t;
  }

  protected ResultEntity returnFail401(String msg) {
    ResultEntity t = new ResultEntity();
    t.setCode("401");
    t.setMsg(msg);
    return t;
  }

  protected ResultEntity returnFail404(String msg) {
    ResultEntity t = new ResultEntity();
    t.setCode("404");
    t.setMsg(msg);
    return t;
  }

  protected ResultEntity returnFail(String msg) {
    ResultEntity t = new ResultEntity();
    t.setCode(Constant.RESULT_STATUS_FAIL);
    t.setMsg(msg);
    return t;
  }

//  protected ResultEntity returnData(PublicResultConstant result, Object data) {
//
//    ResultEntity t = new ResultEntity();
//    t.setCode(result.getResult());
//    t.setMsg(result.getMsg());
//    t.setData(data);
//    return t;
//  }

  @InitBinder
  protected void initBinder(WebDataBinder binder) {
    // Date 类型转换
    binder.registerCustomEditor(Date.class, new PropertyEditorSupport() {
      @Override
      public void setAsText(String text) {
        try {
          if (StringUtils.isNotBlank(text)) {
            setValue(DateUtils.parseDate(text, parsePatterns));
          }
        } catch (ParseException e) {
          logger.error(e.getMessage(), e);
        }
      }
    });
  }
}
