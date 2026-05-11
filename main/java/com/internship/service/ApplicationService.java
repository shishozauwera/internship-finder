package com.internship.service;

import com.internship.model.Application;
import com.internship.model.Internship;
import com.internship.model.Student;
import com.internship.repository.ApplicationRepository;
import com.internship.repository.InternshipRepository;
import com.internship.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private InternshipRepository internshipRepository;

    @Autowired
    private EmailService emailService;

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }

    public List<Application> getApplicationsByStudent(Long studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    public List<Application> getApplicationsByInternship(Long internshipId) {
        return applicationRepository.findByInternshipId(internshipId);
    }

    public Application applyForInternship(Long studentId, Long internshipId, String coverLetter) {
        return applyForInternshipWithDocument(studentId, internshipId, coverLetter, null, null);
    }

    public Application applyForInternshipWithDocument(Long studentId, Long internshipId, String coverLetter, String documentPath, String documentName) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        Internship internship = internshipRepository.findById(internshipId)
                .orElseThrow(() -> new RuntimeException("Internship not found with id: " + internshipId));

        if (applicationRepository.existsByStudentIdAndInternshipId(studentId, internshipId)) {
            throw new RuntimeException("You have already applied for this internship");
        }

        Application application = new Application();
        application.setStudent(student);
        application.setInternship(internship);
        application.setCoverLetter(coverLetter);
        application.setDocumentPath(documentPath);
        application.setDocumentName(documentName);

        Application savedApplication = applicationRepository.save(application);
        
        // Send notification to company about new application
        try {
            String studentName = student.getFirstName() + " " + student.getLastName();
            String internshipTitle = internship.getTitle();
            String companyName = internship.getCompany();
            
            // For demo purposes, send to a generic company email
            // In production, you'd have company contact emails stored
            String companyEmail = "company@" + companyName.toLowerCase().replace(" ", "") + ".com";
            
            emailService.sendNewApplicationNotification(companyEmail, companyName, internshipTitle, studentName);
        } catch (Exception e) {
            // Log error but don't fail the application submission
            System.err.println("Failed to send company notification: " + e.getMessage());
        }
        
        return savedApplication;
    }

    public Application updateApplicationStatus(Long id, String status) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found with id: " + id));
        
        String oldStatus = application.getStatus();
        application.setStatus(status);
        Application savedApplication = applicationRepository.save(application);
        
        // Send email notification if status changed
        if (!oldStatus.equals(status)) {
            try {
                String studentName = application.getStudent().getFirstName() + " " + application.getStudent().getLastName();
                String internshipTitle = application.getInternship().getTitle();
                String companyName = application.getInternship().getCompany();
                String studentEmail = application.getStudent().getEmail();
                
                emailService.sendApplicationStatusUpdate(studentEmail, studentName, internshipTitle, status, companyName);
            } catch (Exception e) {
                // Log error but don't fail the status update
                System.err.println("Failed to send email notification: " + e.getMessage());
            }
        }
        
        return savedApplication;
    }

    public void deleteApplication(Long id) {
        applicationRepository.deleteById(id);
    }

    public long countByStatus(String status) {
        return applicationRepository.countByStatus(status);
    }

    public long countTotal() {
        return applicationRepository.count();
    }
}
