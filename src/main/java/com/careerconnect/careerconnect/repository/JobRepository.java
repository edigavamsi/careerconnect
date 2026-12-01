package com.careerconnect.careerconnect.repository;

import com.careerconnect.careerconnect.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
}