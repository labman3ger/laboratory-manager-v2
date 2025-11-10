package com.laboratory.laboratory_manager.DTOs;

import com.laboratory.laboratory_manager.Data.Entities.BranchLocations;
import com.laboratory.laboratory_manager.Data.Entities.Examination;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ExaminationDTO(
        Long id,
        String clientName,
        String clientPhone,
        String clientCode,
        String clientAddress,
        String herdType,
        int herdAgeInDays,
        int herdCount,
        int herdFeedPerDay,
        int herdWaterPerDay,
        int herdDied,
        String compliant,
        String lastAntibiotic,
        String immunisationProgram,
        String anatomy,
        String diagnosis,
        String treatment,
        BigDecimal cost,
        LocalDateTime createdAt,
        String employeeUsername,
        String branchName
) {
    public static ExaminationDTO fromEntity(Examination examination) {
        return new ExaminationDTO(
                examination.getId(),
                examination.getClientName(),
                examination.getClientPhone(),
                examination.getClientCode(),
                examination.getClientAddress(),
                examination.getHerdType(),
                examination.getHerdAgeInDays(),
                examination.getHerdCount(),
                examination.getHerdFeedPerDay(),
                examination.getHerdWaterPerDay(),
                examination.getHerdDied(),
                examination.getCompliant(),
                examination.getLastAntibiotic(),
                examination.getImmunisationProgram(),
                examination.getAnatomy(),
                examination.getDiagnosis(),
                examination.getTreatment(),
                examination.getCost(),
                examination.getCreatedAt(),
                examination.getEmployee().getUserName(),
                BranchLocations.fromId(examination.getBranch().getLocationId()).getArabicName()
        );
    }
}