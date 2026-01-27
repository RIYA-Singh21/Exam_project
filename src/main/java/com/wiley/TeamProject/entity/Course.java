package com.wiley.TeamProject.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    @Column(unique = true, nullable = false)
    private String courseCode;

    private String courseName;
    private String courseDescription;
    private Integer durationMonths;
    private String courseLevel;
    private String status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}