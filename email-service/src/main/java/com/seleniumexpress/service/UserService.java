package com.seleniumexpress.service;

import com.seleniumexpress.dto.UserRequest;
import com.seleniumexpress.dto.UserResponse;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class UserService {

    private final RestClient restClient;

    public UserService(RestClient restClient) {
        this.restClient = restClient;
    }

    public UserResponse getUserById(Long id){

        UserResponse userResponse = restClient
                .get()
                .uri("/users/{id}", id)
                .retrieve()
                .body(UserResponse .class);
        return userResponse;
    }

    public List<UserResponse> getUsers(){

        List<UserResponse> allUsersList = restClient
                .get()
                .uri("/users")
                .retrieve()
                .body(new ParameterizedTypeReference<List<UserResponse>>(){} );

        System.out.println(allUsersList);
        return allUsersList;
    }

    public UserResponse createUser(UserRequest userRequest) {
        UserResponse userResponse = restClient
                .post()
                .uri("/users")
                .contentType(MediaType.APPLICATION_JSON)
                .body(userRequest)
                .retrieve()
                .body(UserResponse.class);
        return userResponse;
    }

    public UserResponse updateUser(long id, UserRequest userRequest) {
        UserResponse userResponse = restClient
                .put()
                .uri("/users/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(userRequest)
                .retrieve()
                .body(UserResponse.class);
        return userResponse;
    }

    public void deleteUser(long id) {
        ResponseEntity<Void> responseEntity = restClient
                .delete()
                .uri("/users/{id}", id)
                .retrieve()
                .toBodilessEntity();

        System.out.println(responseEntity);
    }

    public UserResponse updateUserPartially(long id, UserRequest userRequest) {
        UserResponse userResponse = restClient
                .patch()
                .uri("/users/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(userRequest)
                .retrieve()
                .body(UserResponse.class);
        return userResponse;
    }
}
