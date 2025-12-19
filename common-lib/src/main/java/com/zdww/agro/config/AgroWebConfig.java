package com.zdww.agro.config;

import com.zdww.agro.aop.SentryClientAspect;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Use this common config for Web App
 */
@Configuration
@Import(value = {AgroConfig.class, SentryClientAspect.class,})
public class AgroWebConfig {
}
