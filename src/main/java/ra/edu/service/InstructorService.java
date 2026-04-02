package ra.edu.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import ra.edu.dto.InstructorCreateRequest;
import ra.edu.entity.Instructor;
import ra.edu.repository.InstructorRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstructorService {
    private final InstructorRepository instructorRepository;

    public Instructor findById(Long id) {
        return instructorRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Instructor not found with id = " + id));

    }

    public List<Instructor> findAll(){
        return instructorRepository.findAll();
    }

    public InstructorCreateRequest createInstructor(InstructorCreateRequest req) {
        Instructor instructor = new Instructor();
        instructor.setName(req.getName());
        instructor.setEmail(req.getEmail());

            Instructor saved = instructorRepository.save(instructor);

            InstructorCreateRequest res = new InstructorCreateRequest();
            res.setName(saved.getName());
            res.setEmail(saved.getEmail());

            return res;
        }



}
