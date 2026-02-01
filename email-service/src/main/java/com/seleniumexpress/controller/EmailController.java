package com.seleniumexpress.controller;

import com.seleniumexpress.dto.UserResponse;
import com.seleniumexpress.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/emails/api/v1")
public class EmailController {

    private final UserService userService;

    public EmailController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/welcome/{userId}")
    public String welcomeEmail(@PathVariable Long userId) {

        UserResponse userResponse = userService.getUserById(userId);

        String emailTemplate = """
                Hi %s,
                
                Your email: %s has been registered successfully.
                Welcome to our platform!
                
                Best regards,
                The Team
                """.formatted(userResponse.name(), userResponse.email());

        System.out.println(emailTemplate);
        return "Email sent to userId: " + userId + "\nname: " + userResponse.name() + "\nemail: " + userResponse.email();
    }
}
