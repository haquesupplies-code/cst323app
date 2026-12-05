package com.example.cst323app.controller;

import com.example.cst323app.entity.Student;
import com.example.cst323app.service.StudentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private static final Logger logger = LoggerFactory.getLogger(StudentController.class);

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public String listStudents(Model model) {
        logger.info("GET /students - listing all students");
        model.addAttribute("students", service.findAll());
        return "students/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        logger.info("GET /students/new - showing create form");
        model.addAttribute("student", new Student());
        return "students/form";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {
        logger.info("POST /students/save - saving student");
        service.save(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        logger.info("GET /students/edit/{} - showing edit form", id);
        Student student = service.findById(id);
        if (student == null) {
            logger.warn("Student not found with id: {}", id);
            return "redirect:/students";
        }
        model.addAttribute("student", student);
        return "students/form";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        logger.info("GET /students/delete/{} - deleting student", id);
        service.deleteById(id);
        return "redirect:/students";
    }
}