package com.example.board_service.dto;

public class UserDto {
    private Long userId;
    private String name;

    public UserDto(Long userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }
}
