package com.student.controller;

import com.student.model.Student;
import com.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@Tag(name = "Student Management", description = "APIs for managing student records - CRUD operations")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @Operation(summary = "Add a new student", description = "Creates a new student record in the system")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Student created successfully",
                content = @Content(schema = @Schema(implementation = Student.class))),
        @ApiResponse(responseCode = "400", description = "Validation failed - invalid input data",
                content = @Content(schema = @Schema(example = "{\"name\":\"Name is required\"}")))
    })
    @PostMapping
    public ResponseEntity<Student> addStudent(@Valid @RequestBody Student student) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addStudent(student));
    }

    @Operation(summary = "Get all students", description = "Retrieves a list of all student records")
    @ApiResponse(responseCode = "200", description = "List of students returned successfully",
            content = @Content(schema = @Schema(implementation = Student.class)))
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(service.getAllStudents());
    }

    @Operation(summary = "Get student by ID", description = "Retrieves a single student record by their ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Student found",
                content = @Content(schema = @Schema(implementation = Student.class))),
        @ApiResponse(responseCode = "404", description = "Student not found with given ID",
                content = @Content(schema = @Schema(example = "{\"error\":\"Student not found with ID: 999\"}")))
    })
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @Parameter(description = "ID of the student to retrieve", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(service.getStudentById(id));
    }

    @Operation(summary = "Update a student", description = "Updates an existing student record by ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Student updated successfully",
                content = @Content(schema = @Schema(implementation = Student.class))),
        @ApiResponse(responseCode = "404", description = "Student not found with given ID",
                content = @Content(schema = @Schema(example = "{\"error\":\"Student not found with ID: 999\"}"))),
        @ApiResponse(responseCode = "400", description = "Validation failed - invalid input data")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @Parameter(description = "ID of the student to update", example = "1") @PathVariable Long id,
            @Valid @RequestBody Student student) {
        return ResponseEntity.ok(service.updateStudent(id, student));
    }

    @Operation(summary = "Delete a student", description = "Deletes a student record by ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Student deleted successfully"),
        @ApiResponse(responseCode = "404", description = "Student not found with given ID",
                content = @Content(schema = @Schema(example = "{\"error\":\"Student not found with ID: 999\"}")))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @Parameter(description = "ID of the student to delete", example = "1") @PathVariable Long id) {
        service.deleteStudent(id);
        return ResponseEntity.ok("Student with ID " + id + " deleted successfully.");
    }
}
