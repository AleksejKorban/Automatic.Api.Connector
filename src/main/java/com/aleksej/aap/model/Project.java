package com.aleksej.aap.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
 public class Project{

   private String id;
    private String title;
    private String description;
    private String repoUrl;
    private String techStack;
    private int stars;
    private LocalDate lastUpdated;
    private Map<String, Object> stats;

}
