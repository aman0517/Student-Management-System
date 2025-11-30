package com.project.StudentsManagementSystem.controller;

import com.project.StudentsManagementSystem.entity.StudentEntity;
import com.project.StudentsManagementSystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/home")
    public String home(){
        return "home";
    }

    @GetMapping("/students")
    public String getAllStudents(Model model)
    {
        model.addAttribute("students", studentService.getAllStudents());
        return "students";
    }

    @GetMapping("students/new")
    public String createStudentForm(Model model)
    {
        StudentEntity studentEntity = new StudentEntity();
        model.addAttribute("student", studentEntity);
        return "create-student";
    }

    @PostMapping("/students")
    public String saveStudent(@ModelAttribute("student") StudentEntity studentEntity)
    {
        studentService.saveStudent(studentEntity);
        return "redirect:/students";
    }

    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable int id, Model model)
    {
        model.addAttribute("student", studentService.getById(id));
        return "edit_student";
    }

    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable int id, @ModelAttribute("student") StudentEntity studentEntity){
        StudentEntity existingStudent = studentService.getById(id);
        existingStudent.setFirstName(studentEntity.getFirstName());
        existingStudent.setLastName(studentEntity.getLastName());
        existingStudent.setEmail(studentEntity.getEmail());

        studentService.saveStudent(existingStudent);
        return "redirect:/students";
    }

    @GetMapping("/students/{id}")
    public String deleteById(@PathVariable int id)
    {
        studentService.deleteById(id);
        return "redirect:/students";
    }
}