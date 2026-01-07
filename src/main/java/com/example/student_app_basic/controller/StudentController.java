package com.example.student_app_basic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.student_app_basic.model.Student;
import com.example.student_app_basic.repository.StudentRepository;

@Controller
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentRepository studentRepository;

	// List all students
	@GetMapping
	public String listStudents(Model model) {
		model.addAttribute("students", studentRepository.findAll());
		return "students/list";
	}

	// Show create form
	@GetMapping("/new")
	public String showCreateForm(Model model) {
		model.addAttribute("student", new Student());
		return "students/form";
	}

	// Create student
	@PostMapping
	public String createStudent(@ModelAttribute Student student) {
		studentRepository.save(student);
		return "redirect:/students";
	}

	// Show edit form
	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable Long id, Model model) {
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Invalid student Id:" + id));
		model.addAttribute("student", student);
		return "students/form";
	}

	// Update student
	@PostMapping("/update/{id}")
	public String updateStudent(@PathVariable Long id, @ModelAttribute Student student) {
		student.setId(id);
		studentRepository.save(student);
		return "redirect:/students";
	}

	// Delete student
	@GetMapping("/delete/{id}")
	public String deleteStudent(@PathVariable Long id) {
		studentRepository.deleteById(id);
		return "redirect:/students";
	}
}