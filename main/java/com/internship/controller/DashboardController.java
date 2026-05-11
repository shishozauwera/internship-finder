package com.internship.controller;

import com.internship.service.ApplicationService;
import com.internship.service.CompanyService;
import com.internship.service.InternshipService;
import com.internship.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private InternshipService internshipService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private CompanyService companyService;

    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/stats")
    public Map<String, Long> getDashboardStats() {
        return Map.of(
                "totalInternships", internshipService.countTotal(),
                "openInternships", internshipService.countOpen(),
                "totalStudents", studentService.countStudents(),
                "totalCompanies", companyService.countCompanies(),
                "totalApplications", applicationService.countTotal(),
                "pendingApplications", applicationService.countByStatus("PENDING"),
                "acceptedApplications", applicationService.countByStatus("ACCEPTED")
        );
    }
}
