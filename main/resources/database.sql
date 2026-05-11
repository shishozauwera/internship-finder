-- =============================================
-- SMART INTERNSHIPS FINDER - DATABASE SCHEMA
-- =============================================

-- DROP TABLES (for clean re-creation)
DROP TABLE IF EXISTS applications;
DROP TABLE IF EXISTS internships;
DROP TABLE IF EXISTS students;
DROP TABLE IF EXISTS companies;
DROP TABLE IF EXISTS users;

-- =============================================
-- USERS TABLE
-- =============================================
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) UNIQUE NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    role VARCHAR(50) DEFAULT 'STUDENT',
    registration_date DATE DEFAULT CURRENT_DATE,
    active BOOLEAN DEFAULT TRUE
);

-- =============================================
-- STUDENTS TABLE
-- =============================================
CREATE TABLE students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(50),
    university VARCHAR(255),
    major VARCHAR(255),
    year_of_study VARCHAR(50),
    skills TEXT,
    bio TEXT,
    username VARCHAR(255)
);

-- =============================================
-- COMPANIES TABLE
-- =============================================
CREATE TABLE companies (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    industry VARCHAR(255),
    location VARCHAR(255),
    website VARCHAR(255),
    description TEXT,
    size VARCHAR(50),
    registered_date DATE DEFAULT CURRENT_DATE
);

-- =============================================
-- INTERNSHIPS TABLE
-- =============================================
CREATE TABLE internships (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    company VARCHAR(255) NOT NULL,
    location VARCHAR(255),
    description TEXT,
    requirements TEXT,
    category VARCHAR(255),
    duration VARCHAR(100),
    paid BOOLEAN DEFAULT FALSE,
    stipend DECIMAL(10,2),
    deadline DATE,
    posted_date DATE DEFAULT CURRENT_DATE,
    status VARCHAR(50) DEFAULT 'OPEN'
);

-- =============================================
-- APPLICATIONS TABLE
-- =============================================
CREATE TABLE applications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    internship_id BIGINT NOT NULL,
    cover_letter TEXT,
    document_name VARCHAR(255),
    document_path VARCHAR(500),
    status VARCHAR(50) DEFAULT 'PENDING',
    applied_date DATE DEFAULT CURRENT_DATE,
    updated_date DATE DEFAULT CURRENT_DATE,
    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (internship_id) REFERENCES internships(id)
);

-- =============================================
-- SAMPLE DATA INSERTIONS
-- =============================================

-- ADMIN USER
INSERT INTO users (username, email, password, first_name, last_name, role) 
VALUES ('admin', 'admin@internships.rw', 'admin123', 'System', 'Administrator', 'ADMIN');

-- SAMPLE COMPANIES
INSERT INTO companies (name, email, industry, location, website, description, size) VALUES
('TechRwanda Ltd', 'hr@techrwanda.rw', 'Technology', 'Kigali, Rwanda', 'www.techrwanda.rw', 'Leading tech company in East Africa specializing in software development and digital solutions.', 'MEDIUM'),
('AfriFinance Group', 'careers@afrifinance.com', 'Finance', 'Kigali, Rwanda', 'www.afrifinance.com', 'Pan-African financial services group providing banking and investment solutions.', 'LARGE'),
('GreenEnergy Africa', 'jobs@greenenergy.africa', 'Energy', 'Kigali, Rwanda', 'www.greenenergy.africa', 'Renewable energy solutions for Africa, focusing on solar and wind power projects.', 'SMALL'),
('HealthTech Rwanda', 'intern@healthtech.rw', 'Healthcare', 'Kigali, Rwanda', 'www.healthtech.rw', 'Digital health solutions provider developing systems for clinics and hospitals.', 'STARTUP');

