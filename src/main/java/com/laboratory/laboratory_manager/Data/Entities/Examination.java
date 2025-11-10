package com.laboratory.laboratory_manager.Data.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;

@Entity
@Table(name = "examinations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Examination {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "examination_seq")
    @SequenceGenerator(name = "examination_seq", sequenceName = "examination_seq", allocationSize = 1)
    @Column(name = "examination_id")
    private Long id;

    @Column(name = "client_name", nullable = false, length = 100)
    private String clientName;

    @Column(name = "client_phone", nullable = false, length = 20)
    private String clientPhone;

    @Column(name = "client_code", nullable = false, length = 20)
    private String clientCode;

    @Column(name = "client_address", nullable = false, length = 100)
    private String clientAddress;

    @Column(name = "herd_type", nullable = false, length = 100)
    private String herdType;

    @Column(name = "herd_age_in_days", nullable = false)
    private int herdAgeInDays;

    @Column(name = "herd_count", nullable = false)
    private int herdCount;

    @Column(name = "herd_feed_per_day", nullable = false)
    private int herdFeedPerDay;

    @Column(name = "herd_water_per_day", nullable = false)
    private int herdWaterPerDay;

    @Column(name = "herd_died", nullable = false)
    private int herdDied;

    @Column(name = "compliant", nullable = false,  length = 150)
    private String compliant;

    @Column(name = "last_antibiotic", nullable = true,  length = 150)
    private String lastAntibiotic;

    @Column(name = "immunisation_program", nullable = true,  length = 150)
    private String immunisationProgram;

    @Column(name = "anatomy", nullable = true, columnDefinition = "TEXT")
    private String Anatomy;

    @Column(name = "diagnosis", nullable = true, columnDefinition = "TEXT")
    private String Diagnosis;

    @Column(name = "treatment", nullable = true, columnDefinition = "TEXT")
    private String treatment;

    @Column(name = "cost", nullable = true, precision = 10, scale = 2)
    private BigDecimal cost;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_id", referencedColumnName = "branch_id", nullable = false)
    private Branches branch;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

}