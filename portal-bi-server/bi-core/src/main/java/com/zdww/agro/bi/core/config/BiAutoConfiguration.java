package com.zdww.agro.bi.core.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import javax.sql.DataSource;

@Configuration
@EnableConfigurationProperties({BiProperties.class})
@Import({MybatisplusConfig.class})
@ComponentScan("com.zdww.agro.bi.core")
public class BiAutoConfiguration {
  private final BiProperties biProperties;

  public BiAutoConfiguration(BiProperties biProperties) {
    this.biProperties = biProperties;
  }

  @Bean("biDataSource")
  public DataSource biDataSource() {
    DataSourceBuilder<HikariDataSource> dataSourceBuilder = DataSourceBuilder.create()
        .type(HikariDataSource.class)
        .driverClassName(biProperties.getDataSource().getDriverClassName())
        .url(biProperties.getDataSource().getUrl())
        .username(biProperties.getDataSource().getUsername())
        .password(biProperties.getDataSource().getPassword());
    return dataSourceBuilder.build();
  }

}
