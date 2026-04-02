package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
