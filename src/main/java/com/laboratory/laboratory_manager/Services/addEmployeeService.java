package com.laboratory.laboratory_manager.Services;

import com.laboratory.laboratory_manager.Data.Entities.BranchLocations;
import com.laboratory.laboratory_manager.Data.Entities.Employee;
import com.laboratory.laboratory_manager.Data.Repositories.AdminRepo;
import com.laboratory.laboratory_manager.Data.Repositories.BranchRepo;
import com.laboratory.laboratory_manager.Data.Repositories.EmployeeRepo;
import com.laboratory.laboratory_manager.Utils.PasswordHashingUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class addEmployeeService {
    private final PasswordHashingUtil _passwordHashingUtil;
    private final AdminRepo _adminRepo;
    private final EmployeeRepo _employeeRepo;
    @Autowired
    private BranchRepo  branchRepo;
    public addEmployeeService(PasswordHashingUtil passwordHashingUtil,  AdminRepo adminRepo,   EmployeeRepo employeeRepo) {
        this._passwordHashingUtil =  passwordHashingUtil;
        this._adminRepo = adminRepo;
        this._employeeRepo = employeeRepo;
    }

    public Map<String,Object> addEmployee(String adminUsername, String username, String password, String branch){
        Map<String,Object> res = new HashMap<>();

        BranchLocations branchLocation=BranchLocations.fromName(branch);
        int branchId=branchLocation.getId();

        try{
            var admin = _adminRepo.findByUserName(adminUsername);
            var hashedPassword = _passwordHashingUtil.hashPassword(password);
            var branchByLocationId = branchRepo.findByLocationId(branchId);
            Employee employee = Employee.builder()
                    .userName(username)
                    .password(hashedPassword)
                    .addedBy(admin)
                    .branch(branchByLocationId)
                    .build();
            _employeeRepo.save(employee);
            res.put("success", true);
            res.put("mess", "Employee Added");
            return res;

        }
        catch (Exception e){
            res.put("success", false);
            res.put("mess",e.getMessage());
            return res;
        }


    }
}
