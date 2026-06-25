package com.bookshare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookshareApplication {

    public static void main(String[] args) {
        // Intha single line thaan un automatic embedded Tomcat server (8080) ah trigger pannuthu machi.
        SpringApplication.run(BookshareApplication.class, args);
    }
}