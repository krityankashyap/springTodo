package org.example.todo;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TodoApplication {
    /**
     *
     *  We have to load dotenv variable here..
     */


    public static void main(String[] args) {

        Dotenv dotenv = Dotenv.load();
        System.setProperty("PORT", dotenv.get("PORT"));

        SpringApplication.run(TodoApplication.class, args);
    }

}
