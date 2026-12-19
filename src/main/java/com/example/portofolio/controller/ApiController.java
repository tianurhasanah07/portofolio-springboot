package com.example.portofolio.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.portofolio.model.ContactMessage;
import com.example.portofolio.model.Profile;
import com.example.portofolio.model.Project;
import com.example.portofolio.model.Skill;
import com.example.portofolio.service.PortofolioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortofolioService service;

    public ApiController(PortofolioService service) {
        this.service = service;
    }

    @GetMapping("/profile")
    public ResponseEntity<Profile> getProfile() {
        return ResponseEntity.ok(service.getProfile());
    }

    @GetMapping("/skills")
    public ResponseEntity<List<Skill>> getSkills() {
        return ResponseEntity.ok(service.getAllSkills());
    }

    @GetMapping("/projects")
    public ResponseEntity<List<Project>> getProjects() {
        return ResponseEntity.ok(service.getAllProjects());
    }

    @GetMapping("/projects/{id}")
    public ResponseEntity<Object> getProjectById(@PathVariable Long id) {
        var project = service.getProjectById(id);
        if (project.isPresent()) {
            return ResponseEntity.ok(project.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Proyek dengan id " + id + " tidak ditemukan"));
    }

    @PostMapping("/projects")
    public ResponseEntity<Project> createProject(@Valid @RequestBody Project project) {
        Project created = service.addProject(project);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<Object> updateProject(@PathVariable Long id, @Valid @RequestBody Project project) {
        var updated = service.updateProject(id, project);
        if (updated.isPresent()) {
            return ResponseEntity.ok(updated.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Proyek dengan id " + id + " tidak ditemukan"));
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Object> deleteProject(@PathVariable Long id) {
        boolean deleted = service.deleteProject(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Proyek dengan id " + id + " tidak ditemukan"));
    }

    @PostMapping("/contact")
    public ResponseEntity<ContactMessage> createContactMessage(@Valid @RequestBody ContactMessage message) {
        ContactMessage saved = service.saveMessage(message);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        Map<String, Object> response = new HashMap<>();
        response.put("status", 400);
        response.put("error", "Bad Request");
        response.put("messages", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}