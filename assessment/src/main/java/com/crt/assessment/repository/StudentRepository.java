package com.crt.assessment.repository;

import com.crt.assessment.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // Q10
    List<Student> findByCity(String city);
    List<Student> findByNameAndCity(String name, String city);
    List<Student> findByEmailContaining(String keyword);
    long countByCity(String city);
}
