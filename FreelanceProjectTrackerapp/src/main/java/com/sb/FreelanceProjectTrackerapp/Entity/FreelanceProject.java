package com.sb.FreelanceProjectTrackerapp.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "freelance_projects")
@Data
public class FreelanceProject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    private String projectName;

    private String projectDescription;

    private String clientName;

    private String clientEmail;

    private String clientPhone;

    private String technologies;

    private LocalDate startDate;

    private LocalDate deadline;

    private LocalDate completionDate;

    private BigDecimal projectAmount;

    private BigDecimal receivedAmount;

    private String projectStatus;

    private String paymentStatus;

}