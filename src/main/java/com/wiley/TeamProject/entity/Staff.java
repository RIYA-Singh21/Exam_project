package com.wiley.TeamProject.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "staff")
public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long staffId;

    @Column(unique = true)
    private String staffCode;

    private String staffName;
    private String email;
    private String role;
    private Integer maxCoursesAllowed;
    private String status;

}