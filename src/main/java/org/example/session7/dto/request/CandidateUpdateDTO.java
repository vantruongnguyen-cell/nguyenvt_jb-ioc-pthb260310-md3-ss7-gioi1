package org.example.session7.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CandidateUpdateDTO {

    @NotBlank(message = "Address cannot be empty")
    private String address;

    @Size(min = 10, max = 200,
            message = "size must be between 10 and 200")
    private String bio;
}