package org.example.service;

import org.example.entity.Department;
import org.example.entity.Student;
import org.example.repository.DepartmentRepository;
import org.example.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    // SAVE DEPARTMENT
    public Department saveDepartment(
            Department department) {

        // set department inside each student
        for (Student student : department.getStudents()) {

            student.setDepartment(department);
        }

        return departmentRepository.save(department);
    }

    // GET ALL DEPARTMENTS
    public List<Department> getAllDepartments(){

        return departmentRepository.findAll();
    }

    // GET STUDENTS BY DEPARTMENT NAME
    public List<Student> getStudentsByDepartmentName(
            String deptName) {

        return studentRepository
                .findStudentsByDepartmentName(deptName);
    }
}
