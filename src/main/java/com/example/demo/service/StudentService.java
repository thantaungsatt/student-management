package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;
	
	public List<Student> getAllStudents(){
		return studentRepository.findAll();
	}
	
	public Student getStudentById(long id) {
		return studentRepository.findById(id).orElse(null);
	}
	
	public Student addStudent(Student student) {
		return studentRepository.save(student);
	}
	
	public String deleteStudent(long id) {
		if(studentRepository.existsById(id)) {
			studentRepository.deleteById(id);
			return "%s successfully deleted.".formatted(id);
		}
		return "Student Not Found";
	}
	
}
