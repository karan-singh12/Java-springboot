package st_crud.st.crud.repository;

import st_crud.st.crud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEnrollmentNumber(String enrollmentNumber);

    Optional<Student> findByEmail(String email);

    List<Student> findByClassName(String className);

    List<Student> findByClassNameAndSection(String className, String section);
}
