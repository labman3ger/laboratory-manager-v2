package com.laboratory.laboratory_manager.Services;

import com.laboratory.laboratory_manager.DTOs.ExaminationDTO;
import com.laboratory.laboratory_manager.Data.Entities.Examination;
import com.laboratory.laboratory_manager.Data.Repositories.ExaminationRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ExaminationsService {

    private final ExaminationRepo examinationRepo;

    public ExaminationsService(ExaminationRepo examinationRepo) {
        this.examinationRepo = examinationRepo;
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getExaminations() {
        Map<String, Object> res = new HashMap<>();

        try {
            List<Examination> examinations = examinationRepo.findAll();

            List<ExaminationDTO> examinationsDTO = examinations.stream()
                    .map(ExaminationDTO::fromEntity)
                    .toList();

            res.put("success", true);
            res.put("mess", "Examinations found");
            res.put("examinations", examinationsDTO);
            return res;
        } catch (Exception e) {
            res.put("success", false);
            res.put("mess", "Error retrieving examinations: " + e.getMessage());
            return res;
        }
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getExaminationById(Long id) {
        Map<String, Object> res = new HashMap<>();

        try {
            Examination examination = examinationRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Examination not found with ID: " + id));

            ExaminationDTO examinationDTO = ExaminationDTO.fromEntity(examination);

            res.put("success", true);
            res.put("mess", "Examination found successfully");
            res.put("examination", examinationDTO);
            return res;

        } catch (RuntimeException e) {
            res.put("success", false);
            res.put("mess", e.getMessage());
            return res;
        } catch (Exception e) {
            res.put("success", false);
            res.put("mess", "Error retrieving examination: " + e.getMessage());
            return res;
        }
    }
}
