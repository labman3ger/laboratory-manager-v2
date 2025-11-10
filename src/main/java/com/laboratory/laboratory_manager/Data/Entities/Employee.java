package com.laboratory.laboratory_manager.Data.Entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "employee_seq")
    @SequenceGenerator(name = "employee_seq", sequenceName = "employee_seq", allocationSize = 1)
    @Column(name = "employee_id")
    private int id;

    @Column(name = "username", unique = true, nullable = false, length = 50)
    private String userName;

    @Column(name = "password", unique = true, nullable = false, length = 255)
    private String password;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "added_by", referencedColumnName = "admin_id", nullable = false)
    private Admin addedBy;

//    @Column(name = "branch_location_id", unique = false, nullable = false)
//    private int branchLocationId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "branch_location_id", referencedColumnName = "location_id", nullable = false)
    private Branches branch;

    @CreationTimestamp
    @Column(name = "added_at", nullable = false, updatable = false)
    private LocalDateTime addedAt;


    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Examination> examinations;
}