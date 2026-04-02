package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.response.ApiResponse;
import ra.edu.dto.CourseCreateRequest;
import ra.edu.dto.CourseUpdateRequest;
import ra.edu.entity.Course;
import ra.edu.response.CourseResponse;
import ra.edu.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            List<CourseResponse> courses = courseService.findAll();
            return new ResponseEntity<>(ApiResponse.ok("List of students", courses), HttpStatus.OK);
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }


    @PostMapping
    public ResponseEntity<?> create(@RequestBody CourseCreateRequest req) {
        try {
            CourseResponse created = courseService.createCourse(req);
            return new ResponseEntity<>(ApiResponse.ok("Course created", created), HttpStatus.CREATED);
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id,
                                    @RequestBody CourseUpdateRequest req) {
        try {
            CourseResponse updated = courseService.updateCourse(id, req);
            return ResponseEntity.ok(ApiResponse.ok("Course updated", updated));
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }

}
