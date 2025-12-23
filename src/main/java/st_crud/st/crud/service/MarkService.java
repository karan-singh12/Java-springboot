package st_crud.st.crud.service;

import st_crud.st.crud.entity.Mark;
import st_crud.st.crud.repository.MarkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MarkService {

    private final MarkRepository repository;

    // Assign marks to student
    public Mark assignMarks(Mark mark) {
        // Auto-calculate grade based on percentage
        String grade = calculateGrade(mark.getMarksObtained());
        mark.setGrade(grade);
        return repository.save(mark);
    }

    // Get all marks
    public List<Mark> getAllMarks() {
        return repository.findAll();
    }

    // Get mark by ID
    public Optional<Mark> getMarkById(Long id) {
        return repository.findById(id);
    }

    // Get all marks for a student
    public List<Mark> getMarksByStudentId(Long studentId) {
        return repository.findByStudentId(studentId);
    }

    // Get all marks for a subject
    public List<Mark> getMarksBySubjectId(Long subjectId) {
        return repository.findBySubjectId(subjectId);
    }

    // Get marks by student and exam type
    public List<Mark> getMarksByStudentAndExamType(Long studentId, String examType) {
        return repository.findByStudentIdAndExamType(studentId, examType);
    }

    // Update marks
    public Mark updateMarks(Long id, Mark mark) {
        if (repository.existsById(id)) {
            mark.setId(id);
            String grade = calculateGrade(mark.getMarksObtained());
            mark.setGrade(grade);
            return repository.save(mark);
        }
        return null;
    }

    // Delete marks
    public boolean deleteMarks(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    // Helper method to calculate grade
    private String calculateGrade(Integer marksObtained) {
        if (marksObtained >= 90) return "A+";
        else if (marksObtained >= 80) return "A";
        else if (marksObtained >= 70) return "B+";
        else if (marksObtained >= 60) return "B";
        else if (marksObtained >= 50) return "C";
        else if (marksObtained >= 40) return "D";
        else return "F";
    }
}
