package com.seleniumexpress.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank(message = "name should not be blank or Null") String name,
        @NotBlank(message = "email should not be blank or Null") @Email String email) {
}
