package com.project.NMBs.dto;

import lombok.Data;

@Data
public class NotesRequest {
    private String diagnosis;
    private String prescription;
    private String notes;
    private String status;
}
