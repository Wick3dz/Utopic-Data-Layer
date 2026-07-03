package com.example.springsql.controller;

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
