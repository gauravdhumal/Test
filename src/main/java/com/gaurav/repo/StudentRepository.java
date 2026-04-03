package com.gaurav.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gaurav.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

}
