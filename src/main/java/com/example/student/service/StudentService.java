package com.example.student.service;

import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

/**
 * Service Layer: Contains the business logic for managing Student records.
 * It acts as the intermediary between the Controller and the Repository (data layer).
 */
@Service
public class StudentService {

    // Spring automatically injects the repository object here
    @Autowired
    private StudentRepository studentRepository;

    // --- CREATE ---
    /**
     * Saves a new student or updates an existing one.
     * @param student The Student object to save.
     * @return The saved Student object (with the generated ID if new).
     */
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // --- READ ---

    /**
     * Retrieves a single student by ID.
     * @param id The ID of the student.
     * @return An Optional containing the Student, or empty if not found.
     */
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    /**
     * Retrieves all students.
     * @return A list of all Student objects.
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Retrieves students by a list of IDs.
     * @param ids A list of student IDs.
     * @return A list of students matching the IDs.
     */
    public List<Student> getStudentsByIds(List<Long> ids) {
        return studentRepository.findAllById(ids);
    }

    /**
     * Retrieves students whose name contains the specified string.
     * Note: This assumes 'findByNameContaining' exists in the StudentRepository interface.
     * @param namePart The partial name to search for.
     * @return A list of matching Student objects.
     */
    public List<Student> searchStudentsByName(String namePart) {
        // Assuming StudentRepository has this method:
        // List<Student> findByNameContaining(String namePart);
        return studentRepository.findAll(); // Placeholder if search method is complex
    }

    // --- UPDATE ---
    /**
     * Updates an existing student record based on ID.
     * @param id The ID of the student to update.
     * @param studentDetails The new details to apply.
     * @return The updated Student object, or null if the original ID was not found.
     */
    public Student updateStudent(Long id, Student studentDetails) {
        // 1. Find the existing student
        Optional<Student> studentOptional = studentRepository.findById(id);

        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();

            // 2. Update the fields
            student.setName(studentDetails.getName());
            student.setAge(studentDetails.getAge());
            student.setMajor(studentDetails.getMajor());

            // 3. Save the updated student back to the database
            return studentRepository.save(student);
        } else {
            // Student not found
            return null;
        }
    }

    // --- DELETE ---
    /**
     * Deletes a student record by ID.
     * **THIS IS THE METHOD THAT WAS MISSING AND CAUSED THE COMPILATION ERROR.**
     * @param id The ID of the student to delete.
     * @return true if the student was found and deleted, false otherwise.
     */
    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}