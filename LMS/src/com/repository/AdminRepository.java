package com.repository;

import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.dto.ProductDto;
import com.utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {


    public List<CourseDto> getCourseInfo() {
        List<CourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                    """;

            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()){
                CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getDouble("fee"),
                        rst.getString("instructor_name"),
                        rst.getString("department_name")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            IO.println("Operation Denied");
        }
        return list;
    }



    public List<LearnerDto> getLearnerInfo() {
        List<LearnerDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()) {
            String sql = """
                    select l.id as id,
                    l.name as name,
                    u.username as username,
                    c.main_email as email,
                    coalesce(a.city , 'Not Provided') as city
                    from learner l
                    LEFT JOIN user u ON l.user_id = u.id
                    LEFT JOIN contact c ON l.contact_id = c.id
                    LEFT JOIN address a ON l.address_id = a.id;
                    """;

            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()){
                LearnerDto dto = new LearnerDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            IO.println("Operation Denied");
        }
        return list;
    }


    // we are creating a method to fetch the data from the product and category tables
    public List<ProductDto> getProductInfo() {
        //step 1 creating a list to store all the retrieved product list
        List<ProductDto> list = new ArrayList<>();

        //step 2 establishing connection
        try(Connection con = DBConnection.dbConnect()) {
            //step 3 writing the sql query that fetches the required data from our tables
            String sql = """
                    select p.id as id, p.name as name, p.price as price, c.name as category_name
                    from product p
                    LEFT JOIN category c ON p.category_id = c.id;
        """;

            // step 4 create a prepared statement in order to execute the sql query
            PreparedStatement stmt = con.prepareStatement(sql);
            //step 5 creating a result set to store the retrieved value
            ResultSet rst = stmt.executeQuery();

            // when a value is being fetched it must be added to the list<ProductDto>
            while(rst.next()){
                ProductDto dto = new ProductDto(
                        rst.getInt("id"),
                        rst.getString("name"),
                        rst.getDouble("price"),
                        rst.getString("category_name")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            //IO.println("Operation Denied");
            e.printStackTrace();
        }
        return list;
    }

    public List<InstructorDto> getInstructorInfo() {
        List<InstructorDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()) {
            String sql = """
        SELECT i.id, i.name, i.salary,
               u.username, c.main_email, c.primary_contact, a.city
        FROM instructor i
        JOIN user u ON i.user_id = u.id
        LEFT JOIN contact c ON i.contact_id = c.id
        LEFT JOIN address a ON i.address_id = a.id
        """;

            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();
            while(rst.next()){
                InstructorDto dto = new InstructorDto(
                        rst.getLong("id"),
                        rst.getString("name"),
                        rst.getDouble("salary"),
                        rst.getString("username"),
                        rst.getString("main_email"),
                        rst.getString("primary_contact"),
                        rst.getString("city")
                );
                list.add(dto);
            }
        } catch (SQLException e) {
            //IO.println("Operation Denied");
            e.printStackTrace();
        }
        return list;
    }

}
