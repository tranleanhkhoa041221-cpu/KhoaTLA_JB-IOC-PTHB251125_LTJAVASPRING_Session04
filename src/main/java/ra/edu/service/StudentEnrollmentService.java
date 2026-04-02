package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.entity.Course;
import ra.edu.entity.Student;
import ra.edu.entity.StudentEnrollment;
import ra.edu.model.CourseStatus;
import ra.edu.repository.CourseRepository;
import ra.edu.repository.StudentEnrollmentRepository;
import ra.edu.repository.StudentRepository;
import ra.edu.response.CourseShortResponse;
import ra.edu.response.EnrollmentResponse;
import ra.edu.response.StudentShortResponse;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentEnrollmentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository enrollmentRepository;

        public EnrollmentResponse enrollStudent(Long studentId, Long courseId) {

            Course course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));

            if (course.getStatus() != CourseStatus.ACTIVE) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Course is not ACTIVE");
            }

            if (enrollmentRepository.existsByCourseIdAndStudentId(courseId, studentId)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Student already enrolled");
            }

            Student student = studentRepository.findById(studentId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

            StudentEnrollment se = new StudentEnrollment();
            se.setStudent(student);
            se.setCourse(course);
            se.setEnrolledAt(LocalDateTime.now());

            StudentEnrollment saved = enrollmentRepository.save(se);

            EnrollmentResponse er = new EnrollmentResponse();
            er.setId(saved.getId());
            er.setEnrolledAt(saved.getEnrolledAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));

            StudentShortResponse ss = new StudentShortResponse();
            ss.setId(student.getId());
            ss.setName(student.getName());
            ss.setEmail(student.getEmail());
            er.setStudent(ss);

            CourseShortResponse cs = new CourseShortResponse();
            cs.setId(course.getId());
            cs.setTitle(course.getTitle());
            cs.setCourseStatus(course.getStatus());
            er.setCourse(cs);

            return er;
        }

        public EnrollmentResponse removeStudent(Long studentId, Long courseId) {

            StudentEnrollment se = enrollmentRepository
                    .findByStudentIdAndCourseId(studentId, courseId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Not enrolled"));

            EnrollmentResponse er = new EnrollmentResponse();
            er.setId(se.getId());
            er.setEnrolledAt(se.getEnrolledAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));

            StudentShortResponse ss = new StudentShortResponse();
            ss.setId(se.getStudent().getId());
            ss.setName(se.getStudent().getName());
            ss.setEmail(se.getStudent().getEmail());
            er.setStudent(ss);

            CourseShortResponse cs = new CourseShortResponse();
            cs.setId(se.getCourse().getId());
            cs.setTitle(se.getCourse().getTitle());
            cs.setCourseStatus(se.getCourse().getStatus());
            er.setCourse(cs);

            enrollmentRepository.delete(se);

            return er;
        }

        public List<EnrollmentResponse> searchStudents(Long courseId, String keyword) {

            List<StudentEnrollment> list = enrollmentRepository.searchEnrollments(courseId, keyword);

            return list.stream()
                    .map(en -> {
                        EnrollmentResponse er = new EnrollmentResponse();
                        er.setId(en.getId());
                        er.setEnrolledAt(en.getEnrolledAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));

                        StudentShortResponse ss = new StudentShortResponse();
                        ss.setId(en.getStudent().getId());
                        ss.setName(en.getStudent().getName());
                        ss.setEmail(en.getStudent().getEmail());
                        er.setStudent(ss);

                        CourseShortResponse cs = new CourseShortResponse();
                        cs.setId(en.getCourse().getId());
                        cs.setTitle(en.getCourse().getTitle());
                        cs.setCourseStatus(en.getCourse().getStatus());
                        er.setCourse(cs);

                        return er;
                    })
                    .toList();
        }
    }




