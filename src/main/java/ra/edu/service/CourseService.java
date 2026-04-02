package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.dto.CourseCreateRequest;
import ra.edu.dto.CourseUpdateRequest;
import ra.edu.entity.Course;
import ra.edu.entity.Instructor;
import ra.edu.repository.CourseRepository;
import ra.edu.repository.InstructorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public List<Course> findAll(){
        return courseRepository.findAll();
    }

    public CourseCreateRequest createCourse(CourseCreateRequest req) {
        Instructor instructor = instructorRepository.findById(req.getInstructorId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instructor not found with id = " + req.getInstructorId()));
        Course course = new Course();
        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor);

        Course saved = courseRepository.save(course);

        CourseCreateRequest res = new CourseCreateRequest();
        res.setTitle(saved.getTitle());
        res.setStatus(saved.getStatus());
        res.setInstructorId(saved.getInstructor().getId());

        return res;

    }

    public CourseUpdateRequest updateCourse(Long id, CourseUpdateRequest req) {
        Course course = courseRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id = " + id));
        Instructor instructor = instructorRepository.findById(req.getInstructorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instructor not found with id = " + req.getInstructorId()));

        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        course.setInstructor(instructor);

        Course saved = courseRepository.save(course);

        CourseUpdateRequest res = new CourseUpdateRequest();
        res.setTitle(saved.getTitle());
        res.setStatus(saved.getStatus());
        res.setInstructorId(saved.getInstructor().getId());

        return res;

    }


}
