package com.example.StudentDemo.repository;

import com.example.StudentDemo.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {

}
