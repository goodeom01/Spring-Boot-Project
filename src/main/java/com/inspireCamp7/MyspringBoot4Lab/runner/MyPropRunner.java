package com.inspireCamp7.MyspringBoot4Lab.runner;

import com.inspireCamp7.MyspringBoot4Lab.property.MyPropProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MyPropRunner implements ApplicationRunner {
    @Value("${myprop.username}")
    private String userName;

    @Value("${myprop.port}")
    private int port;

    @Autowired
    private MyPropProperties myPropProperties;


    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.info("User Name: {}", userName);
        log.info("Port:{}", port);

        log.debug("환경변수 User Name: {}", myPropProperties.getUserName());
        log.debug("환경변수 Port:{}", myPropProperties.getPort());
    }
}
