package com.example.student.controller;

import com.example.student.model.Student;
import com.example.student.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Controller Layer: Handles incoming HTTP requests and sends HTTP responses.
 */
@RestController // Marks this class as a REST controller
@RequestMapping("/api/students") // Base path for all endpoints in this controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // 1. CREATE API (POST)
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student newStudent = studentService.saveStudent(student);
        // Returns the created student with a 201 Created status
        return new ResponseEntity<>(newStudent, HttpStatus.CREATED);
    }

    // 2. UPDATE API (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
        Student updatedStudent = studentService.updateStudent(id, studentDetails);

        if (updatedStudent != null) {
            // Returns the updated student with a 200 OK status
            return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
        } else {
            // Student not found, returns a 404 Not Found status
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 3. GET API (Filterable)
    // This single endpoint handles getting all, one, multiple IDs, or filtering by name.
    @GetMapping
    public ResponseEntity<List<Student>> getStudents(
            @RequestParam(required = false) String ids, // For "get more records" (comma-separated IDs)
            @RequestParam(required = false) String name) { // For filtering by name

        // Case 1: Filter by Name (e.g., /api/students?name=John)
        if (name != null && !name.isEmpty()) {
            List<Student> students = studentService.searchStudentsByName(name);
            return new ResponseEntity<>(students, HttpStatus.OK);
        }

        // Case 2: Filter by specific IDs (e.g., /api/students?ids=1,2,3)
        if (ids != null && !ids.isEmpty()) {
            try {
                // Split the comma-separated string into a list of Longs
                List<Long> idList = Arrays.stream(ids.split(","))
                                        .map(String::trim)
                                        .map(Long::valueOf)
                                        .collect(Collectors.toList());
                List<Student> students = studentService.getStudentsByIds(idList);
                return new ResponseEntity<>(students, HttpStatus.OK);
            } catch (NumberFormatException e) {
                // Return 400 Bad Request if IDs are not valid numbers
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        }

        // Case 3: Get All Students (e.g., /api/students)
        List<Student> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    // GET One Record (by ID) - also part of the 'Get API' requirement
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);

        if (student.isPresent()) {
            // Returns the student with a 200 OK status
            return new ResponseEntity<>(student.get(), HttpStatus.OK);
        } else {
            // Student not found, returns a 404 Not Found status
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // 4. DELETE API (DELETE)
    // **THIS IS THE MISSING METHOD TO FIX YOUR 'DELETE is not supported' ERROR**
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        boolean deleted = studentService.deleteStudent(id);

        if (deleted) {
            // Successful deletion, returns a 204 No Content status
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            // Student not found, returns a 404 Not Found status
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}