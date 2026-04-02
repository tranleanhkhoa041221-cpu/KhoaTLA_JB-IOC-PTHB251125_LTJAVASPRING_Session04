package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.response.ApiResponse;
import ra.edu.dto.InstructorCreateRequest;
import ra.edu.response.InstructorResponse;
import ra.edu.service.InstructorService;

import java.util.List;

@RestController
@RequestMapping("/instructors")
@RequiredArgsConstructor
public class InstructorController {

    private final InstructorService instructorService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        try {
            List<InstructorResponse> instructors = instructorService.findAll();
            return new ResponseEntity<>(ApiResponse.ok("List of instructors", instructors), HttpStatus.OK);
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }


    @PostMapping
    public ResponseEntity<?> create(@RequestBody InstructorCreateRequest req) {
        try {
            InstructorResponse created = instructorService.createInstructor(req);
            return new ResponseEntity<>(ApiResponse.ok("Instructor created", created), HttpStatus.CREATED);
        } catch (ResponseStatusException e) {
            return new ResponseEntity<>(ApiResponse.error(e.getReason()), e.getStatusCode());
        }
    }
}


