package com.nokia.movietask;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NokiaMovieTaskApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(NokiaMovieTaskApplication.class);
        application.setWebApplicationType(WebApplicationType.NONE);

        var context = application.run(args);

        ConsoleRunner consoleRunner = context.getBean(ConsoleRunner.class);
        consoleRunner.run();
    }
}

