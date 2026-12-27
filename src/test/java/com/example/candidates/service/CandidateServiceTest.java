
package com.example.candidates.service;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.candidates.entity.Candidate;
import com.example.candidates.repository.CandidateRepository;
import com.example.candidates.exception.CandidateNotFoundException;

@ExtendWith(MockitoExtension.class)
class CandidateServiceTest {

    @Mock
    private CandidateRepository candidateRepository;

    @InjectMocks
    private CandidateService candidateService;

    @Test
    void shouldReturnAllCandidates() {

        // Arrange
        Candidate candidate = new Candidate();
        candidate.setName("Rahul Sharma");
        candidate.setEmail("rahul@gmail.com");

        when(candidateRepository.findAll())
                .thenReturn(List.of(candidate));

        // Act
        List<Candidate> result = candidateService.getAllCandidates();

        // Assert
        assertEquals(1, result.size());
        assertEquals("Rahul Sharma", result.get(0).getName());

        verify(candidateRepository, times(1)).findAll();
    }

    @Test
    void shouldReturnCandidateById() {
        Candidate candidate = new Candidate();
        candidate.setName("Rahul Sharma");
        candidate.setEmail("rahul@gmail.com");

        when(candidateRepository.findById(1L))
                .thenReturn(java.util.Optional.of(candidate));

        Candidate result = candidateService.getCandidateById(1L);

        assertEquals("Rahul Sharma", result.getName());
        assertEquals("rahul@gmail.com", result.getEmail());

        verify(candidateRepository, times(1)).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenCandidateNotFound() {
        when(candidateRepository.findById(99L))
                .thenReturn(java.util.Optional.empty());

        assertThrows(
                CandidateNotFoundException.class,
                () -> candidateService.getCandidateById(99L));
    }

    @Test
void shouldSaveCandidateSuccessfully() {
    Candidate candidate = new Candidate();
    candidate.setName("Amit Kumar");
    candidate.setEmail("amit@gmail.com");

    when(candidateRepository.existsByEmailIgnoreCase("amit@gmail.com"))
            .thenReturn(false);

    when(candidateRepository.save(candidate))
            .thenReturn(candidate);

    Candidate result = candidateService.saveCandidate(candidate);

    assertEquals("Amit Kumar", result.getName());
    assertEquals("amit@gmail.com", result.getEmail());

    verify(candidateRepository, times(1)).save(candidate);
}

@Test
void shouldThrowExceptionWhenEmailAlreadyExists() {
    Candidate candidate = new Candidate();
    candidate.setName("Amit Kumar");
    candidate.setEmail("amit@gmail.com");

    when(candidateRepository.existsByEmailIgnoreCase("amit@gmail.com"))
            .thenReturn(true);

    assertThrows(
            IllegalArgumentException.class,
            () -> candidateService.saveCandidate(candidate)
    );

    verify(candidateRepository, never()).save(candidate);
}

@Test
void shouldUpdateCandidateSuccessfully() {

    // Arrange
    Candidate existingCandidate = new Candidate();
    existingCandidate.setName("Rahul Sharma");
    existingCandidate.setEmail("rahul@gmail.com");
    existingCandidate.setPhone("9876543210");
    existingCandidate.setSkills("Java");
    existingCandidate.setExperience(2);
    existingCandidate.setStatus("Available");

    Candidate updatedCandidate = new Candidate();
    updatedCandidate.setName("Rahul Kumar");
    updatedCandidate.setEmail("rahul.new@gmail.com");
    updatedCandidate.setPhone("9876543211");
    updatedCandidate.setSkills("Java, Spring Boot");
    updatedCandidate.setExperience(3);
    updatedCandidate.setStatus("Selected");

    when(candidateRepository.findById(1L))
            .thenReturn(java.util.Optional.of(existingCandidate));

    when(candidateRepository.existsByEmailIgnoreCase("rahul.new@gmail.com"))
            .thenReturn(false);

    when(candidateRepository.save(existingCandidate))
            .thenReturn(existingCandidate);

    // Act
    Candidate result = candidateService.updateCandidate(1L, updatedCandidate);

    // Assert
    assertEquals("Rahul Kumar", result.getName());
    assertEquals("rahul.new@gmail.com", result.getEmail());
    assertEquals("Java, Spring Boot", result.getSkills());
    assertEquals(3, result.getExperience());
    assertEquals("Selected", result.getStatus());

    verify(candidateRepository, times(1)).save(existingCandidate);
}

@Test
void shouldThrowExceptionWhenUpdatedEmailAlreadyExists() {

    Candidate existingCandidate = new Candidate();
    existingCandidate.setName("Rahul Sharma");
    existingCandidate.setEmail("rahul@gmail.com");

    Candidate updatedCandidate = new Candidate();
    updatedCandidate.setName("Rahul Kumar");
    updatedCandidate.setEmail("amit@gmail.com");

    when(candidateRepository.findById(1L))
            .thenReturn(java.util.Optional.of(existingCandidate));

    when(candidateRepository.existsByEmailIgnoreCase("amit@gmail.com"))
            .thenReturn(true);

    assertThrows(
            IllegalArgumentException.class,
            () -> candidateService.updateCandidate(1L, updatedCandidate)
    );

    verify(candidateRepository, never()).save(any(Candidate.class));
}
@Test
void shouldThrowExceptionWhenUpdatingNonExistingCandidate() {

    Candidate updatedCandidate = new Candidate();
    updatedCandidate.setName("Rahul Kumar");
    updatedCandidate.setEmail("rahul.new@gmail.com");

    when(candidateRepository.findById(99L))
            .thenReturn(java.util.Optional.empty());

    assertThrows(
            CandidateNotFoundException.class,
            () -> candidateService.updateCandidate(99L, updatedCandidate)
    );

    verify(candidateRepository, never()).save(any(Candidate.class));
}

@Test
void shouldDeleteCandidateSuccessfully() {

    Candidate candidate = new Candidate();
    candidate.setName("Rahul Sharma");
    candidate.setEmail("rahul@gmail.com");

    when(candidateRepository.findById(1L))
            .thenReturn(java.util.Optional.of(candidate));

    candidateService.deleteCandidate(1L);

    verify(candidateRepository, times(1)).delete(candidate);
}

@Test
void shouldThrowExceptionWhenDeletingNonExistingCandidate() {

    when(candidateRepository.findById(99L))
            .thenReturn(java.util.Optional.empty());

    assertThrows(
            CandidateNotFoundException.class,
            () -> candidateService.deleteCandidate(99L)
    );

    verify(candidateRepository, never()).delete(any(Candidate.class));
}
@Test
void shouldSearchCandidatesByKeyword() {

    Candidate candidate = new Candidate();
    candidate.setName("Rahul Sharma");
    candidate.setEmail("rahul@gmail.com");

    when(candidateRepository
            .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                    "rahul", "rahul"))
            .thenReturn(List.of(candidate));

    List<Candidate> result = candidateService.searchCandidates("rahul");

    assertEquals(1, result.size());
    assertEquals("Rahul Sharma", result.get(0).getName());

    verify(candidateRepository, times(1))
            .findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                    "rahul", "rahul");
}

@Test
void shouldFilterCandidatesSuccessfully() {

    // Arrange
    Candidate candidate = new Candidate();
    candidate.setName("Rahul Sharma");
    candidate.setEmail("rahul@gmail.com");
    candidate.setSkills("Java, Spring Boot");
    candidate.setExperience(3);
    candidate.setStatus("Available");

    when(candidateRepository.filterCandidates(
            "Java", 2, "Available"))
            .thenReturn(List.of(candidate));

    // Act
    List<Candidate> result = candidateService.filterCandidates(
            "Java", 2, "Available");

    // Assert
    assertEquals(1, result.size());
    assertEquals("Rahul Sharma", result.get(0).getName());
    assertEquals(3, result.get(0).getExperience());

    verify(candidateRepository, times(1))
            .filterCandidates("Java", 2, "Available");
}


}
