package org.test.bai2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.test.bai2.service.DemoService;

@SpringBootApplication
public class Bai2Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai2Application.class, args);
    }
    @Bean
    public CommandLineRunner testLog(DemoService demoService) {
        return args -> {
            demoService.checkGiftCode("VIP", "user_01");
            demoService.checkGiftCode("EXPIRED", "user_02");
            demoService.checkGiftCode("ANY_OTHER_CODE", "user_03");
        };
    }
}
