package com.eustache.orderprecessingservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class OrderPrecessingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderPrecessingServiceApplication.class, args);
    }

}
