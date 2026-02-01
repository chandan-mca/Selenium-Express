package com.seleniumexpress;

import com.seleniumexpress.dto.UserRequest;
import com.seleniumexpress.dto.UserResponse;
import com.seleniumexpress.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EmailServiceApplication implements CommandLineRunner {

    @Autowired
    UserService userService;

    public static void main(String[] args) {
        SpringApplication.run(EmailServiceApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//        UserResponse userResponse = userService.updateUserPartially(1, new UserRequest(null, "chandan@gmail.com") );
//        System.out.println("Updated User: " + userResponse);
    }
}
