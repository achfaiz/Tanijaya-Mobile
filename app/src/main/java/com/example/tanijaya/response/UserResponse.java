package com.example.tanijaya.response;

import com.example.tanijaya.model.User;

public class UserResponse {

    private boolean success;
    private User data;
    private String message;

    public boolean isSuccess() {
        return success;
    }

    public User getData() {
        return data;
    }

    public String getMessage() {
        return message;
    }
}