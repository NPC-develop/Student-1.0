package org.example;

import org.example.mapper.StudentMapper;
import org.example.pojo.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MapperTest {

    @Autowired
    private StudentMapper studentMapper;

    @Test
    public void testMapper() {
        System.out.println("=== 测试查询 ===");
        Student result = studentMapper.findById(1);
        if (result != null) {
            System.out.println("✅ 查询成功！");
            System.out.println("ID: " + result.getId());
        } else {
            System.out.println("⚠️ 没有找到 ID=1 的学生，请先插入数据");
        }
    }
}