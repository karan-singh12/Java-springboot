package st_crud.st.crud.controller;

import st_crud.st.crud.entity.Subject;
import st_crud.st.crud.service.SubjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
@Tag(name = "Subject Management", description = "APIs for managing subjects")
public class SubjectController {

    private final SubjectService service;

    @PostMapping
    @Operation(summary = "Create new subject", description = "Creates a new subject")
    public ResponseEntity<Subject> createSubject(@RequestBody Subject subject) {
        Subject created = service.createSubject(subject);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all subjects", description = "Retrieves all subjects")
    public ResponseEntity<List<Subject>> getAllSubjects() {
        List<Subject> subjects = service.getAllSubjects();
        return ResponseEntity.ok(subjects);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get subject by ID", description = "Retrieves a subject by its ID")
    public ResponseEntity<Subject> getSubjectById(@PathVariable Long id) {
        return service.getSubjectById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/code/{subjectCode}")
    @Operation(summary = "Get subject by code")
    public ResponseEntity<Subject> getBySubjectCode(@PathVariable String subjectCode) {
        return service.getBySubjectCode(subjectCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update subject", description = "Updates an existing subject")
    public ResponseEntity<Subject> updateSubject(@PathVariable Long id, @RequestBody Subject subject) {
        Subject updated = service.updateSubject(id, subject);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete subject", description = "Deletes a subject")
    public ResponseEntity<Void> deleteSubject(@PathVariable Long id) {
        boolean deleted = service.deleteSubject(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
