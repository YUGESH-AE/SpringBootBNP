package com.example.springbootbnp.config;

import com.example.springbootbnp.service.BeanLifeCycle;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfiguration {

    @Bean
    public BeanLifeCycle beanLifeCycle(){
        return new BeanLifeCycle();
    }
}
