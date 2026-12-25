package com.example.springbootbnp.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Service;

@Slf4j
public class BeanLifeCycle implements InitializingBean, DisposableBean {

    public BeanLifeCycle(){
        log.info("1.constructor is invoked");
    }

    @PostConstruct
    public void init(){
        log.info("2.Post construct is called");
    }

    @PreDestroy
    public void preDestroy(){
        log.info("3.destroy is called");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        log.info("3.InitializingBean called");
    }
    @Override
    public void destroy() {
        log.info("DisposableBean destroy called");
    }

    public void executeAroundAOP(){
        log.info("This method is called from Bean life cycle");
    }
}
