package com.pluralsight.demo.internship.repository;

import com.pluralsight.demo.internship.model.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternshipRepository extends JpaRepository<Internship, Long> {
    // a yes/no question for the database: is there already a row with this title and company?
    boolean existsByTitleAndCompany(String title, String company);

    // a search: the company name contains the text, any case, published only
    List<Internship> findByCompanyContainingIgnoreCaseAndPublishedTrue(String company);
}
