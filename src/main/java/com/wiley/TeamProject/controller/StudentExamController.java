package com.wiley.TeamProject.controller;

import com.wiley.TeamProject.dto.ExamSubmissionDTO;
import com.wiley.TeamProject.dto.QuestionResponseDTO;
import com.wiley.TeamProject.entity.StudentExamAttempt;
import com.wiley.TeamProject.service.EvaluationService;
import com.wiley.TeamProject.service.ExamService;
import com.wiley.TeamProject.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student/exams")
@RequiredArgsConstructor
public class StudentExamController {

    private final ExamService examService;
    private final EvaluationService evaluationService;
    private final ResultService resultService;


    @GetMapping("/{examId}/questions")
    public List<QuestionResponseDTO> getExamQuestions(
            @RequestParam Long studentId,
            @PathVariable Long examId) {

        return examService.getQuestionsForStudent(studentId, examId);
    }

    @PostMapping("/{examId}/submit")
    public StudentExamAttempt submitExam(
            @PathVariable Long examId,
            @RequestBody ExamSubmissionDTO submissionDTO) {

        return evaluationService.submitExam(examId, submissionDTO);
    }

    @GetMapping("/{examId}/result")
    public StudentExamAttempt getResult(
            @RequestParam Long studentId,
            @PathVariable Long examId) {

        return resultService.getResult(studentId, examId);
    }

    @GetMapping("/results")
    public List<StudentExamAttempt> getAllResults(
            @RequestParam Long studentId) {

        return resultService.getResultsByStudent(studentId);
    }


}
