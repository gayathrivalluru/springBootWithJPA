package org.example.repository;

import org.example.entity.Address;
import org.example.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByName(String name);
    List<Student> findByAge(int age);

    Student findStudentByName(String name);

    @Query("SELECT s FROM Student s")
    List<Student> findAllStudentsJPQL();

    List<Student> findStudentsByD(String deptName);


}