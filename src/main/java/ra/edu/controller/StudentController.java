package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.response.ApiResponse;
import ra.edu.dto.StudentCreateRequest;
import ra.edu.entity.Student;
import ra.edu.service.StudentService;

import java.util.List;


@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<?> findAll() {
        try {
            List<Student> students = studentService.findAll();
            return new ResponseEntity<>(ApiResponse.ok("List of students", students), HttpStatus.OK);
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }



    @PostMapping
    public ResponseEntity<?> create(@RequestBody StudentCreateRequest req) {
        try {
           StudentCreateRequest created = studentService.createStudent(req);
            return new ResponseEntity<>(ApiResponse.ok("Instructor created", created), HttpStatus.CREATED);
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }
}


