package com.spring.mvc.jpa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;
    
 // List students with optional program filter, include distinct programs and total unique count
    @GetMapping("/")
    public String viewStudents(@RequestParam(value = "program", required = false) String program, Model model) {
        List<Student> students;
        if (program != null && !program.isBlank()) {
            students = studentRepository.findByProgramName(program);
        } else {
            students = studentRepository.findAll();
        }

        List<String> distinctPrograms = studentRepository.findDistinctProgramNames();
        long totalPrograms = studentRepository.countDistinctProgramName();

        model.addAttribute("students", students);
        model.addAttribute("distinctPrograms", distinctPrograms);
        model.addAttribute("totalPrograms", totalPrograms);
        model.addAttribute("currentFilter", program == null ? "" : program);
        return "index";
    }
    
    // Show add form
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    // Handle add (with server-side validation)
    @PostMapping("/add")
    public String addStudent(@Valid @ModelAttribute("student") Student student, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "add-student";
        }
        studentRepository.save(student);
        return "redirect:/";
    }
    
    // Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id:" + id));
        model.addAttribute("student", s);
        return "edit-student";
    }
    
    // Handle edit (with validation)
    @PostMapping("/edit/{id}")
    public String updateStudent(@PathVariable("id") Long id,
                                @Valid @ModelAttribute("student") Student student,
                                BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "edit-student";
        }
        student.setNumber(id);
        studentRepository.save(student);
        return "redirect:/";
    }

    // Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") Long id) {
        studentRepository.deleteById(id);
        return "redirect:/";
    }

    // View unique programs page (simple list)
    @GetMapping("/programs")
    public String viewUniquePrograms(Model model) {
        List<String> programs = studentRepository.findDistinctProgramNames();
        model.addAttribute("programs", programs);
        model.addAttribute("totalPrograms", programs.size());
        return "programs";
    }
}
