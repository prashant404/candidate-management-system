package com.example.candidates.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.example.candidates.entity.Candidate;
import com.example.candidates.service.CandidateService;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateService candidateService;

    // Constructor Injection
    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    // Create Candidate
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Candidate createCandidate(
            @Valid @RequestBody Candidate candidate) {

        return candidateService.saveCandidate(candidate);
    }

    // Get All Candidates
    @GetMapping
    public List<Candidate> getAllCandidates() {

        return candidateService.getAllCandidates();
    }

    // Get Candidate By ID
    @GetMapping("/{id}")
    public Candidate getCandidateById(@PathVariable Long id) {

        return candidateService.getCandidateById(id);
    }

    // Update Candidate
    @PutMapping("/{id}")
    public Candidate updateCandidate(
            @PathVariable Long id,
            @Valid @RequestBody Candidate candidate) {

        return candidateService.updateCandidate(id, candidate);
    }

    // Delete Candidate
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCandidate(@PathVariable Long id) {

        candidateService.deleteCandidate(id);
    }

    @GetMapping("/search")
    public List<Candidate> searchCandidates(
            @RequestParam String keyword) {

        return candidateService.searchCandidates(keyword);
    }

    @GetMapping("/filter")
    public List<Candidate> filterCandidates(
            @RequestParam(required = false) String skill,
            @RequestParam(required = false) Integer minExperience,
            @RequestParam(required = false) String status) {

        return candidateService.filterCandidates(
                skill,
                minExperience,
                status);
    }
}