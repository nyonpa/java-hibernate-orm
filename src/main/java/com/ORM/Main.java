package com.ORM;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;




public class Main {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        // CREATE
        service.createStudent(110, "Tashi", "Java");

        // READ
        Student s = service.findStudent(10);
        System.out.println(s.getName());

        // UPDATE
        service.updateStudent(10, "Updated Name", "Python");

        // DELETE
        service.deleteStudent(10);
    }
}