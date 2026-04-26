package org.example.controller;

import org.example.pojo.Student;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {// 名字随便改
    @Autowired
    private StudentService studentService;

    @GetMapping("/student/{id}")
    public Student findId(@PathVariable Integer id) {
        return studentService.findById(id);
    }

    @GetMapping("/student/list")
    public List<Student> findAll() {
        return studentService.findAll();
    }

    @PostMapping("/student")
    public int insert(@RequestBody Student student) {
        return studentService.insert(student);
    }

    @PutMapping("/student")
    public int update(@RequestBody Student student) {
        return studentService.update(student);
    }

    @DeleteMapping("/student/{id}")
    public int delete(@PathVariable Integer id) {
        return studentService.deleteById(id);
    }

}