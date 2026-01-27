package com.wiley.TeamProject.service;

import com.wiley.TeamProject.dto.AnswerDTO;
import com.wiley.TeamProject.dto.ExamSubmissionDTO;
import com.wiley.TeamProject.entity.Exam;
import com.wiley.TeamProject.entity.ExamQuestion;
import com.wiley.TeamProject.entity.StudentAnswer;
import com.wiley.TeamProject.entity.StudentExamAttempt;
import com.wiley.TeamProject.exception.AccessDeniedException;
import com.wiley.TeamProject.exception.BadRequestException;
import com.wiley.TeamProject.exception.ResourceNotFoundException;
import com.wiley.TeamProject.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EvaluationServiceImpl implements EvaluationService {

    private final ExamRepository examRepository;
    private final ExamQuestionRepository questionRepository;
    private final StudentExamAttemptRepository attemptRepository;
    private final StudentAnswerRepository answerRepository;

    private final StudentValidationService studentValidationService;
    private final ExamAttemptGuardService examAttemptGuardService;

    @Override
    public StudentExamAttempt submitExam(Long examId, ExamSubmissionDTO dto) {

        Long studentId = dto.getStudentId();

        // 1. Validate student
        studentValidationService.validateStudent(studentId);

        // 2. Validate exam
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));

        // 3. Prevent multiple attempts
        examAttemptGuardService.validateFirstAttempt(studentId, examId);

        // 4. Validate submission payload
        if (dto.getAnswers() == null || dto.getAnswers().isEmpty()) {
            throw new BadRequestException("Answers cannot be empty");
        }

        // 5. Fetch questions
        List<ExamQuestion> questions = questionRepository.findByExamId(examId);

        if (questions.isEmpty()) {
            throw new ResourceNotFoundException("No questions found for exam");
        }

        int totalMarks = questions.stream()
                .mapToInt(ExamQuestion::getMarks)
                .sum();

        Map<Long, String> answerMap =
                dto.getAnswers().stream()
                        .collect(Collectors.toMap(
                                AnswerDTO::getQuestionId,
                                AnswerDTO::getSelectedOption
                        ));

        int obtainedMarks = 0;

        for (ExamQuestion q : questions) {
            String selected = answerMap.get(q.getQuestionId());
            if (selected != null &&
                    selected.equalsIgnoreCase(q.getCorrectOption())) {
                obtainedMarks += q.getMarks();
            }
        }

        int finalScore = (int) Math.round(
                ((double) obtainedMarks / totalMarks) * 20
        );

        // 6. Save attempt
        StudentExamAttempt attempt = new StudentExamAttempt();
        attempt.setStudentId(studentId);
        attempt.setExamId(examId);
        attempt.setScore(finalScore);
        attempt.setResultStatus(finalScore >= 8 ? "PASS" : "FAIL");

        attempt = attemptRepository.save(attempt);

        // 7. Save answers
        for (AnswerDTO ans : dto.getAnswers()) {
            StudentAnswer answer = new StudentAnswer();
            answer.setAttemptId(attempt.getAttemptId());
            answer.setQuestionId(ans.getQuestionId());
            answer.setSelectedOption(ans.getSelectedOption());
            answerRepository.save(answer);
        }

        return attempt;
    }
}
