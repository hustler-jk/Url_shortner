package com.jagath.bitly;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class BitlyApplication {


    public static void main(String[] args) {
        SpringApplication.run(BitlyApplication.class, args);
}
}
