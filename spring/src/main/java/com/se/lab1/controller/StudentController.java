
package com.se.lab1.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.se.lab1.model.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api")

public class StudentController {

    private static ConcurrentHashMap<String, Student> studentDatabase =
            new ConcurrentHashMap<>();

    static {
        Student stud1001 = new Student("1001", "123456", "", "");
        studentDatabase.put(stud1001.getStudentId(), stud1001);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody StudentLoginRequest loginRequest) {

        String userId = loginRequest.getUserId();
        String password = loginRequest.getPassword();
        String role = loginRequest.getRole();

        Map<String, Object> response = new HashMap<>();

        // Validate input
        if (userId == null || userId.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {

            response.put("message", "User ID and Password cannot be empty.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        // 1. Faculty Login
        if ("FACULTY".equals(role)) {

            if ("faculty1".equals(userId) && "123".equals(password)) {

                response.put("status", "success");
                response.put("userId", userId);
                response.put("role", "FACULTY");

                return ResponseEntity.ok(response);

            } else {

                response.put("status", "error");
                response.put("message", "Invalid Faculty credentials.");

                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
        }

        // 2. Student Login
        if ("STUDENT".equals(role)) {

            Student student = studentDatabase.get(userId);

            if (student != null && student.getPassword().equals(password)) {

                response.put("status", "success");
                response.put("userId", student.getStudentId());
                response.put("name", student.getName());
                response.put("role", "STUDENT");

                return ResponseEntity.ok(response);

            } else {

                response.put("status", "error");
                response.put("message", "Invalid Student ID or Password.");

                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
            }
        }

        response.put("message", "Invalid role.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Student newStudent) {

        if (newStudent.getStudentId() == null ||
            newStudent.getStudentId().trim().isEmpty() ||
            newStudent.getPassword() == null ||
            newStudent.getPassword().trim().isEmpty()) {

            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "Student ID and Password cannot be empty.");

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }

        if (studentDatabase.containsKey(newStudent.getStudentId())) {

            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "Registration failed: Student ID already exists.");

            return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponse);
        }

        studentDatabase.put(newStudent.getStudentId(), newStudent);

        Map<String, String> successResponse = new HashMap<>();
        successResponse.put("message", "Registration successful!");

        return ResponseEntity.status(HttpStatus.CREATED).body(successResponse);
    }
}

