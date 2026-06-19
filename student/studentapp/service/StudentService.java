package com.student.studentapp.service;

import com.student.studentapp.entity.Student;
import com.student.studentapp.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student){
        return studentRepository.save(student);
    }
    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }
    public Optional<Student> getStudentByIDi(Integer id){
        return studentRepository.findById(id);
    }
    public Student updateStudent(Integer id, Student updatedStudent) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with Id: " + id));
        existing.setName(updatedStudent.getName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setAge(updatedStudent.getAge());
        existing.setCity(updatedStudent.getCity());
       return studentRepository.save(existing);
    }

    public String deleteStudent(Integer id){
        studentRepository.deleteById(id);
        return "Student with id " + id + " deleted successfully!";
    }
}

