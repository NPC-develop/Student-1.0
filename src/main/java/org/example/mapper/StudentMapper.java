package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.pojo.Student;
import java.util.List;


public interface StudentMapper {

    @Select("SELECT id, msg, data FROM student WHERE id = #{id}")
    Student findById(Integer id);

    @Select("SELECT id, msg, data FROM student")
    List<Student> findAll();

    @Insert("INSERT INTO student(msg, data) VALUES(#{msg}, #{data})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Student student);

    @Update("UPDATE student SET msg = #{msg}, data = #{data} WHERE id = #{id}")
    int update(Student student);

    @Delete("DELETE FROM student WHERE id = #{id}")
    int deleteById(Integer id);
}