package com.example.accountservice.dto.request;

public class CreateUserRequest {

    private String name;
    private String email;

    public CreateUserRequest() {
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
