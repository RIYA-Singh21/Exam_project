package com.wiley.TeamProject.service;

import com.wiley.TeamProject.dto.ExamSubmissionDTO;
import com.wiley.TeamProject.entity.StudentExamAttempt;

public interface EvaluationService {

    StudentExamAttempt submitExam(Long examId, ExamSubmissionDTO submissionDTO);
}
