package com.careerconnect.careerconnect.controller;

import com.careerconnect.careerconnect.entity.*;
import com.careerconnect.careerconnect.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin
public class ApplicationController {

    private final JobApplicationRepository appRepo;
    private final UserRepository userRepo;
    private final JobRepository jobRepo;

    public ApplicationController(JobApplicationRepository appRepo,
                                 UserRepository userRepo,
                                 JobRepository jobRepo) {
        this.appRepo = appRepo;
        this.userRepo = userRepo;
        this.jobRepo = jobRepo;
    }

    @PostMapping
    public ResponseEntity<?> apply(@RequestBody Map<String, Long> body) {
        Long userId = body.get("userId");
        Long jobId = body.get("jobId");
        Optional<User> user = userRepo.findById(userId);
        Optional<Job> job = jobRepo.findById(jobId);
        if (user.isEmpty() || job.isEmpty()) {
            return ResponseEntity.badRequest().body("Invalid user or job");
        }
        boolean already = appRepo.findByUserId(userId).stream()
                .anyMatch(a -> a.getJob().getId().equals(jobId));
        if (already) {
            return ResponseEntity.badRequest().body("Already applied");
        }
        JobApplication app = new JobApplication();
        app.setUser(user.get());
        app.setJob(job.get());
        return ResponseEntity.ok(appRepo.save(app));
    }

    @GetMapping("/user/{userId}")
    public List<JobApplication> myApplications(@PathVariable Long userId) {
        return appRepo.findByUserId(userId);
    }

    @GetMapping
    public List<JobApplication> all() {
        return appRepo.findAll();
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestBody Map<String, String> body) {
        Optional<JobApplication> a = appRepo.findById(id);
        if (a.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        a.get().setStatus(body.get("status"));
        return ResponseEntity.ok(appRepo.save(a.get()));
    }
}