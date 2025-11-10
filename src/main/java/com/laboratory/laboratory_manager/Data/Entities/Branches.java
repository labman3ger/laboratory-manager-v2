package com.laboratory.laboratory_manager.Data.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "branches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Branches {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "branch_seq")
    @SequenceGenerator(name = "branch_seq", sequenceName = "branch_seq", allocationSize = 1)
    @Column(name = "branch_id")
    private int id;

    @Column(name = "location_id", unique = true, nullable = false)
    private int locationId;

    @Column(name = "profit", nullable = false, precision = 10, scale = 2)
    private BigDecimal profit;

    @CreationTimestamp
    @Column(name = "added_at")
    private LocalDateTime addedAt;

    @OneToMany(mappedBy = "branch")
    private List<Employee> employee;

    @OneToMany(mappedBy = "branch", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Examination> examinations;
}