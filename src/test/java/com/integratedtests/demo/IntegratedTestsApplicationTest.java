package com.integratedtests.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestContainerConfiguration.class)
@SpringBootTest
public class IntegratedTestsApplicationTest {

    @Test
    void contextLoads() {

    }
}
