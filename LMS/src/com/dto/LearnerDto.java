package com.dto;

public record LearnerDto(int id,
                         String name,
                         String username,
                         String email,
                         String city) {
    @Override
    public String toString() {
        return "LearnerDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
