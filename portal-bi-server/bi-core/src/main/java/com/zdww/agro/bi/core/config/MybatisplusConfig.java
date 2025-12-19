package com.zdww.agro.bi.core.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.core.MybatisXMLLanguageDriver;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import com.baomidou.mybatisplus.extension.spring.MybatisSqlSessionFactoryBean;
import org.apache.ibatis.logging.stdout.StdOutImpl;
import org.apache.ibatis.session.LocalCacheScope;
import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;

import javax.sql.DataSource;

@Configuration
@MapperScan("com.zdww.agro.bi.core.mapper")
public class MybatisplusConfig {
  private final DataSource dataSource;

  public MybatisplusConfig(@Qualifier("biDataSource") DataSource dataSource) {
    this.dataSource = dataSource;
  }

@Bean
  public MybatisPlusInterceptor mybatisPlusInterceptor() {
    MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
    interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
    return interceptor;
  }

  @Bean
  @ConditionalOnMissingBean(SqlSessionFactory.class)
  public SqlSessionFactory mybatisSqlSessionFactoryBean() throws Exception {
    MybatisSqlSessionFactoryBean mybatisPlus = new MybatisSqlSessionFactoryBean();
    mybatisPlus.setDataSource(this.dataSource);
//    mybatisPlus.setVfs(SpringBootVFS.class);
    mybatisPlus.setTypeAliasesPackage("com.zdww.agro.bi.core.entity");
    MybatisConfiguration mc = new MybatisConfiguration();
    mc.setDefaultScriptingLanguage(MybatisXMLLanguageDriver.class);
    mc.setCacheEnabled(false);
    mc.setLocalCacheScope(LocalCacheScope.STATEMENT);
//    添加打印sql语句和省略@Param注解
    mc.setLogImpl(StdOutImpl.class);
    mc.setUseActualParamName(true);
    mybatisPlus.setConfiguration(mc);
    ResourcePatternResolver resourceResolver = new PathMatchingResourcePatternResolver();
    Resource[] mappers = resourceResolver.getResources("classpath:mapper/*.xml");
    mybatisPlus.setMapperLocations(mappers);
    return mybatisPlus.getObject();

//    MybatisSqlSessionFactoryBean bean = new MybatisSqlSessionFactoryBean();
//    bean.setDataSource(dataSource);
//    bean.setTypeAliasesPackage("com.zdww.agro.bi.core.entity");
//    ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
//    bean.setMapperLocations(resolver.getResources("classpath:mapper/*.xml"));
//    MybatisConfiguration configuration = new MybatisConfiguration();
//    configuration.addInterceptor(new PaginationInterceptor());
//    bean.setConfiguration(configuration);
//    return bean.getObject();

  }

}
