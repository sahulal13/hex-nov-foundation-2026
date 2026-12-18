package com.dto;

public record CourseDto(int courseId,
                        String courseName,
                        double fee,
                        String instructorName,
                        String departmentName) {
    @Override
    public String toString() {
        return "CourseDto{" +
                "courseId=" + courseId +
                ", courseName='" + courseName + '\'' +
                ", fee=" + fee +
                ", instructorName='" + instructorName + '\'' +
                ", departmentName='" + departmentName + '\'' +
                '}';
    }
}
