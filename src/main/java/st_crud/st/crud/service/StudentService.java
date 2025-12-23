package st_crud.st.crud.service;

import st_crud.st.crud.entity.Student;
import st_crud.st.crud.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    // Create new student
    public Student createStudent(Student student) {
        return repository.save(student);
    }

    // Get all students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get student by ID
    public Optional<Student> getStudentById(Long id) {
        return repository.findById(id);
    }

    // Get student by enrollment number
    public Optional<Student> getByEnrollmentNumber(String enrollmentNumber) {
        return repository.findByEnrollmentNumber(enrollmentNumber);
    }

    // Get students by class
    public List<Student> getStudentsByClass(String className) {
        return repository.findByClassName(className);
    }

    // Get students by class and section
    public List<Student> getStudentsByClassAndSection(String className, String section) {
        return repository.findByClassNameAndSection(className, section);
    }

    // Update student
    public Student updateStudent(Long id, Student student) {
        if (repository.existsById(id)) {
            student.setId(id);
            return repository.save(student);
        }
        return null;
    }

    // Delete student
    public boolean deleteStudent(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
