package com.laboratory.laboratory_manager.Services;

import com.laboratory.laboratory_manager.Config.EmployeeDetails;
import com.laboratory.laboratory_manager.Controllers.NewExaminationReq;
import com.laboratory.laboratory_manager.Data.Entities.Branches;
import com.laboratory.laboratory_manager.Data.Entities.Employee;
import com.laboratory.laboratory_manager.Data.Entities.Examination;
import com.laboratory.laboratory_manager.Data.Repositories.BranchRepo;
import com.laboratory.laboratory_manager.Data.Repositories.EmployeeRepo;
import com.laboratory.laboratory_manager.Data.Repositories.ExaminationRepo;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class NewExaminationService {
    private final ExaminationRepo examinationRepo;
    private final EmployeeRepo employeeRepo;
    private final BranchRepo branchRepo;

    public NewExaminationService(ExaminationRepo examinationRepo, EmployeeRepo employeeRepo, BranchRepo branchRepo) {
        this.examinationRepo = examinationRepo;
        this.employeeRepo = employeeRepo;
        this.branchRepo = branchRepo;
    }

    @Transactional
    public Map<String, Object> addNewExamination(NewExaminationReq req){

        Map<String, Object> res = new HashMap<>();

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        EmployeeDetails  employeeDetails = (EmployeeDetails) auth.getPrincipal();

        try{
            Employee employee = employeeRepo.findByUserName(employeeDetails.getUsername());
            if(employee == null){
                res.put("success",false);
                res.put("mess", "Employee not found");
                return res;
            }
//            int branchLocationId = employeeRepo.getBranchIdByUserName(employeeDetails.getUsername());
            Branches branch = employee.getBranch();

            var examination = Examination.builder()
                    .clientName(req.clientName())
                    .clientPhone(req.clientPhone())
                    .clientAddress(req.clientAddress())
                    .clientCode(req.clientCode())
                    .herdCount(req.herdCount())
                    .herdDied(req.herdDied())
                    .herdType(req.herdType())
                    .herdAgeInDays(req.herdAgeInDays())
                    .herdFeedPerDay(req.herdFeedPerDay())
                    .herdWaterPerDay(req.herdWaterPerDay())
                    .compliant(req.compliant())
                    .lastAntibiotic(req.lastAntibiotic())
                    .immunisationProgram(req.immunisationProgram())
                    .Anatomy(req.anatomy())
                    .Diagnosis(req.diagnosis())
                    .treatment(req.treatment())
                    .cost(req.cost())
                    .employee(employee)
                    .branch(branch)
                    .build();

            examinationRepo.save(examination);

            res.put("success", true);
            res.put("mess", "Examination saved successfully");
            return res;
        }
        catch (Exception e){
            res.put("success", false);
            res.put("mess", e.getMessage());
            return res;
        }
    }
}
