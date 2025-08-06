package com.hithesh.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.hithesh.binding.Student;
import com.hithesh.entity.StudentEntity;
import com.hithesh.repository.StudentRepository;

@Controller
public class StudentController {
	
	@Autowired
	private StudentRepository repo;

	// method to load student form
	
	@GetMapping("/")
	public String loadForm( Model model) {
		
		LoadFromData(model);
		
		return "index";
	}

	public void LoadFromData(Model model) {
		List<String> courseList=new ArrayList<String>();
		courseList.add("java");
		courseList.add("python");
		courseList.add("AWS");
		courseList.add("devOps");
		
		List<String> timeList=new ArrayList<String>();
		timeList.add("morning");
		timeList.add("afternoon");
		timeList.add("evening");
		
		Student student=new Student();
		
		model.addAttribute("student",student);
		model.addAttribute("courses", courseList);
		model.addAttribute("timings",timeList);
	}
	
	// method to save student form data
	@PostMapping("/save")
	public String handleSubmit(Student s ,Model model) {
		// logic to save
		StudentEntity entity=new StudentEntity();
		
		// copy data from binding obj to entity obj
		BeanUtils.copyProperties(s, entity);
		
		entity.setTimings(Arrays.toString(s.getTimings()));
		
		repo.save(entity);
		
		model.addAttribute("msg", "Student Saved");

		LoadFromData(model);

		return "index";
	}
	
	// method to display saved students data
	@GetMapping("/viewStudents")
	public String getStudentsData(Model model){
		
		// logic to fetch and send students data
		
		List<StudentEntity> studentsList = repo.findAll();
		
		model.addAttribute("students", studentsList);
		
		return "data";
	}
}
