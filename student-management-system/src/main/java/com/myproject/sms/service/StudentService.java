package com.myproject.sms.service;
import java.util.List;

import com.myproject.sms.entity.Student;

public interface StudentService {

    List<Student> getallstudents();

    Student saveStudent(Student student);

    Student getStudentById(Long id);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);
}
