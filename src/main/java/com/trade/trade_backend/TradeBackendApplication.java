package com.trade.trade_backend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@MapperScan("com.trade.trade_backend.mapper")
@SpringBootApplication(exclude = SecurityAutoConfiguration.class)  // ← 这一行关键
public class TradeBackendApplication {
	public static void main(String[] args) {
		SpringApplication.run(TradeBackendApplication.class, args);
	}
}
