package com.zdww.agro.config;

import com.zdww.agro.aop.SentryClientAspect;
import com.zdww.agro.error.GlobalExceptionTranslator;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;


/**
 * Use this common config for Rest API
 */
@Configuration
@Import(value = {AgroConfig.class, SentryClientAspect.class, GlobalExceptionTranslator.class})
public class AgroRestConfig {
}
