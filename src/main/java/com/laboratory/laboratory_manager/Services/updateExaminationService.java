package com.laboratory.laboratory_manager.Services;

import com.laboratory.laboratory_manager.Controllers.UpdateExaminationReq;
import com.laboratory.laboratory_manager.Data.Entities.Examination;
import com.laboratory.laboratory_manager.Data.Repositories.ExaminationRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class updateExaminationService {

    private final ExaminationRepo  examinationRepo;
    public updateExaminationService(ExaminationRepo  examinationRepo){
        this.examinationRepo = examinationRepo;
    }

    @Transactional
    public Map<String, Object> updateExaminationById(UpdateExaminationReq req){
        Map<String, Object> res = new HashMap<>();

        Examination examination = examinationRepo.findById(req.examinationId())
                .orElseThrow(() -> new RuntimeException("Examination with this ID (" + req.examinationId() + ") Not Found"));


        try {
            if (req.anatomy() != null) {
                examination.setAnatomy(req.anatomy());
            }
            if (req.diagnosis() != null) {
                examination.setDiagnosis(req.diagnosis());
            }
            if (req.cost() != null) {
                examination.setCost(req.cost());
            }
            if (req.treatment() != null) {
                examination.setTreatment(req.treatment());
            }
            if (req.lastAntibiotic() != null) {
                examination.setLastAntibiotic(req.lastAntibiotic());
            }
            if (req.immunisationProgram() != null) {
                examination.setImmunisationProgram(req.immunisationProgram());
            }

            examinationRepo.save(examination);

            res.put("success", true);
            res.put("mess", "Examination updated successfully");
            return res;
        }
        catch (Exception e){
            res.put("success", false);
            res.put("mess", e.getMessage());
            return res;
        }

    }


}
