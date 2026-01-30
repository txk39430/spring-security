package org.example.security.springsecurity.controller;



import org.example.security.springsecurity.model.Student;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students = new ArrayList<>();
    @GetMapping("/students")
    public List<Student> students() {

        Student st1 = new Student();
        st1.setId(1);
        st1.setFirstName("Tejaswini");
        st1.setLastName("Kolluru");

        Student st2 = new Student();
        st2.setId(2);
        st2.setFirstName("Venky");
        st2.setLastName("Voru");

        students.add(st1);
        students.add(st2);
        return students;
    }


    @PostMapping("/students")
    @PreAuthorize("hasRole('ADMIN')")
    public  Student createStudent(@RequestBody Student student){
        students.add(student);
        return  student;
    }
}
