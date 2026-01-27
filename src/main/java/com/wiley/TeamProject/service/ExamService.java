package com.wiley.TeamProject.service;

import com.wiley.TeamProject.dto.QuestionResponseDTO;

import java.util.List;

public interface ExamService {

    List<QuestionResponseDTO> getQuestionsForStudent(Long studentId, Long examId);
}
