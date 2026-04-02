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
import ra.edu.response.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

        public List<CourseResponse> findAll() {

            List<Course> list = courseRepository.findAll();

            return list.stream().map(c -> {

                CourseResponse cr = new CourseResponse();
                cr.setId(c.getId());
                cr.setTitle(c.getTitle());
                cr.setStatus(c.getStatus().name());

                InstructorShortResponse isr = new InstructorShortResponse();
                isr.setId(c.getInstructor().getId());
                isr.setName(c.getInstructor().getName());
                isr.setEmail(c.getInstructor().getEmail());
                cr.setInstructor(isr);


                List<EnrollmentResponse> enrollList = c.getEnrollments().stream().map(en -> {

                    EnrollmentResponse er = new EnrollmentResponse();
                    er.setId(en.getId());

                    StudentShortResponse ss = new StudentShortResponse();
                    ss.setId(en.getStudent().getId());
                    ss.setName(en.getStudent().getName());
                    ss.setEmail(en.getStudent().getEmail());
                    er.setStudent(ss);

                    CourseShortResponse cs = new CourseShortResponse();
                    cs.setId(c.getId());
                    cs.setTitle(c.getTitle());
                    cs.setCourseStatus(c.getStatus());
                    er.setCourse(cs);

                    return er;

                }).toList();

                cr.setEnrollments(enrollList);

                return cr;

            }).toList();
        }


        public CourseResponse createCourse(CourseCreateRequest req) {

            Instructor instructor = instructorRepository.findById(req.getInstructorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Instructor not found with id = " + req.getInstructorId()));

            Course course = new Course();
            course.setTitle(req.getTitle());
            course.setStatus(req.getStatus());
            course.setInstructor(instructor);

            Course saved = courseRepository.save(course);

            CourseResponse cr = new CourseResponse();
            cr.setId(saved.getId());
            cr.setTitle(saved.getTitle());
            cr.setStatus(saved.getStatus().name());

            InstructorShortResponse isr = new InstructorShortResponse();
            isr.setId(instructor.getId());
            isr.setName(instructor.getName());
            isr.setEmail(instructor.getEmail());
            cr.setInstructor(isr);

            cr.setEnrollments(List.of());

            return cr;
        }


        public CourseResponse updateCourse(Long id, CourseUpdateRequest req) {

            Course course = courseRepository.findById(id)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Course not found with id = " + id));

            Instructor instructor = instructorRepository.findById(req.getInstructorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                            "Instructor not found with id = " + req.getInstructorId()));

            course.setTitle(req.getTitle());
            course.setStatus(req.getStatus());
            course.setInstructor(instructor);

            Course saved = courseRepository.save(course);

            CourseResponse cr = new CourseResponse();
            cr.setId(saved.getId());
            cr.setTitle(saved.getTitle());
            cr.setStatus(saved.getStatus().name());

            InstructorShortResponse isr = new InstructorShortResponse();
            isr.setId(instructor.getId());
            isr.setName(instructor.getName());
            isr.setEmail(instructor.getEmail());
            cr.setInstructor(isr);

            List<EnrollmentResponse> enrollList = saved.getEnrollments().stream().map(en -> {

                EnrollmentResponse er = new EnrollmentResponse();
                er.setId(en.getId());

                StudentShortResponse ss = new StudentShortResponse();
                ss.setId(en.getStudent().getId());
                ss.setName(en.getStudent().getName());
                ss.setEmail(en.getStudent().getEmail());
                er.setStudent(ss);

                CourseShortResponse cs = new CourseShortResponse();
                cs.setId(saved.getId());
                cs.setTitle(saved.getTitle());
                cs.setCourseStatus(saved.getStatus());
                er.setCourse(cs);

                return er;

            }).toList();

            cr.setEnrollments(enrollList);

            return cr;
        }
    }
