package com.bookmyshow.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {"com.bookmyshow.booking", "com.bookmyshow.seat", "com.bookmyshow.common","com.bookmyshow.admin"})
@EntityScan(basePackages = "com.bookmyshow.common.models")
@EnableJpaRepositories(basePackages = "com.bookmyshow.common.repository")
public class AdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(AdminApplication.class, args);
    }

}
