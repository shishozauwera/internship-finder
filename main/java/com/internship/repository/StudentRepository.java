package com.internship.repository;

import com.internship.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByEmail(String email);

    long countByEmail(String email);

    Optional<Student> findByUsername(String username);
    
    boolean existsByEmail(String email);
}
