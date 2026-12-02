package com.noflake.noflakebackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.noflake.noflakebackend.mapper")

public class NoflakeBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(NoflakeBackendApplication.class, args);
    }

}
