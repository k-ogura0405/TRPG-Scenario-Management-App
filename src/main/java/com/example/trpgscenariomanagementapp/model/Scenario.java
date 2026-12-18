package com.example.trpgscenariomanagementapp.model;

import lombok.Data;

@Data
public class Scenario {
    private Long id;
    private String title;
    private String gameType;
    private String systemName;
    private String playerCount;
    private Integer estimatedMinutes;
    private String spoilerSummary;
    private Long createdBy;
}