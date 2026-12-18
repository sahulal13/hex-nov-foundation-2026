package com.dto;

public class InstructorDto {

    private long id;
    private String name;
    private double salary;
    private String username;
    private String email;
    private String phone;
    private String city;

    public InstructorDto(long id, String name, double salary,
                         String username, String email,
                         String phone, String city) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.city = city;
    }

    @Override
    public String toString() {
        return "InstructorDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}