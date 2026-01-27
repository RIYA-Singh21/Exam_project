package com.wiley.TeamProject.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "exams")
@Data
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exam_id")
    private Long examId;

    @Column(name = "exam_name", nullable = false)
    private String examName;

    @Column(name = "course_id", nullable = false)
    private Long courseId;

    @Column(name = "intake_id")
    private Long intakeId;

    @Column(name = "total_marks")
    private Integer totalMarks;

    @Column(name = "exam_date")
    private LocalDate examDate;

    @Column(name = "status")
    private String status;
}
