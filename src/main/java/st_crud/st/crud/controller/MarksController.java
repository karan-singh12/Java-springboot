
package st_crud.st.crud.controller;

import st_crud.st.crud.entity.Mark;
import st_crud.st.crud.service.MarkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/marks")
@RequiredArgsConstructor
@Tag(name = "Marks Management", description = "APIs for managing student marks")
public class MarksController {

    private final MarkService service;

    @PostMapping
    @Operation(summary = "Assign marks to student", description = "Assigns marks to a student for a subject")
    public ResponseEntity<Mark> assignMarks(@RequestBody Mark mark) {
        Mark assigned = service.assignMarks(mark);
        return new ResponseEntity<>(assigned, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all marks", description = "Retrieves all marks records")
    public ResponseEntity<List<Mark>> getAllMarks() {
        List<Mark> marks = service.getAllMarks();
        return ResponseEntity.ok(marks);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get mark by ID", description = "Retrieves a mark record by its ID")
    public ResponseEntity<Mark> getMarkById(@PathVariable Long id) {
        return service.getMarkById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get marks by student ID", description = "Retrieves all marks for a specific student")
    public ResponseEntity<List<Mark>> getMarksByStudentId(@PathVariable Long studentId) {
        List<Mark> marks = service.getMarksByStudentId(studentId);
        return ResponseEntity.ok(marks);
    }

    @GetMapping("/subject/{subjectId}")
    @Operation(summary = "Get marks by subject ID", description = "Retrieves all marks for a specific subject")
    public ResponseEntity<List<Mark>> getMarksBySubjectId(@PathVariable Long subjectId) {
        List<Mark> marks = service.getMarksBySubjectId(subjectId);
        return ResponseEntity.ok(marks);
    }

    @GetMapping("/student/{studentId}/exam/{examType}")
    @Operation(summary = "Get marks by student and exam type")
    public ResponseEntity<List<Mark>> getMarksByStudentAndExamType(
            @PathVariable Long studentId,
            @PathVariable String examType) {
        List<Mark> marks = service.getMarksByStudentAndExamType(studentId, examType);
        return ResponseEntity.ok(marks);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update marks", description = "Updates existing marks for a student")
    public ResponseEntity<Mark> updateMarks(@PathVariable Long id, @RequestBody Mark mark) {
        Mark updated = service.updateMarks(id, mark);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete marks", description = "Deletes a marks record")
    public ResponseEntity<Void> deleteMarks(@PathVariable Long id) {
        boolean deleted = service.deleteMarks(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}