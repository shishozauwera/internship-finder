package com.internship.service;

import com.internship.model.Company;
import com.internship.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository companyRepository;

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Optional<Company> getCompanyById(Long id) {
        return companyRepository.findById(id);
    }

    public Company registerCompany(Company company) {
        if (companyRepository.existsByEmail(company.getEmail())) {
            throw new RuntimeException("Email already registered: " + company.getEmail());
        }
        return companyRepository.save(company);
    }

    public Company updateCompany(Long id, Company companyDetails) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Company not found with id: " + id));

        company.setName(companyDetails.getName());
        company.setIndustry(companyDetails.getIndustry());
        company.setLocation(companyDetails.getLocation());
        company.setWebsite(companyDetails.getWebsite());
        company.setDescription(companyDetails.getDescription());
        company.setSize(companyDetails.getSize());

        return companyRepository.save(company);
    }

    public void deleteCompany(Long id) {
        companyRepository.deleteById(id);
    }

    public long countCompanies() {
        return companyRepository.count();
    }
}
