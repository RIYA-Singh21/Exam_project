package com.wiley.TeamProject.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "exam_questions")
@Data
public class ExamQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "question_id")
    private Long questionId;

    @Column(name = "exam_id", nullable = false)
    private Long examId;

    @Column(name = "question_text", nullable = false)
    private String questionText;

    @Column(name = "option_a")
    private String optionA;

    @Column(name = "option_b")
    private String optionB;

    @Column(name = "option_c")
    private String optionC;

    @Column(name = "option_d")
    private String optionD;

    @Column(name = "correct_option")
    private String correctOption;

    @Column(name = "marks")
    private Integer marks;
}
