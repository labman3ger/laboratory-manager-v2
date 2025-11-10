package com.laboratory.laboratory_manager.Services;

import com.laboratory.laboratory_manager.DTOs.EmployeesDTO;
import com.laboratory.laboratory_manager.Data.Entities.Employee;
import com.laboratory.laboratory_manager.Data.Repositories.EmployeeRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class GetEmployeesService {

    private final EmployeeRepo employeeRepo;
    public GetEmployeesService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @Transactional(readOnly = true)
    public Map<String,Object> allEmployees(){
        var employees = employeeRepo.findAll();

        var employeesDTO = employees.stream()
                .map(EmployeesDTO::fromEntity).toList();

        Map<String,Object> res = new HashMap<>();

        res.put("success",true);
        res.put("mess", "Employees found");
        res.put("employees",employeesDTO);
        return res;



    }

}