-- SAMPLE INTERNSHIPS
INSERT INTO internships (title, company, location, description, requirements, category, duration, paid, stipend, deadline, status) VALUES
('Software Developer Intern', 'TechRwanda Ltd', 'Kigali, Rwanda', 'Join our engineering team to build scalable web applications. You will work on real projects using modern technologies like React, Spring Boot, and cloud platforms.', 'Computer Science student, Java/Python knowledge, teamwork skills', 'Technology', '3 months', TRUE, 150000.00, '2024-06-07', 'OPEN'),
('Data Analysis Intern', 'AfriFinance Group', 'Kigali, Rwanda', 'Analyze financial data to support business decision making. Work with large datasets and create meaningful reports for management.', 'Statistics or Finance major, Excel, basic Python or R', 'Finance', '6 months', TRUE, 200000.00, '2024-06-22', 'OPEN'),
('Renewable Energy Engineering Intern', 'GreenEnergy Africa', 'Kigali, Rwanda', 'Assist in the design and implementation of solar energy systems across Rwanda. Field work and site visits included.', 'Electrical or Mechanical Engineering student, AutoCAD is a plus', 'Engineering', '4 months', FALSE, NULL, '2024-05-28', 'OPEN'),
('Digital Marketing Intern', 'TechRwanda Ltd', 'Kigali, Rwanda (Remote)', 'Help us grow our online presence through social media, content creation, and digital campaigns targeting East African markets.', 'Marketing student, social media savvy, creative writing skills', 'Marketing', '3 months', TRUE, 100000.00, '2024-05-23', 'OPEN'),
('Healthcare IT Intern', 'HealthTech Rwanda', 'Kigali, Rwanda', 'Work at the intersection of healthcare and technology. Help develop and support digital health management systems used by clinics.', 'IT or Health Informatics student, interest in healthcare', 'Healthcare', '3 months', TRUE, 120000.00, '2024-06-02', 'OPEN'),
('Finance & Accounting Intern', 'AfriFinance Group', 'Kigali, Rwanda', 'Support the finance team with bookkeeping, financial statements, and client account management.', 'Accounting or Finance major, attention to detail, Excel proficiency', 'Finance', '6 months', TRUE, 180000.00, '2024-05-18', 'OPEN');

-- SAMPLE STUDENTS
INSERT INTO students (first_name, last_name, email, phone, university, major, year_of_study, skills, bio, username) VALUES
('Amina', 'Uwimana', 'amina.uwimana@ur.ac.rw', '+250 788 123 456', 'University of Rwanda', 'Computer Science', '3rd Year', 'Java, Python, React, MySQL', 'Passionate about building tech solutions for African problems', 'amina.uwimana'),
('Jean Paul', 'Nkurunziza', 'jeanpaul@rca.ac.rw', '+250 722 654 321', 'Rwanda Coding Academy', 'Software Engineering', '2nd Year', 'JavaScript, Node.js, MongoDB, Git', 'Full-stack developer in training, love building web apps', 'jeanpaul.nkurunziza'),
('Grace', 'Mukamana', 'grace.m@auca.ac.rw', '+250 733 987 654', 'Adventist University of Central Africa', 'Business Administration', '4th Year', 'Excel, Financial Analysis, Communication, Marketing', 'Finance enthusiast with strong analytical and leadership skills', 'grace.mukamana');

-- SAMPLE APPLICATIONS
INSERT INTO applications (student_id, internship_id, cover_letter, status, applied_date) VALUES
(1, 1, 'I am very excited to apply for the Software Developer Intern position at TechRwanda. My background in Java and React aligns perfectly with your requirements. I have been working on several personal projects that demonstrate my skills in web development and I am eager to contribute to your team.', 'PENDING', '2024-05-08'),
(2, 1, 'As a software engineering student with hands-on experience in Node.js and React, I believe I would be a great fit for your team. I have completed several full-stack projects and am passionate about building scalable applications that solve real-world problems.', 'REVIEWED', '2024-05-07'),
(3, 2, 'My background in Business Administration combined with my Excel and financial analysis skills make me an ideal candidate for this data analysis role. I have experience working with financial data and creating reports that drive business decisions.', 'ACCEPTED', '2024-05-06');

-- =============================================
-- USEFUL QUERIES FOR TESTING
-- =============================================

-- View all users
-- SELECT * FROM users;

-- View all internships
-- SELECT * FROM internships;

-- View applications with student and internship details
-- SELECT a.id, s.first_name, s.last_name, i.title, a.status, a.applied_date 
-- FROM applications a 
-- JOIN students s ON a.student_id = s.id 
-- JOIN internships i ON a.internship_id = i.id;

-- View applications by status
-- SELECT status, COUNT(*) as count FROM applications GROUP BY status;

-- View internships by company
-- SELECT company, COUNT(*) as internship_count FROM internships GROUP BY company;

-- =============================================
-- END OF DATABASE SCHEMA
-- =============================================
