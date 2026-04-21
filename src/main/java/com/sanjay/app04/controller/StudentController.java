package com.sanjay.app04.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sanjay.app04.model.Student;
import com.sanjay.app04.repo.StudentRepo;

@RestController
@RequestMapping("api/v1")
public class StudentController {
	
	@Autowired
	StudentRepo studentRepo;
	
	@PostMapping("/insertStudent")
	Student insertStudent(@RequestBody Student student) {
		return studentRepo.save(student);
	}
	
	@GetMapping("/getStudent")
	List<Student> getAllStudents(){
		return studentRepo.findAll();
	}
	
	@GetMapping("/getStudent/{id}")
	Optional<Student> getStudentById(@PathVariable("id") int id) {
		return studentRepo.findById(id);
	}
	
	@DeleteMapping
	String deleteStudentById(@PathVariable("id") int id) {
		studentRepo.deleteById(id);
		return "Deleted Successfully " + id;
	}
	
	@GetMapping("/getStudentByUname/{uname}")
	Student getStudentByUsername(@PathVariable("uname") String uname) {
		return studentRepo.findByUname(uname);
	}
	
	@PutMapping("/updateStudent/{id}")
	Student updateStudent(@PathVariable("id") int id, @RequestBody Student student) {
		Optional<Student> prevStd = studentRepo.findById(id);
		Student prevstd1 = prevStd.get();
		prevstd1.setAge(student.getAge());
		prevstd1.setName(student.getName());
		prevstd1.setUname(student.getUname());
		prevstd1.setPassword(student.getPassword());
		prevstd1.setPhone(student.getPhone());
		studentRepo.save(prevstd1);
		return prevstd1;
		
	}
	
	@PatchMapping("/updateStudent1/{id}")
	Student updateStudent1(@PathVariable("id") int id, @RequestBody Student student) {
		Optional<Student> prevStd = studentRepo.findById(id);
		Student prevstd1 = prevStd.get();
		prevstd1.setAge(student.getAge());
		studentRepo.save(prevstd1);
		return prevstd1;
		
	}

}
