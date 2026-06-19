package com.myproject.sms.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.myproject.sms.entity.Student;
import com.myproject.sms.repository.StudentRepository;
import com.myproject.sms.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	private final StudentRepository studentRepository;

	public StudentServiceImpl(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	// ------------------- GET ALL ----------------------
	@Override
	public List<Student> getallstudents() {
		return studentRepository.findAll();
	}

	// ------------------- POST (SAVE STUDENT) ----------------------
	@Override
	public Student saveStudent(Student student) {
		return studentRepository.save(student); // insert
	}

	// ------------------- GET BY ID ----------------------
	@Override
	public Student getStudentById(Long id) {
		return studentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found with id : " + id));
	}

	// ------------------- PUT (UPDATE STUDENT) ----------------------
	@Override
	public Student updateStudent(Long id, Student std) {

		Student existingStudent = studentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found with id : " + id));

		// Update fields
		existingStudent.setFirstName(std.getFirstName());
		existingStudent.setLastName(std.getLastName());
		existingStudent.setEmail(std.getEmail());

		// Save updated student
		return studentRepository.save(existingStudent);
	}

	// ------------------- DELETE ----------------------
	@Override
	public void deleteStudent(Long id) {

		Student existingStudent = studentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found with id : " + id));

		studentRepository.delete(existingStudent);
	}
}
