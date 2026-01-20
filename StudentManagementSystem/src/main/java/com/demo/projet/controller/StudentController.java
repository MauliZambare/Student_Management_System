package com.demo.projet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.demo.projet.entity.Student;
import com.demo.projet.repository.StudentRepository;

@CrossOrigin(origins = "*")
@RestController
public class StudentController {

    @Autowired
    private StudentRepository repo;

    // ================= GET ALL STUDENTS =================
    // http://localhost:8080/students
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // ================= GET STUDENT BY ID =================
    // http://localhost:8080/students/1
    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable int id) {
        return repo.findById(id).orElseThrow();
    }

    // ================= ADD STUDENT =================
    // http://localhost:8080/student/add
    @PostMapping("/student/add")
    @ResponseStatus(code = HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return repo.save(student);
    }

    // ================= UPDATE STUDENT =================
    // http://localhost:8080/student/update/1
    @PutMapping("/student/update/{id}")
    public Student updateStudent(@PathVariable int id,
                                 @RequestBody Student updatedStudent) {

        Student student = repo.findById(id).orElseThrow();

        student.setName(updatedStudent.getName());
        student.setBranch(updatedStudent.getBranch());
        student.setPercentage(updatedStudent.getPercentage());

        return repo.save(student);
    }

    // ================= DELETE STUDENT =================
    // http://localhost:8080/student/delete/1
    @DeleteMapping("/student/delete/{id}")
    public Student deleteStudent(@PathVariable int id) {

        Student student = repo.findById(id).orElseThrow();
        repo.delete(student);
        return student;
    }
}
