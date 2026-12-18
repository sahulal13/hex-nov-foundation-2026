package com.repository;


import com.model.Instructor;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InstructorRepository {
    public boolean onboardInstructor(Instructor instructor) throws SQLException {
        Connection con = DBConnection.dbConnect();
        try {
            // Step 3. insert instructor -- commit
            con.setAutoCommit(false);
            // Step 1. insert user and read its id given by DB
            String sql = "insert into `instructor` (name,salary,user,contact) " +
                    "values(?,?,?,?)";

            PreparedStatement pstmt = con.prepareStatement(sql);
            pstmt.setString(1, instructor.getName());
            pstmt.setDouble(2, instructor.getSalary());
            pstmt.setString(3, instructor.getUser().toString());
            pstmt.setString(4, instructor.getContact().toString());

            int rows = pstmt.executeUpdate(); // this is used for insert, update and delete op

            con.commit();

            return rows > 0;

        }catch(SQLException e){
            con.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }
}
