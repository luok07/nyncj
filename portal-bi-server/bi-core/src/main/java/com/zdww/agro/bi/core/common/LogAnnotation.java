package com.zdww.agro.bi.core.common;

import java.lang.annotation.*;

/**
 * 操作日志
 *
 */
@Target({ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface LogAnnotation {

    String appName() default "";

    String moduleName() default "";

    String operation() default "";

    boolean isAdd() default true;

    String desc() default "";
}
