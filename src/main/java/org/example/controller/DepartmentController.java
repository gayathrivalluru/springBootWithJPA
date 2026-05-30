package org.example.controller;
import java.util.*;

import org.example.entity.Department;
import org.example.entity.Student;
import org.example.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public Department saveDepartment(
            @RequestBody Department department) {

        return departmentService.saveDepartment(department);
    }

    @GetMapping("/AllDepartments")
    public List<Department> getAllDepartments(){
        return departmentService.getAllDepartments();
    }

    @GetMapping("/studentsByDeptName/{deptName}")
    public List<Student> getStudentsByName(@PathVariable String deptName){
        return departmentService.getStudentsByDepartmentName(deptName);
    }
}
