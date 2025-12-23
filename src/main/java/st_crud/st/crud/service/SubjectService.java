package st_crud.st.crud.service;

import st_crud.st.crud.entity.Subject;
import st_crud.st.crud.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final SubjectRepository repository;

    // Create new subject
    public Subject createSubject(Subject subject) {
        return repository.save(subject);
    }

    // Get all subjects
    public List<Subject> getAllSubjects() {
        return repository.findAll();
    }

    // Get subject by ID
    public Optional<Subject> getSubjectById(Long id) {
        return repository.findById(id);
    }

    // Get subject by code
    public Optional<Subject> getBySubjectCode(String subjectCode) {
        return repository.findBySubjectCode(subjectCode);
    }

    // Update subject
    public Subject updateSubject(Long id, Subject subject) {
        if (repository.existsById(id)) {
            subject.setId(id);
            return repository.save(subject);
        }
        return null;
    }

    // Delete subject
    public boolean deleteSubject(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
