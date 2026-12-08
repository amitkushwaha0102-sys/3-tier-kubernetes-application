package com.dgca.pariksha;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    private final CandidateRepository candidateRepository;

    public CandidateController(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    @PostMapping
    public Map<String, Object> registerCandidate(
            @RequestBody CandidateRequest request) {

        Candidate candidate = new Candidate(
                request.name(),
                request.email(),
                request.computerNumber()
        );

        Candidate savedCandidate = candidateRepository.save(candidate);

        return Map.of(
                "status", "success",
                "message", "Candidate registered successfully!",
                "id", savedCandidate.getId(),
                "candidateName", savedCandidate.getName(),
                "email", savedCandidate.getEmail(),
                "computerNumber", savedCandidate.getComputerNumber()
        );
    }
}
