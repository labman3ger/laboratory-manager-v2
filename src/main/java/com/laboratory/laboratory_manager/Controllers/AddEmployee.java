package com.laboratory.laboratory_manager.Controllers;

import com.laboratory.laboratory_manager.Config.AdminDetails;
import com.laboratory.laboratory_manager.Services.addEmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

import static java.lang.System.out;

@RestController
@RequestMapping("/admin")
public class AddEmployee {
    private final addEmployeeService _addEmployeeService;
    public AddEmployee(addEmployeeService ddEmployeeService) {
        this._addEmployeeService = ddEmployeeService;
    }

    @PostMapping("/add-employee")
    public ResponseEntity<Map<String, Object>> addEmployee(@RequestBody addEmployeeReq req){

        Map<String, Object> res = new HashMap<>();

        var authentication = SecurityContextHolder.getContext().getAuthentication();
        AdminDetails adminDetails = (AdminDetails) authentication.getPrincipal();
        String adminUsername = adminDetails.getUsername();

        String username=req.username();
        String branch=req.branch();
        String password=req.password();

        if(
                username == null || username.trim().isEmpty()
                || branch == null || branch.trim().isEmpty()
                || password == null || password.trim().isEmpty()
        ){
            res.put("success",false);
            res.put("mess", "All Fields are Required");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        var addNewEmployee = _addEmployeeService.addEmployee(adminUsername, username, password, branch);
        if(addNewEmployee.get("success").equals(false)){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        return ResponseEntity.ok(addNewEmployee);

    }
}
