package com.example.springsql.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerResponse {
    private Long id;

    // @JsonProperty("full_name")
    private String fullName;

    // @JsonProperty("phone_number")
    private String phoneNumber;

    private String email;
}
