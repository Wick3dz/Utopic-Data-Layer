package com.example.springsql.controller;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatabaseSchemaStatus {
    private String schemaName;
    private List<String> tables;
    private String message;
}
