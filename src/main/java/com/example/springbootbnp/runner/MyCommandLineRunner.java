package com.example.springbootbnp.runner;

import com.example.springbootbnp.service.BeanLifeCycle;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MyCommandLineRunner implements CommandLineRunner {

    private final BeanLifeCycle beanLifeCycle;

    public MyCommandLineRunner(BeanLifeCycle beanLifeCycle) {
        this.beanLifeCycle = beanLifeCycle;
    }


    @Override
    public void run(String... args) throws Exception {
        beanLifeCycle.executeAroundAOP();
    }
}
