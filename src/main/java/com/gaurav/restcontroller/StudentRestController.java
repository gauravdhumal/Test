package com.gaurav.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.gaurav.entity.Student;
import com.gaurav.repo.StudentRepository;

@RestController
public class StudentRestController {
	
	@Autowired
	StudentRepository studentRepository;
	
	@PostMapping("/save")
	public Student saveStudent(@RequestBody Student student) {
		
		Student save = studentRepository.save(student);
		
		return save;
		
	}

}
