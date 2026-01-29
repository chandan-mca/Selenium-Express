package com.seleniumexpress.mapper;

import com.seleniumexpress.dto.UserRequest;
import com.seleniumexpress.dto.UserResponse;
import com.seleniumexpress.entity.User;

import java.util.List;

public final class UserMapper {

    private UserMapper() {
        // utility class
    }

    // Entity → DTO
    public static UserResponse mapToDto(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    // DTO → Entity
    public static User mapToEntity(UserRequest request) {
        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        return user;
    }
}
