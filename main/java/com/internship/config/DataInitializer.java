package com.internship.config;

import com.internship.model.*;
import com.internship.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private InternshipRepository internshipRepository;
    @Autowired private StudentRepository studentRepository;
    @Autowired private CompanyRepository companyRepository;
    @Autowired private ApplicationRepository applicationRepository;
    @Autowired private UserRepository userRepository;

    @Override
    public void run(String... args) {
        // Create admin user (only if not exists)
        if (!userRepository.existsByEmail("admin@internships.rw")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setEmail("admin@internships.rw");
            admin.setPassword("admin123");
            admin.setFirstName("System");
            admin.setLastName("Administrator");
            admin.setRole("ADMIN");
            admin.setActive(true);
            userRepository.save(admin);
        }
        
        // Create sample companies (only if not exists)
        if (!companyRepository.existsByEmail("hr@techrwanda.rw")) {
            Company c1 = new Company();
            c1.setName("TechRwanda Ltd");
            c1.setEmail("hr@techrwanda.rw");
            c1.setIndustry("Technology");
            c1.setLocation("Kigali, Rwanda");
            c1.setWebsite("www.techrwanda.rw");
            c1.setDescription("Leading tech company in East Africa");
            c1.setSize("MEDIUM");
            companyRepository.save(c1);
        }

        if (!companyRepository.existsByEmail("careers@afrifinance.com")) {
            Company c2 = new Company();
            c2.setName("AfriFinance Group");
            c2.setEmail("careers@afrifinance.com");
            c2.setIndustry("Finance");
            c2.setLocation("Kigali, Rwanda");
            c2.setWebsite("www.afrifinance.com");
            c2.setDescription("Pan-African financial services group");
            c2.setSize("LARGE");
            companyRepository.save(c2);
        }

        if (!companyRepository.existsByEmail("jobs@greenenergy.africa")) {
            Company c3 = new Company();
            c3.setName("GreenEnergy Africa");
            c3.setEmail("jobs@greenenergy.africa");
            c3.setIndustry("Energy");
            c3.setLocation("Kigali, Rwanda");
            c3.setWebsite("www.greenenergy.africa");
            c3.setDescription("Renewable energy solutions for Africa");
            c3.setSize("SMALL");
            companyRepository.save(c3);
        }

        if (!companyRepository.existsByEmail("intern@healthtech.rw")) {
            Company c4 = new Company();
            c4.setName("HealthTech Rwanda");
            c4.setEmail("intern@healthtech.rw");
            c4.setIndustry("Healthcare");
            c4.setLocation("Kigali, Rwanda");
            c4.setDescription("Digital health solutions provider");
            c4.setSize("STARTUP");
            companyRepository.save(c4);
        }

        // Create sample internships
        Internship i1 = new Internship();
        i1.setTitle("Software Developer Intern");
        i1.setCompany("TechRwanda Ltd");
        i1.setLocation("Kigali, Rwanda");
        i1.setDescription("Join our engineering team to build scalable web applications. You will work on real projects using modern technologies like React, Spring Boot, and cloud platforms.");
        i1.setRequirements("Computer Science student, Java/Python knowledge, teamwork skills");
        i1.setCategory("Technology");
        i1.setDuration("3 months");
        i1.setPaid(true);
        i1.setStipend(150000.0);
        i1.setDeadline(LocalDate.now().plusDays(30));
        i1.setStatus("OPEN");
        internshipRepository.save(i1);

        Internship i2 = new Internship();
        i2.setTitle("Data Analysis Intern");
        i2.setCompany("AfriFinance Group");
        i2.setLocation("Kigali, Rwanda");
        i2.setDescription("Analyze financial data to support business decision making. Work with large datasets and create meaningful reports for management.");
        i2.setRequirements("Statistics or Finance major, Excel, basic Python or R");
        i2.setCategory("Finance");
        i2.setDuration("6 months");
        i2.setPaid(true);
        i2.setStipend(200000.0);
        i2.setDeadline(LocalDate.now().plusDays(45));
        i2.setStatus("OPEN");
        internshipRepository.save(i2);

        Internship i3 = new Internship();
        i3.setTitle("Renewable Energy Engineering Intern");
        i3.setCompany("GreenEnergy Africa");
        i3.setLocation("Kigali, Rwanda");
        i3.setDescription("Assist in the design and implementation of solar energy systems across Rwanda. Field work and site visits included.");
        i3.setRequirements("Electrical or Mechanical Engineering student, AutoCAD is a plus");
        i3.setCategory("Engineering");
        i3.setDuration("4 months");
        i3.setPaid(false);
        i3.setDeadline(LocalDate.now().plusDays(20));
        i3.setStatus("OPEN");
        internshipRepository.save(i3);

        Internship i4 = new Internship();
        i4.setTitle("Digital Marketing Intern");
        i4.setCompany("TechRwanda Ltd");
        i4.setLocation("Kigali, Rwanda (Remote)");
        i4.setDescription("Help us grow our online presence through social media, content creation, and digital campaigns targeting East African markets.");
        i4.setRequirements("Marketing student, social media savvy, creative writing skills");
        i4.setCategory("Marketing");
        i4.setDuration("3 months");
        i4.setPaid(true);
        i4.setStipend(100000.0);
        i4.setDeadline(LocalDate.now().plusDays(15));
        i4.setStatus("OPEN");
        internshipRepository.save(i4);

        Internship i5 = new Internship();
        i5.setTitle("Healthcare IT Intern");
        i5.setCompany("HealthTech Rwanda");
        i5.setLocation("Kigali, Rwanda");
        i5.setDescription("Work at the intersection of healthcare and technology. Help develop and support digital health management systems used by clinics.");
        i5.setRequirements("IT or Health Informatics student, interest in healthcare");
        i5.setCategory("Healthcare");
        i5.setDuration("3 months");
        i5.setPaid(true);
        i5.setStipend(120000.0);
        i5.setDeadline(LocalDate.now().plusDays(25));
        i5.setStatus("OPEN");
        internshipRepository.save(i5);

        Internship i6 = new Internship();
        i6.setTitle("Finance & Accounting Intern");
        i6.setCompany("AfriFinance Group");
        i6.setLocation("Kigali, Rwanda");
        i6.setDescription("Support the finance team with bookkeeping, financial statements, and client account management.");
        i6.setRequirements("Accounting or Finance major, attention to detail, Excel proficiency");
        i6.setCategory("Finance");
        i6.setDuration("6 months");
        i6.setPaid(true);
        i6.setStipend(180000.0);
        i6.setDeadline(LocalDate.now().plusDays(10));
        i6.setStatus("OPEN");
        internshipRepository.save(i6);

        // Create sample students (only if not exists)
        Student s1;
        if (!studentRepository.existsByEmail("amina.uwimana@ur.ac.rw")) {
            s1 = new Student();
            s1.setFirstName("Amina");
            s1.setLastName("Uwimana");
            s1.setEmail("amina.uwimana@ur.ac.rw");
            s1.setPhone("+250 788 123 456");
            s1.setUniversity("University of Rwanda");
            s1.setMajor("Computer Science");
            s1.setYearOfStudy("3rd Year");
            s1.setSkills("Java, Python, React, MySQL");
            s1.setBio("Passionate about building tech solutions for African problems");
            studentRepository.save(s1);
        } else {
            s1 = studentRepository.findByEmail("amina.uwimana@ur.ac.rw").get(0);
        }

        Student s2;
        if (!studentRepository.existsByEmail("jeanpaul@rca.ac.rw")) {
            s2 = new Student();
            s2.setFirstName("Jean Paul");
            s2.setLastName("Nkurunziza");
            s2.setEmail("jeanpaul@rca.ac.rw");
            s2.setPhone("+250 722 654 321");
            s2.setUniversity("Rwanda Coding Academy");
            s2.setMajor("Software Engineering");
            s2.setYearOfStudy("2nd Year");
            s2.setSkills("JavaScript, Node.js, MongoDB, Git");
            s2.setBio("Full-stack developer in training, love building web apps");
            studentRepository.save(s2);
        } else {
            s2 = studentRepository.findByEmail("jeanpaul@rca.ac.rw").get(0);
        }

        Student s3;
        if (!studentRepository.existsByEmail("grace.m@auca.ac.rw")) {
            s3 = new Student();
            s3.setFirstName("Grace");
            s3.setLastName("Mukamana");
            s3.setEmail("grace.m@auca.ac.rw");
            s3.setPhone("+250 733 987 654");
            s3.setUniversity("Adventist University of Central Africa");
            s3.setMajor("Business Administration");
            s3.setYearOfStudy("4th Year");
            s3.setSkills("Excel, Financial Analysis, Communication, Marketing");
            s3.setBio("Finance enthusiast with strong analytical and leadership skills");
            studentRepository.save(s3);
        } else {
            s3 = studentRepository.findByEmail("grace.m@auca.ac.rw").get(0);
        }

        // Create sample applications
        Application app1 = new Application();
        app1.setStudent(s1);
        app1.setInternship(i1);
        app1.setCoverLetter("I am very excited to apply for the Software Developer Intern position at TechRwanda. My background in Java and React aligns perfectly with your requirements.");
        app1.setStatus("PENDING");
        applicationRepository.save(app1);

        Application app2 = new Application();
        app2.setStudent(s2);
        app2.setInternship(i1);
        app2.setCoverLetter("As a software engineering student with hands-on experience in Node.js and React, I believe I would be a great fit for your team.");
        app2.setStatus("REVIEWED");
        applicationRepository.save(app2);

        Application app3 = new Application();
        app3.setStudent(s3);
        app3.setInternship(i2);
        app3.setCoverLetter("My background in Business Administration combined with my Excel and financial analysis skills make me an ideal candidate for this data analysis role.");
        app3.setStatus("ACCEPTED");
        applicationRepository.save(app3);

        System.out.println("========================================");
        System.out.println("  Smart Internship Finder - STARTED!");
        System.out.println("  http://localhost:8080");
        System.out.println("  H2 Console: http://localhost:8080/h2-console");
        System.out.println("  API: http://localhost:8080/api/internships");
        System.out.println("========================================");
    }
}
