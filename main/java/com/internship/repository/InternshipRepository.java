package com.internship.repository;

import com.internship.model.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface InternshipRepository extends JpaRepository<Internship, Long> {

    List<Internship> findByStatus(String status);

    List<Internship> findByCategory(String category);

    List<Internship> findByLocation(String location);

    List<Internship> findByPaid(boolean paid);

    @Query("SELECT i FROM Internship i WHERE " +
           "(:keyword IS NULL OR LOWER(i.title) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(i.company) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(i.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (:category IS NULL OR i.category = :category) " +
           "AND (:location IS NULL OR LOWER(i.location) LIKE LOWER(CONCAT('%', :location, '%'))) " +
           "AND (:paid IS NULL OR i.paid = :paid) " +
           "AND i.status = 'OPEN'")
    List<Internship> searchInternships(
            @Param("keyword") String keyword,
            @Param("category") String category,
            @Param("location") String location,
            @Param("paid") Boolean paid
    );

    long countByStatus(String status);
}
