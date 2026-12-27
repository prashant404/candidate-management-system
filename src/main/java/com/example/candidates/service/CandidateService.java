
package com.example.candidates.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.candidates.entity.Candidate;
import com.example.candidates.exception.CandidateNotFoundException;
import com.example.candidates.repository.CandidateRepository;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    // Constructor Injection
    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    // Create Candidate
    public Candidate saveCandidate(Candidate candidate) {

        if (candidateRepository.existsByEmailIgnoreCase(candidate.getEmail())) {
            throw new IllegalArgumentException(
                    "Candidate with this email already exists");
        }

        return candidateRepository.save(candidate);
    }

    // Get All Candidates
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    // Get Candidate By ID
    public Candidate getCandidateById(Long id) {

        return candidateRepository.findById(id)
                .orElseThrow(() -> new CandidateNotFoundException(
                        "Candidate not found with ID: " + id));
    }

    // Update Candidate
    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {

        Candidate existingCandidate = getCandidateById(id);

        // Check whether email belongs to another candidate
        boolean emailChanged = !existingCandidate.getEmail()
                .equalsIgnoreCase(updatedCandidate.getEmail());

        if (emailChanged &&
                candidateRepository.existsByEmailIgnoreCase(updatedCandidate.getEmail())) {

            throw new IllegalArgumentException(
                    "Candidate with this email already exists");
        }

        existingCandidate.setName(updatedCandidate.getName());
        existingCandidate.setEmail(updatedCandidate.getEmail());
        existingCandidate.setPhone(updatedCandidate.getPhone());
        existingCandidate.setSkills(updatedCandidate.getSkills());
        existingCandidate.setExperience(updatedCandidate.getExperience());
        existingCandidate.setStatus(updatedCandidate.getStatus());

        return candidateRepository.save(existingCandidate);
    }

    // Delete Candidate
    public void deleteCandidate(Long id) {

        Candidate candidate = getCandidateById(id);

        candidateRepository.delete(candidate);
    }

    // Search Candidates
    public List<Candidate> searchCandidates(String keyword) {

        return candidateRepository
                .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        keyword, keyword);
    }

    // Filter Candidates
    public List<Candidate> filterCandidates(
            String skill,
            Integer minExperience,
            String status) {

        return candidateRepository.filterCandidates(
                skill,
                minExperience,
                status);
    }
}
