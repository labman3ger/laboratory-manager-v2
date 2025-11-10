package com.laboratory.laboratory_manager.Controllers;

import java.math.BigDecimal;

public record NewExaminationReq(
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
        BigDecimal cost
) {}
