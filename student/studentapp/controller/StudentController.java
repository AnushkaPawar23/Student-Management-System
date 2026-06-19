package com.student.studentapp.controller;

import com.student.studentapp.entity.Student;
import com.student.studentapp.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @PostMapping
    public Student saveStudents(Student student){
        return studentService.saveStudent(student);
    }
    @GetMapping
    public List<Student> getAllStudents(){
        return studentService.getAllStudent();
    }
    @GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable Integer id){
        return studentService.getStudentByIDi(id);
    }
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id, @RequestBody Student updatedStudent){
        return studentService.updateStudent(id, updatedStudent);
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id){
        return studentService.deleteStudent(id);
    }
}
