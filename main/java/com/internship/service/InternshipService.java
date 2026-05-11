package com.internship.service;

import com.internship.model.Internship;
import com.internship.repository.InternshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class InternshipService {

    @Autowired
    private InternshipRepository internshipRepository;

    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }

    public List<Internship> getOpenInternships() {
        return internshipRepository.findByStatus("OPEN");
    }

    public Optional<Internship> getInternshipById(Long id) {
        return internshipRepository.findById(id);
    }

    public Internship createInternship(Internship internship) {
        return internshipRepository.save(internship);
    }

    public Internship updateInternship(Long id, Internship internshipDetails) {
        Internship internship = internshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Internship not found with id: " + id));

        internship.setTitle(internshipDetails.getTitle());
        internship.setCompany(internshipDetails.getCompany());
        internship.setLocation(internshipDetails.getLocation());
        internship.setDescription(internshipDetails.getDescription());
        internship.setRequirements(internshipDetails.getRequirements());
        internship.setCategory(internshipDetails.getCategory());
        internship.setDuration(internshipDetails.getDuration());
        internship.setPaid(internshipDetails.isPaid());
        internship.setStipend(internshipDetails.getStipend());
        internship.setDeadline(internshipDetails.getDeadline());
        internship.setStatus(internshipDetails.getStatus());

        return internshipRepository.save(internship);
    }

    public void deleteInternship(Long id) {
        internshipRepository.deleteById(id);
    }

    public List<Internship> searchInternships(String keyword, String category, String location, Boolean paid) {
        return internshipRepository.searchInternships(keyword, category, location, paid);
    }

    public long countOpen() {
        return internshipRepository.countByStatus("OPEN");
    }

    public long countTotal() {
        return internshipRepository.count();
    }
}
