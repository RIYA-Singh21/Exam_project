package com.wiley.TeamProject.service;

import com.wiley.TeamProject.dto.QuestionResponseDTO;
import com.wiley.TeamProject.entity.Exam;
import com.wiley.TeamProject.entity.ExamQuestion;
import com.wiley.TeamProject.exception.ResourceNotFoundException;
import com.wiley.TeamProject.repository.ExamQuestionRepository;
import com.wiley.TeamProject.repository.ExamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final ExamQuestionRepository questionRepository;
    private final StudentValidationService studentValidationService;
    private final ExamAttemptGuardService examAttemptGuardService;

    @Override
    public List<QuestionResponseDTO> getQuestionsForStudent(Long studentId, Long examId) {

        // 1. validate student
        studentValidationService.validateStudent(studentId);

        // 2. validate exam
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));


        // 3. prevent multiple attempts
        examAttemptGuardService.validateFirstAttempt(studentId, examId);

        // 4. fetch questions (NO correct answer)
        List<ExamQuestion> questions =
                questionRepository.findByExamId(examId);

        return questions.stream()
                .map(q -> new QuestionResponseDTO(
                        q.getQuestionId(),
                        q.getQuestionText(),
                        q.getOptionA(),
                        q.getOptionB(),
                        q.getOptionC(),
                        q.getOptionD()
                ))
                .toList();
    }
}
