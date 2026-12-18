package com.controller;

import com.dao.AdminDao;
import com.dao.InstructorDao;
import com.dao.ProductDao;
import com.dao.impl.AdminDaoImpl;
import com.dao.impl.InstructorDaoImpl;
import com.dao.impl.ProductDaoImpl;
import com.dto.CourseDto;
import com.dto.InstructorDto;
import com.dto.LearnerDto;
import com.dto.ProductDto;
import com.enums.Role;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class AdminController {

    Scanner sc = new Scanner(System.in);
    AdminDao adminDao = new AdminDaoImpl();
    ProductDao productDao = new ProductDaoImpl();
    InstructorDao instructorDao = new InstructorDaoImpl();

    public void displayMenu(){
        IO.println("----------ADMIN------------");
        IO.println("1 to onboard instructor"); //-- u guys do it
        IO.println("2 to view course info"); // done
        IO.println("3 to view learner info"); // i can do this now
        IO.println("4 to view instructor info");//-- u guys do it
        IO.println("5 to view Course by department");
        IO.println("6 to view Course info by sorting");
        IO.println("7 to view Product info");
        IO.println("0 to Exit");
        IO.println("---------------------------");
    }

    public boolean instructorSignUp() {
        IO.println("Enter name: ");
        String name = sc.nextLine();
        IO.println("Enter salary: ");
        int salary = sc.nextInt();
        IO.println("Enter username: ");
        String username = sc.nextLine();
        IO.println("Enter password: ");
        String password = sc.nextLine();
        IO.println("Enter primary contact: ");
        String phone = sc.nextLine();
        IO.println("Enter main email: ");
        String email = sc.nextLine();

        User user = new User(username, password, Role.LEARNER, true);
        Contact contact = new Contact();
        contact.setPrimaryContact(phone);
        contact.setPrimaryEmail(email);

        Instructor instructor = new Instructor( name,  salary,  user, contact);
        try {
            return instructorDao.onboardInstructor(instructor);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<CourseDto> getCoursesInfo() {
        return adminDao.getCourseInfo();
    }

    public List<InstructorDto> getInstructorInfo() {
        return adminDao.getInstructorInfo();
    }


    public List<LearnerDto> getLearnerInfo() {
        return adminDao.getLearnerInfo();
    }

    public List<CourseDto> getCourseInfoByDepartment() {
        return adminDao.getCourseInfoByDepartment();

    }
    public List<ProductDto> getProductInfo(){return productDao.getProductInfo();}

    public List<CourseDto> getCourseInfoWithSorting() {
        return adminDao.getCourseInfoWithSorting();
    }

}
