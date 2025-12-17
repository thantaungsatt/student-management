package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;


@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentService studentService;
	
	@GetMapping
	public List<Student>getAllStudents(){
		return studentService.getAllStudents();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Student>getStudentById(@PathVariable long id){
		Student student = studentService.getStudentById(id);
		if (student==null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(student);
	}
	
	@PostMapping
	public ResponseEntity<Student> addStudent(@RequestBody Student student){
		Student save=studentService.addStudent(student);
		return ResponseEntity.ok(save);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Student> updateStudent(@PathVariable long id, @RequestBody Student student){
		Student stu = studentService.getStudentById(id);
		if(stu==null) {
			return ResponseEntity.notFound().build();
		}
		stu.setName(student.getName());
		stu.setAge(student.getAge());
		stu.setEmail(student.getEmail());
		Student update = studentService.addStudent(stu);
		return ResponseEntity.ok(update);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable long id){
		String response = studentService.deleteStudent(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
	}
	
}
