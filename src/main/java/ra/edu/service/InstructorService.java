package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.dto.InstructorCreateRequest;
import ra.edu.dto.InstructorUpdateRequest;
import ra.edu.entity.Instructor;
import ra.edu.repository.InstructorRepository;
import ra.edu.response.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorService {
    private final InstructorRepository instructorRepository;


    public InstructorResponse createInstructor(InstructorCreateRequest req) {
        Instructor instructor = new Instructor();
        instructor.setName(req.getName());
        instructor.setEmail(req.getEmail());

            Instructor saved = instructorRepository.save(instructor);

        InstructorResponse res = new InstructorResponse();
        res.setId(saved.getId());
        res.setName(saved.getName());
        res.setEmail(saved.getEmail());
        res.setCourses(null);

        return res;
        }

    public InstructorResponse updateInstructor(Long id, InstructorUpdateRequest req) {

        Instructor ins = instructorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instructor not found"));

        ins.setName(req.getName());
        ins.setEmail(req.getEmail());

        Instructor saved = instructorRepository.save(ins);

        InstructorResponse res = new InstructorResponse();
        res.setId(saved.getId());
        res.setName(saved.getName());
        res.setEmail(saved.getEmail());

        List<CourseResponse> courseList = saved.getCourses().stream().map(c -> {

            CourseResponse cr = new CourseResponse();
            cr.setId(c.getId());
            cr.setTitle(c.getTitle());
            cr.setStatus(c.getStatus().name());

            InstructorShortResponse isr = new InstructorShortResponse();
            isr.setId(saved.getId());
            isr.setName(saved.getName());
            isr.setEmail(saved.getEmail());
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

        res.setCourses(courseList);

        return res;
    }


    public InstructorResponse findById(Long id) {

        Instructor ins = instructorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instructor not found"));

        InstructorResponse res = new InstructorResponse();
        res.setId(ins.getId());
        res.setName(ins.getName());
        res.setEmail(ins.getEmail());

        List<CourseResponse> courseList = ins.getCourses().stream().map(c -> {

            CourseResponse cr = new CourseResponse();
            cr.setId(c.getId());
            cr.setTitle(c.getTitle());
            cr.setStatus(c.getStatus().name());

            InstructorShortResponse isr = new InstructorShortResponse();
            isr.setId(ins.getId());
            isr.setName(ins.getName());
            isr.setEmail(ins.getEmail());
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

        res.setCourses(courseList);

        return res;
    }

        public List<InstructorResponse> findAll() {

        return instructorRepository.findAll().stream().map(i -> {

            InstructorResponse res = new InstructorResponse();
            res.setId(i.getId());
            res.setName(i.getName());
            res.setEmail(i.getEmail());
            List<CourseResponse> courseList = i.getCourses().stream().map(c -> {

                CourseResponse cr = new CourseResponse();
                cr.setId(c.getId());
                cr.setTitle(c.getTitle());
                cr.setStatus(c.getStatus().name());

                InstructorShortResponse isr = new InstructorShortResponse();
                isr.setId(i.getId());
                isr.setName(i.getName());
                isr.setEmail(i.getEmail());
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

            res.setCourses(courseList);

            return res;

        }).toList();
        }

}
