package ru.netology;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class M10T5Application {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(M10T5Application.class);
        app.setBannerMode(Banner.Mode.OFF);
        app.run(args);
    }

}
