package org.example.service;

import org.example.pojo.Student;
import org.example.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentMapper studentMapper;

    public Student findById(Integer id) {
        return studentMapper.findById(id);
    }

    public List<Student> findAll() {
        return studentMapper.findAll();
    }

    @Transactional
    public int insert(Student student) {
        return studentMapper.insert(student);
    }

    @Transactional
    public int update(Student student) {
        return studentMapper.update(student);
    }

    @Transactional
    public int deleteById(Integer id) {
        return studentMapper.deleteById(id);
    }
}