package com.example.iotmonitorbackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.iotmonitorbackend.mapper")  // 扫描 mapper 包，把接口交给 Spring 管理
public class IotMonitorBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(IotMonitorBackendApplication.class, args);
    }

}
