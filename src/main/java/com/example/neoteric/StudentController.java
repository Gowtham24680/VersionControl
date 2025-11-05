package com.example.neoteric;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class StudentController {

    @GetMapping(value = "/student", produces = "application/json")
    public Map<String, Object> getStudentV1() {
        Map<String, Object> student = new HashMap<>();
        student.put("firstName", "Gowtham");
        student.put("lastName", "Reddy");
        student.put("email", "gowtham@gmail.com");
        student.put("course", "Computer Science");
        return student;
    }
}
