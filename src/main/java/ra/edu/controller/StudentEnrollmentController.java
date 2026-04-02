package ra.edu.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.response.ApiResponse;
import ra.edu.service.StudentEnrollmentService;

@RestController
@RequestMapping("/students-enrollments")
public class StudentEnrollmentController {
        private final StudentEnrollmentService enrollmentService;

        public StudentEnrollmentController(StudentEnrollmentService enrollmentService) {
            this.enrollmentService = enrollmentService;
        }

        @PostMapping
        public ResponseEntity<?> enroll(@RequestParam Long studentId,
                                        @RequestParam Long courseId) {
            try {
              enroll = enrollmentService.enrollStudent(studentId, courseId);
                return new ResponseEntity<>(ApiResponse.ok("Student enrolled", enroll),HttpStatus.OK);
            } catch (ResponseStatusException e) {
                return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
            }
        }
    }


