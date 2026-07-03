package com.example.springsql.database;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatabaseStatus {
    private boolean connected;
    private String databaseName;
    private String status;
}
