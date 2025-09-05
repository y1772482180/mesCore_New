package com.hebeutr.mesproj;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.hebeutr.mesproj.mapper")
public class MesProjApplication {

    public static void main(String[] args) {
        SpringApplication.run(MesProjApplication.class, args);

    }

}
