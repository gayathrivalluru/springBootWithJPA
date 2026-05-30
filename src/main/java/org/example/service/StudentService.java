package org.example.service;


import org.example.entity.Student;
import org.example.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public List<Student> findAllStudentsJPQL() {

        return repository.findAllStudentsJPQL();
    }

    public List<Student> studentByName(String name){
        return repository.findByName(name);
    }

    public List<Student> studentByAge(int age){
        return repository.findByAge(age);
    }

    public Student updateAge(Long id, int age) {

        Student student = repository.findById(id).orElse(null);

        if(student != null) {
            student.setAge(age);
            return repository.save(student);
        }
        return null;
    }


    public List<Student> getDepartments(){
        return repository.findAll();
    }

}
