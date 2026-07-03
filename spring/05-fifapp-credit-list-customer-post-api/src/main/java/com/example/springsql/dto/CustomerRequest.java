package com.example.springsql.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequest {
    @NotBlank(message = "Full name is required")
    private String fullName;

    @NotBlank(message = "Identity number is required")
    @Size(min = 16, max = 16, message = "Identity number must be 16 characters")
    private String identityNumber;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;
}
