package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.dao.StudentDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {
    
    @Autowired
    private StudentDao studentDao;
    
    // Home page - show the index.html
    @GetMapping("/")
    public String home() {
        return "index";
    }
    
    @GetMapping("/index239J59")
    public String homeAlternative() {
        return "index";
    }
    
    // List all students
    @GetMapping("/students")
    public String listStudents(Model model) {
        model.addAttribute("students", studentDao.findAll());
        return "studentlist";
    }
    
    // Show add student form
    @GetMapping("/students/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "studentform";
    }
    
    // Save student
    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute Student student) {
        studentDao.save(student);
        return "redirect:/students";
    }
    
    // Show edit form
    @GetMapping("/students/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentDao.findById(id).orElse(null);
        model.addAttribute("student", student);
        return "studentform";
    }
    
    // Delete student
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentDao.deleteById(id);
        return "redirect:/students";
    }
}