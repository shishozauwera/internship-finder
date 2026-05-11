package com.internship.controller;

import com.internship.model.Application;
import com.internship.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    private static final String UPLOAD_DIR = "uploads/documents/";

    @GetMapping
    public List<Application> getAllApplications() {
        return applicationService.getAllApplications();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Application> getApplicationById(@PathVariable Long id) {
        return applicationService.getApplicationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/student/{studentId}")
    public List<Application> getApplicationsByStudent(@PathVariable Long studentId) {
        return applicationService.getApplicationsByStudent(studentId);
    }

    @GetMapping("/internship/{internshipId}")
    public List<Application> getApplicationsByInternship(@PathVariable Long internshipId) {
        return applicationService.getApplicationsByInternship(internshipId);
    }

    @PostMapping("/apply")
    public ResponseEntity<?> applyForInternship(
            @RequestParam("studentId") Long studentId,
            @RequestParam("internshipId") Long internshipId,
            @RequestParam("coverLetter") String coverLetter,
            @RequestParam(value = "document", required = false) MultipartFile document) {
        try {
            String documentPath = null;
            String documentName = null;
            
            if (document != null && !document.isEmpty()) {
                // Create upload directory if it doesn't exist
                Path uploadPath = Paths.get(UPLOAD_DIR);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                
                // Generate unique filename
                String originalFilename = document.getOriginalFilename();
                String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
                String uniqueFilename = UUID.randomUUID().toString() + extension;
                
                // Save file
                Path filePath = uploadPath.resolve(uniqueFilename);
                Files.copy(document.getInputStream(), filePath);
                
                documentPath = UPLOAD_DIR + uniqueFilename;
                documentName = originalFilename;
            }
            
            Application application = applicationService.applyForInternshipWithDocument(
                studentId, internshipId, coverLetter, documentPath, documentName);
            return ResponseEntity.ok(application);
        } catch (IOException e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Failed to upload document: " + e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> request) {
        try {
            String status = request.get("status");
            return ResponseEntity.ok(applicationService.updateApplicationStatus(id, status));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        applicationService.deleteApplication(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        return Map.of(
                "total", applicationService.countTotal(),
                "pending", applicationService.countByStatus("PENDING"),
                "accepted", applicationService.countByStatus("ACCEPTED"),
                "rejected", applicationService.countByStatus("REJECTED")
        );
    }

    @GetMapping("/download/{applicationId}")
    public ResponseEntity<?> downloadDocument(@PathVariable Long applicationId) {
        try {
            Application application = applicationService.getApplicationById(applicationId)
                    .orElseThrow(() -> new RuntimeException("Application not found"));
            
            if (application.getDocumentPath() == null || application.getDocumentPath().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "No document attached to this application"));
            }
            
            Path filePath = Paths.get(application.getDocumentPath());
            if (!Files.exists(filePath)) {
                return ResponseEntity.notFound().build();
            }
            
            byte[] content = Files.readAllBytes(filePath);
            return ResponseEntity.ok()
                    .header("Content-Disposition", "attachment; filename=\"" + application.getDocumentName() + "\"")
                    .body(content);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("error", "Error downloading file: " + e.getMessage()));
        }
    }
}
