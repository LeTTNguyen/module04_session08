package com.ra.controller;

import com.ra.exception.StudentNotFoundException;
import com.ra.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private List<Student> students = new ArrayList<Student>();
    public StudentController() {
        Student s1 = new Student("SV001","Nguyễn Văn A");
        Student s2 = new Student("SV002","Trần Thị B");
        Student s3 = new Student("SV003","Lê Văn C");
        students.add(s1);
        students.add(s2);
        students.add(s3);
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        throw new StudentNotFoundException("Sinh viên có " + id + " không tồn tại" );
    }

}
