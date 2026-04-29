package com.shubhang.studentcrud.service;

import com.shubhang.studentcrud.dto.StudentRequest;
import com.shubhang.studentcrud.dto.StudentResponse;
import com.shubhang.studentcrud.exception.ResourceNotFoundException;
import com.shubhang.studentcrud.model.Student;
import com.shubhang.studentcrud.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private static final Logger log = LoggerFactory.getLogger(StudentService.class);
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public StudentResponse saveStudent(StudentRequest request) {
        log.info("Attempting to create student with email: {}", request.getEmail());
        if (repository.existsByEmail(request.getEmail())) {
            log.error("Failed to create student. Email already exists: {}", request.getEmail());
            throw new IllegalArgumentException("Student with this email already exists");
        }
        
        Student student = new Student(null, request.getName(), request.getEmail(), request.getCourse());
        int result = repository.save(student);
        if (result > 0) {
            log.info("Successfully created student: {}", student.getName());
            List<Student> created = repository.findByCourse(student.getCourse());
            return new StudentResponse(null, student.getName(), student.getEmail(), student.getCourse());
        } else {
            log.error("Failed to save student into database.");
            throw new RuntimeException("Failed to save student.");
        }
    }

    public List<StudentResponse> getAllStudents(int page, int size) {
        log.info("Fetching students with page: {}, size: {}", page, size);
        int offset = page * size;
        return repository.findAll(size, offset).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public StudentResponse getStudentById(int id) {
        log.info("Fetching student with id: {}", id);
        Student student = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found with id: {}", id);
                    return new ResourceNotFoundException("Student not found with id " + id);
                });
        return mapToResponse(student);
    }

    public StudentResponse updateStudent(int id, StudentRequest request) {
        log.info("Attempting to update student with id: {}", id);
        Student existingStudent = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Student not found with id: {}", id);
                    return new ResourceNotFoundException("Student not found with id " + id);
                });
        
        if (!existingStudent.getEmail().equals(request.getEmail()) && repository.existsByEmail(request.getEmail())) {
            log.error("Update failed. New email already exists: {}", request.getEmail());
            throw new IllegalArgumentException("Cannot update. Student with this new email already exists");
        }
        
        existingStudent.setName(request.getName());
        existingStudent.setEmail(request.getEmail());
        existingStudent.setCourse(request.getCourse());
        
        int result = repository.update(existingStudent);
        if (result > 0) {
            log.info("Successfully updated student with id: {}", id);
            return mapToResponse(existingStudent);
        } else {
            log.error("Failed to update student with id: {}", id);
            throw new RuntimeException("Failed to update student.");
        }
    }

    public void deleteStudent(int id) {
        log.info("Attempting to delete student with id: {}", id);
        repository.findById(id).orElseThrow(() -> {
            log.error("Student not found with id: {}", id);
            return new ResourceNotFoundException("Student not found with id " + id);
        });
        
        int result = repository.delete(id);
        if (result > 0) {
            log.info("Successfully deleted student with id: {}", id);
        } else {
            log.error("Failed to delete student with id: {}", id);
            throw new RuntimeException("Failed to delete student.");
        }
    }

    public List<StudentResponse> searchByCourse(String course) {
        log.info("Searching for students in course: {}", course);
        return repository.findByCourse(course).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    private StudentResponse mapToResponse(Student student) {
        return new StudentResponse(student.getId(), student.getName(), student.getEmail(), student.getCourse());
    }
}
