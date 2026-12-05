package com.daisy.lotterysystem;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class LogTest {

    private static final Logger logger = LoggerFactory.getLogger(LogTest.class);
    @Test
    void logTest(){
        System.out.println("hello world");
        logger.info("this is a info message");
    }
}
