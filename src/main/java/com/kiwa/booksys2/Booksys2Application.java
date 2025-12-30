package com.kiwa.booksys2;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.kiwa.booksys2")
@MapperScan("com.kiwa.booksys2.mapper")
public class Booksys2Application {

	public static void main(String[] args) {
		SpringApplication.run(Booksys2Application.class, args);
	}

}
