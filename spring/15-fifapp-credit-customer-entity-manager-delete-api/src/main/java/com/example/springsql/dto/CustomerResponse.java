package com.example.springsql.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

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
public class CustomerResponse {
    private Long id;

    @JsonProperty("full_name")
    private String fullName;

    @JsonProperty("identity_number")
    private String identityNumber;

    @JsonProperty("phone_number")
    private String phoneNumber;
}
