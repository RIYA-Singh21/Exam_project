package com.wiley.TeamProject.controller;

import com.wiley.TeamProject.entity.Intake;
import com.wiley.TeamProject.repository.IntakeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")

@RestController
@RequestMapping("/api/intakes")
public class IntakeController {

    private final IntakeRepository repo;

    public IntakeController(IntakeRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Intake create(@RequestBody Intake intake) {
        intake.setAvailableSeats(intake.getTotalSeats());
        intake.setStatus("OPEN");
        return repo.save(intake);
    }

    @GetMapping("/course/{courseId}")
    public List<Intake> getByCourse(@PathVariable Long courseId) {
        return repo.findByCourseId(courseId);
    }
}
