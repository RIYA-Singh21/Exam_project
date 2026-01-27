package com.wiley.TeamProject.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(
        name = "student_exam_attempts",
        uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "exam_id"})
)
@Data
public class StudentExamAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attempt_id")
    private Long attemptId;

    @Column(name = "student_id", nullable = false)
    private Long studentId;

    @Column(name = "exam_id", nullable = false)
    private Long examId;

    @Column(name = "score")
    private Integer score;

    @Column(name = "result_status")
    private String resultStatus; // PASS / FAIL
}
