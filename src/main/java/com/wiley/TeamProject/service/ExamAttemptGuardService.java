package com.wiley.TeamProject.service;

public interface ExamAttemptGuardService {

    void validateFirstAttempt(Long studentId, Long examId);
}
