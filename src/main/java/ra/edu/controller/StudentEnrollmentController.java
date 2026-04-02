package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.response.ApiResponse;
import ra.edu.response.EnrollmentResponse;
import ra.edu.service.StudentEnrollmentService;

import java.util.List;

@RestController
@RequestMapping("/courses/{courseId}/enrollments")
@RequiredArgsConstructor
public class StudentEnrollmentController {
    private final StudentEnrollmentService enrollmentService;


    @PostMapping
    public ResponseEntity<?> enroll(@PathVariable Long courseId,
                                    @RequestParam Long studentId) {
        try {
            EnrollmentResponse enroll = enrollmentService.enrollStudent(studentId, courseId);
            return new ResponseEntity<>(ApiResponse.ok("Student enrolled", enroll), HttpStatus.OK);

        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }


    @DeleteMapping("/students/{studentId}")
    public ResponseEntity<?> remove(@PathVariable Long courseId,
                                    @PathVariable Long studentId) {
        try {
            EnrollmentResponse removed = enrollmentService.removeStudent(studentId, courseId);
            return new ResponseEntity<>(ApiResponse.ok("Student removed", removed), HttpStatus.OK);

        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }

    @GetMapping("/students")
    public ResponseEntity<?> search(@PathVariable Long courseId,
                                    @RequestParam String search) {
        try {
            List<EnrollmentResponse> result = enrollmentService.searchStudents(courseId, search);
            return new ResponseEntity<>(ApiResponse.ok("Search result", result), HttpStatus.OK);

        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }
}
