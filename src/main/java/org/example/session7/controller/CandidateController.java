package org.example.session7.controller;

import jakarta.validation.Valid;
import org.example.session7.dto.request.CandidateCreateDTO;
import org.example.session7.dto.request.CandidateUpdateDTO;
import org.example.session7.dto.response.ApiResponse;
import org.example.session7.entity.Candidate;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/candidates")
public class CandidateController {

    private final List<Candidate> candidates = new ArrayList<>();
    private int currentId = 1;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Candidate> create(
            @Valid @RequestBody CandidateCreateDTO dto) {

        Candidate candidate = new Candidate();

        candidate.setId(currentId++);
        candidate.setFullName(dto.getFullName());
        candidate.setEmail(dto.getEmail());
        candidate.setAge(dto.getAge());
        candidate.setYearsOfExperience(dto.getYearsOfExperience());

        candidates.add(candidate);

        return new ApiResponse<>(
                HttpStatus.CREATED.toString(),
                "Tạo ứng viên thành công",
                candidate
        );
    }

    @PutMapping("/update/{id}")
    public ApiResponse<Candidate> updateCandidate(
            @PathVariable Integer id,
            @Valid @ModelAttribute CandidateUpdateDTO dto) {

        Candidate candidate = candidates.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Candidate not found"));

        candidate.setAddress(dto.getAddress());
        candidate.setBio(dto.getBio());

        return new ApiResponse<>(
                HttpStatus.OK.toString(),
                "Cập nhật ứng viên thành công",
                candidate
        );
    }
}