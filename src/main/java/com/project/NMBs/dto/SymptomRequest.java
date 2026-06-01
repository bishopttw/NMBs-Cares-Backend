package com.project.NMBs.dto;

import lombok.Data;

@Data
public class SymptomRequest {
    private int patientId;
    private String category;
    private String description;
}
