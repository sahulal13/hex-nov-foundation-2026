package com.dao.impl;

import com.dao.InstructorDao;
import com.model.Instructor;
import com.repository.InstructorRepository;

import java.sql.SQLException;

public class InstructorDaoImpl implements InstructorDao {

    InstructorRepository instructorRepository =
            new InstructorRepository();

    @Override
    public boolean onboardInstructor(Instructor instructor) throws SQLException {

        return instructorRepository.onboardInstructor(instructor);

    }
}