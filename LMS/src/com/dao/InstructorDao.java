package com.dao;

import com.model.Instructor;

import java.sql.SQLException;

public interface InstructorDao {

    boolean onboardInstructor(Instructor instructor) throws SQLException;

}