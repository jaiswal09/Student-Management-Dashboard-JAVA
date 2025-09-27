package com.example.student.repository;

import com.example.student.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

/**
 * The Repository Interface for Student data access.
 * Extends JpaRepository to automatically inherit common CRUD methods.
 * <Student, Long> specifies the Entity (Student) and the type of its ID (Long).
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Custom method to find students whose name contains the search term.
     * Spring Data JPA automatically generates the necessary query for this method name.
     *
     * @param namePart A partial name string to search for.
     * @return A list of matching Student objects.
     */
    List<Student> findByNameContaining(String namePart);
}
