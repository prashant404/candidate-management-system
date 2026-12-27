
package com.example.candidates.controller;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.candidates.entity.Candidate;
import com.example.candidates.service.CandidateService;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(CandidateController.class)
class CandidateControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CandidateService candidateService;

    @Test
    void shouldReturnAllCandidates() throws Exception {

        // Arrange
        Candidate candidate = new Candidate();
        candidate.setName("Rahul Sharma");
        candidate.setEmail("rahul@gmail.com");

        when(candidateService.getAllCandidates())
                .thenReturn(List.of(candidate));

        // Act and Assert
        mockMvc.perform(get("/api/candidates"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Rahul Sharma"))
                .andExpect(jsonPath("$[0].email").value("rahul@gmail.com"));
    }
}
