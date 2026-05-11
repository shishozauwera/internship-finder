package com.internship.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendApplicationStatusUpdate(String toEmail, String studentName, 
                                          String internshipTitle, String status, String companyName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Application Status Update - " + internshipTitle);
        
        String emailText = String.format(
            "Dear %s,\n\n" +
            "Your application for the %s position at %s has been updated.\n\n" +
            "Status: %s\n\n" +
            "You can log in to your account to view more details.\n\n" +
            "Best regards,\n" +
            "The %s Team\n\n" +
            "Smart Internships Finder",
            studentName, internshipTitle, companyName, status, companyName
        );
        
        message.setText(emailText);
        mailSender.send(message);
    }

    public void sendNewApplicationNotification(String toEmail, String companyName, 
                                            String internshipTitle, String studentName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("New Application Received - " + internshipTitle);
        
        String emailText = String.format(
            "Dear Hiring Team,\n\n" +
            "You have received a new application for the %s position.\n\n" +
            "Applicant: %s\n\n" +
            "Please log in to your dashboard to review the application.\n\n" +
            "Best regards,\n" +
            "Smart Internships Finder",
            internshipTitle, studentName
        );
        
        message.setText(emailText);
        mailSender.send(message);
    }

    public void sendWelcomeEmail(String toEmail, String name, String role) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Welcome to Smart Internships Finder!");
        
        String emailText = String.format(
            "Dear %s,\n\n" +
            "Welcome to Smart Internships Finder!\n\n" +
            "Your account has been successfully created as a %s.\n\n" +
            "You can now:\n" +
            "- Browse available internships\n" +
            "- Apply for positions that interest you\n" +
            "- Track your application status\n\n" +
            "Log in to get started: http://localhost:8080\n\n" +
            "Best regards,\n" +
            "Smart Internships Finder Team",
            name, role
        );
        
        message.setText(emailText);
        mailSender.send(message);
    }
}
