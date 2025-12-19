package com.zdww.agro.aop;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface SysLog {
    public enum COpType{ EDIT, DEL,VIEW, SEARCH, RETURN,LOGIN};
    String description()  default "";
    COpType type() default  COpType.SEARCH;
}
