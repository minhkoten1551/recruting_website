package com.internship.jobportal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "JobPost")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class JobPost implements Serializable {
    @Id
    @SequenceGenerator(
            name = "Post_id_sqe",
            sequenceName = "Post_id_sqe",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "Post_id_seq")
    private Long Id;
    @Column(name = "job_title", nullable = false)
    private String JobTitle;
    @Column(name = "job_description", nullable = false)
    private String jobDescription;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(name = "expected_salary", nullable = false)
    private int expectedSalary;

    @Column(name = "application_limit", nullable = false)
    private int applicationLimit;

    @Column(name = "employment_type", nullable = false)
    private String employmentType;

    public Long getId() {
        return Id;
    }
}
