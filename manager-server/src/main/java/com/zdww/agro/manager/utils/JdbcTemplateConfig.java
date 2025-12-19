package com.zdww.agro.manager.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Component;

/**
 * @author xiaoli
 */

public class JdbcTemplateConfig {
    private static JdbcTemplateConfig jdbcTemplateConfig = null;

    @Value("${datacenter.className}")
    private String className;
    @Value("${datacenter.url}")
    private String url;
    @Value("${datacenter.username}")
    private String userName;
    @Value("${datacenter.password}")
    private String password;

    /*private JdbcTemplateConfig(){};

    public JdbcTemplateConfig(String className,String url,String userName,String password){
        this.className = className;
        this.url = url;
        this.userName = userName;
        this.password = password;
    }

    *//**
     * 单例模式
     * @return
     *//*
    public synchronized static JdbcTemplateConfig getInstance(){
        if(jdbcTemplateConfig == null){
            jdbcTemplateConfig = new JdbcTemplateConfig();
        }
        return jdbcTemplateConfig;
    }*/

    public JdbcTemplate inital(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName(className);
        dataSource.setUrl(url);
        dataSource.setUsername(userName);
        dataSource.setPassword(password);
        // 创建JDBC模板
        JdbcTemplate jdbcTemplate = new JdbcTemplate();
        // 这里也可以使用构造方法
        jdbcTemplate.setDataSource(dataSource);
        return jdbcTemplate;
    }

    public JdbcTemplate initalExchange(){
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("com.mysql.jdbc.Driver");
        dataSource.setUrl("jdbc:mysql://10.18.100.198:3306/agro_exchange_v2.1");
        dataSource.setUsername("root");
        dataSource.setPassword("k@DIW]w0~z");
        // 创建JDBC模板
        JdbcTemplate jdbcTemplate = new JdbcTemplate();
        // 这里也可以使用构造方法
        jdbcTemplate.setDataSource(dataSource);
        return jdbcTemplate;
    }

}
