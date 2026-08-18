package org.example.springtodolist;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringtodolistApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(SpringtodolistApplication.class, args);

    }

}
