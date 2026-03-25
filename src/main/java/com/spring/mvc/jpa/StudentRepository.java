package com.spring.mvc.jpa;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByProgramName(String programName);
    
    @Query("SELECT DISTINCT s.programName FROM Student s")
    List<String> findDistinctProgramNames();

    @Query("SELECT COUNT(DISTINCT s.programName) FROM Student s")
    long countDistinctProgramName();
}
