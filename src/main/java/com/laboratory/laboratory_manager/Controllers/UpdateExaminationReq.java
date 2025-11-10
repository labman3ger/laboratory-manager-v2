package com.laboratory.laboratory_manager.Controllers;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;

public record UpdateExaminationReq(
        @JsonProperty("examinationId") Long examinationId,
        @JsonProperty("lastAntibiotic") String lastAntibiotic,
        @JsonProperty("immunisationProgram") String immunisationProgram,
        @JsonProperty("anatomy") String anatomy,
        @JsonProperty("diagnosis") String diagnosis,
        @JsonProperty("treatment") String treatment,
        @JsonProperty("cost") BigDecimal cost
) {
}
