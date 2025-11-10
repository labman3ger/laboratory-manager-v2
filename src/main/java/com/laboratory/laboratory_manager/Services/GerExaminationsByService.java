package com.laboratory.laboratory_manager.Services;

import com.laboratory.laboratory_manager.DTOs.ExaminationDTO;
import com.laboratory.laboratory_manager.Data.Repositories.ExaminationRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GerExaminationsByService {
    private final ExaminationRepo  examinationRepo;
    public GerExaminationsByService(ExaminationRepo examinationRepo) {
        this.examinationRepo = examinationRepo;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> findByDate(LocalDate localDate) {

        Map<String, Object> res = new HashMap<>();

        try {
            LocalDateTime startDate = localDate.atStartOfDay();
            LocalDateTime endDate = localDate.atTime(LocalTime.MAX);
            var examinations=examinationRepo.findByDate(startDate, endDate);

            if(examinations != null){
                List<ExaminationDTO> examinationDTOs = examinations.stream()
                        .map(ExaminationDTO::fromEntity)
                        .toList();

                res.put("success", true);
                res.put("mess", "Examinations found successfully");
                res.put("examinations", examinationDTOs);
                return res;

            }

            res.put("success", true);
            res.put("mess", "No Examinations found");
            res.put("examinations", new ArrayList<>());
            return res;

        }
        catch (Exception e){
            res.put("success", false);
            res.put("mess", e.getMessage());
            return res;
        }

    }

    @Transactional(readOnly = true)
    public Map<String, Object> findByClientCode(String client_code) {

        Map<String, Object> res = new HashMap<>();

        try {

            var examinations=examinationRepo.findByClientCode(client_code);

            if(examinations != null){
                List<ExaminationDTO> examinationDTOs = examinations.stream()
                        .map(ExaminationDTO::fromEntity)
                        .toList();

                res.put("success", true);
                res.put("mess", "Examinations found successfully");
                res.put("examinations", examinationDTOs);
                return res;

            }

            res.put("success", true);
            res.put("mess", "No Examinations found");
            res.put("examinations", new ArrayList<>());
            return res;

        }
        catch (Exception e){
            res.put("success", false);
            res.put("mess", e.getMessage());
            return res;
        }

    }
}
