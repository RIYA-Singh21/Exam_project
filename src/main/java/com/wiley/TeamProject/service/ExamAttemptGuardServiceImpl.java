package com.wiley.TeamProject.service;

import com.wiley.TeamProject.exception.AccessDeniedException;
import com.wiley.TeamProject.repository.StudentExamAttemptRepository;
import com.wiley.TeamProject.service.ExamAttemptGuardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExamAttemptGuardServiceImpl implements ExamAttemptGuardService {

    private final StudentExamAttemptRepository attemptRepository;

    @Override
    public void validateFirstAttempt(Long studentId, Long examId) {
        if (attemptRepository.existsByStudentIdAndExamId(studentId, examId)) {
            throw new AccessDeniedException("Exam already attempted");

        }
    }
}
