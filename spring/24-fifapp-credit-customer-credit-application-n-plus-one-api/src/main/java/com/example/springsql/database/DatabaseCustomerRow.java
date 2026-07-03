package com.example.springsql.database;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatabaseCustomerRow {
    private Long id;
    private String fullName;
    private String phoneNumber;
    private String email;

    
}
