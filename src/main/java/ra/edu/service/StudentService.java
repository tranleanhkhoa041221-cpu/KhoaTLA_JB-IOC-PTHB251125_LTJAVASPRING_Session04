package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.dto.StudentCreateRequest;
import ra.edu.dto.StudentUpdateRequest;
import ra.edu.entity.Student;
import ra.edu.repository.StudentRepository;
import ra.edu.response.CourseShortResponse;
import ra.edu.response.EnrollmentResponse;
import ra.edu.response.StudentResponse;
import ra.edu.response.StudentShortResponse;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public List<StudentResponse> findAll() {
        return studentRepository.findAll()
                .stream().map(student -> {
                    StudentResponse srs = new StudentResponse();
                    srs.setId(student.getId());
                    srs.setName(student.getName());
                    srs.setEmail(student.getEmail());

                    List<EnrollmentResponse> enrollments = student.getEnrollments()
                            .stream().map(enrollment -> {
                                EnrollmentResponse ers = new EnrollmentResponse();
                                ers.setId(enrollment.getId());

                                StudentShortResponse ssr = new StudentShortResponse();
                                ssr.setId(enrollment.getStudent().getId());
                                ssr.setName(enrollment.getStudent().getName());
                                ssr.setEmail(enrollment.getStudent().getEmail());
                                ers.setStudent(ssr);

                                CourseShortResponse csr = new CourseShortResponse();
                                csr.setId(enrollment.getCourse().getId());
                                csr.setTitle(enrollment.getCourse().getTitle());
                                ers.setCourse(csr);

                                return ers;
                            })
                            .toList();
                    srs.setEnrollments(enrollments);
                    return srs;

                })
                .toList();
    }


    public StudentResponse createStudent(StudentCreateRequest req) {
        Student student = new Student();
        student.setName(req.getName());
        student.setEmail(req.getEmail());

        Student saved = studentRepository.save(student);

        StudentResponse srs = new StudentResponse();
        srs.setId(saved.getId());
        srs.setName(saved.getName());
        srs.setEmail(saved.getEmail());
        srs.setEnrollments(null);

        return srs;

    }

    public StudentResponse updateStudent(Long id, StudentUpdateRequest req) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));

        student.setName(req.getName());
        student.setEmail(req.getEmail());

        Student updated = studentRepository.save(student);

        StudentResponse srs = new StudentResponse();
        srs.setId(updated.getId());
        srs.setName(updated.getName());
        srs.setEmail(updated.getEmail());

        List<EnrollmentResponse> enrollments = updated.getEnrollments()
                .stream().map(enrollment -> {
                    EnrollmentResponse ers = new EnrollmentResponse();
                    ers.setId(enrollment.getId());

                    StudentShortResponse ssr = new StudentShortResponse();
                    ssr.setId(enrollment.getStudent().getId());
                    ssr.setName(enrollment.getStudent().getName());
                    ssr.setEmail(enrollment.getStudent().getEmail());
                    ers.setStudent(ssr);

                    CourseShortResponse csr = new CourseShortResponse();
                    csr.setId(enrollment.getCourse().getId());
                    csr.setTitle(enrollment.getCourse().getTitle());
                    csr.setCourseStatus(enrollment.getCourse().getStatus());
                    ers.setCourse(csr);

                    return ers;
                })
                .toList();
        srs.setEnrollments(enrollments);

        return srs;

    }


}

