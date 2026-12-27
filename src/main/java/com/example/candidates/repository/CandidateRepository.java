package com.example.candidates.repository;

import java.util.List;

import com.example.candidates.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    List<Candidate> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String name, String email);

    @Query("SELECT c FROM Candidate c WHERE " +
            "(:skill IS NULL OR LOWER(c.skills) LIKE LOWER(CONCAT('%', :skill, '%'))) AND " +
            "(:minExperience IS NULL OR c.experience >= :minExperience) AND " +
            "(:status IS NULL OR LOWER(c.status) = LOWER(:status))")
    List<Candidate> filterCandidates(
            @Param("skill") String skill,
            @Param("minExperience") Integer minExperience,
            @Param("status") String status);

    boolean existsByEmailIgnoreCase(String email);
}