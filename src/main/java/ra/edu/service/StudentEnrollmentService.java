package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.entity.Course;
import ra.edu.entity.Student;
import ra.edu.entity.StudentEnrollment;
import ra.edu.repository.CourseRepository;
import ra.edu.repository.StudentEnrollmentRepository;
import ra.edu.repository.StudentRepository;
import ra.edu.response.CourseShortResponse;
import ra.edu.response.EnrollmentResponse;
import ra.edu.response.StudentShortResponse;

@Service
@RequiredArgsConstructor
public class StudentEnrollmentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository enrollmentRepository;

    public EnrollmentResponse enrollStudent(Long studentId, Long courseId){
        if (enrollmentRepository.existsByCourseIdAndStudentId(courseId, studentId)){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Student already enrolled");
        }
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found with id = " + studentId));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found with id = " + courseId));

        StudentEnrollment enrollment = new StudentEnrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);

        StudentEnrollment saved = enrollmentRepository.save(enrollment);
        EnrollmentResponse enrollmentResponse = new EnrollmentResponse();
        enrollmentResponse.setId(saved.getId());

        StudentShortResponse shr = new StudentShortResponse();
        shr.setId(saved.getStudent().getId());
        shr.setName(saved.getStudent().getName());
        shr.setEmail(saved.getStudent().getEmail());
        enrollmentResponse.setStudent(shr);

        CourseShortResponse chr = new CourseShortResponse();
        chr.setId(saved.getCourse().getId());
        chr.setTitle(saved.getCourse().getTitle());
        chr.setCourseStatus(saved.getCourse().getStatus());
        enrollmentResponse.setCourse(chr);


        return enrollmentResponse;



    }


}
