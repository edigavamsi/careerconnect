package com.careerconnect.careerconnect.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String company;
    private String type; // JOB or INTERNSHIP
    private String location;
    @Column(length = 2000)
    private String description;
    private LocalDate deadline;
}