package com.example.SampleAppDev;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

import java.sql.Driver;

@AutoConfiguration
public class DbConfig
{
    @Bean
    @ConditionalOnProperty(name =  "mysql.db" , havingValue = "true", matchIfMissing = false)
    public Mysql getMysql()
    {
        return new Mysql();
    }
}