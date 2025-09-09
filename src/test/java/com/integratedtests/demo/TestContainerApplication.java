package com.integratedtests.demo;

import org.springframework.boot.SpringApplication;

public class TestContainerApplication {

    public static void main(String[] args) {
        SpringApplication.from(ContainerApplication::main).with(TestContainerConfiguration.class).run(args);
    }
}
