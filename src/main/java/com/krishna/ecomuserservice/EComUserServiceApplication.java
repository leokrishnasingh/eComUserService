package com.krishna.ecomuserservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class EComUserServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EComUserServiceApplication.class, args);
    }

}
