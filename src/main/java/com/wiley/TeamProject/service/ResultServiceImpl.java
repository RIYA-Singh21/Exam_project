package com.wiley.TeamProject.service;

import com.wiley.TeamProject.entity.StudentExamAttempt;
import com.wiley.TeamProject.exception.ResourceNotFoundException;
import com.wiley.TeamProject.repository.StudentExamAttemptRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResultServiceImpl implements ResultService {

    private final StudentExamAttemptRepository attemptRepository;
    private final StudentValidationService studentValidationService;

    @Override
    public StudentExamAttempt getResult(Long studentId, Long examId) {

        studentValidationService.validateStudent(studentId);

        return attemptRepository.findByStudentIdAndExamId(studentId, examId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Result not found"));
    }

    @Override
    public List<StudentExamAttempt> getResultsByStudent(Long studentId) {

        studentValidationService.validateStudent(studentId);

        List<StudentExamAttempt> results =
                attemptRepository.findByStudentId(studentId);

        if (results.isEmpty()) {
            throw new ResourceNotFoundException("No results found");
        }

        return results;
    }
}
