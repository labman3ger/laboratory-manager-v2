package com.laboratory.laboratory_manager.Controllers;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.Date;

public record GetExaminationsByDateReq(
        String date
) {
}
