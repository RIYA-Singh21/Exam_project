package com.wiley.TeamProject.service;

import com.wiley.TeamProject.exception.ResourceNotFoundException;
import com.wiley.TeamProject.repository.StudentRepository;
import com.wiley.TeamProject.service.StudentValidationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentValidationServiceImpl implements StudentValidationService {

    private final StudentRepository studentRepository;

    @Override
    public void validateStudent(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found");

        }
    }
}
