package com.srinith.DockerStudentApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentRepo repo;




    @RequestMapping("/getStudents")
    public List<Student> getstudents(){
        return repo.findAll();

    }

    @RequestMapping("/addStudent")
    public void addStudent() {
        // add new student
        Student s = new Student();
        s.setName("Ramesh");
        s.setAge(30);
        repo.save(s);
    }
}
