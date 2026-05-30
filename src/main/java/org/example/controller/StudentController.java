package org.example.controller;

import org.example.entity.Student;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    //READ ALL FROM DATABASE
    @GetMapping("/getAllStudents")
    public List<Student> getAllStudentsFromDB(){
        return studentService.getAllStudents();
    }

   @PostMapping
    public Student saveStudent(@RequestBody Student student) {

        return studentService.saveStudent(student);
    }

    @GetMapping("/findByName/{name}")
    public List<Student> getStudentByName(@PathVariable String name){
        return studentService.studentByName(name);
    }

    @GetMapping("/findByAge/{age}")
    public List<Student> getStudentByAge(@PathVariable int age){
        return studentService.studentByAge(age);
    }

    @PutMapping("/{id}/{age}")
    public Student updateAge(@PathVariable Long id,
            @PathVariable int age) {

        return studentService.updateAge(id, age);
    }

    //custom method
    @GetMapping("/AllStudents")
    public List<Student> findAllStudentsJPQL(){

        return studentService.findAllStudentsJPQL();
    }

    @GetMapping("/departments")
    public List<Student> findAllDepartments(){

        return studentService.getDepartments();
    }
}
