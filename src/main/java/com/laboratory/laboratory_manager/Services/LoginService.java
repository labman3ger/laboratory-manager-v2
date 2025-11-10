package com.laboratory.laboratory_manager.Services;

import com.laboratory.laboratory_manager.Data.Entities.Employee;
import com.laboratory.laboratory_manager.Data.Repositories.EmployeeRepo;
import com.laboratory.laboratory_manager.Utils.JwtUtil;
import com.laboratory.laboratory_manager.Utils.PasswordHashingUtil;
import com.laboratory.laboratory_manager.Controllers.LoginReq;
import com.laboratory.laboratory_manager.Data.Entities.Admin;
import com.laboratory.laboratory_manager.Data.Repositories.AdminRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginService {

    @Autowired
    AdminRepo adminRepo;
    @Autowired
    PasswordHashingUtil passwordHashingUtil;

    @Autowired
    JwtUtil jwtUtil;
    @Autowired
    EmployeeRepo employeeRepo;

    // Admin Login Service
    public Map<String, Object> adminLoginService(LoginReq loginReq){
        Map<String,Object> res = new HashMap<>();

        try {
            Admin admin = adminRepo.findByUserName(loginReq.username());
            if(admin==null){
                res.put("success",false);
                res.put("mess","Invalid username or password");
                return res;
            }
            if(!passwordHashingUtil.checkPassword(loginReq.password(), admin.getPassword())){
                res.put("success",false);
                res.put("mess","Invalid username or password");
                return res;
            }

            String token = jwtUtil.generateToken(admin.getUserName(), admin.getAdminId(), "ADMIN");
            res.put("success",true);
            res.put("mess", "Login successful");
            res.put("token",token);
            res.put("userInfo", Map.of(
                    "Id", admin.getAdminId(),
                    "username", admin.getUserName()
            ));

        }
        catch (Exception e){

            res.put("success",false);
            res.put("mess", "Login failed: "+e.getMessage());
        }

        return res;

    }


    // Employee Login Service
    public Map<String, Object> employeeLoginService(LoginReq loginReq){
        Map<String,Object> res = new HashMap<>();

        try {
            Employee employee = employeeRepo.findByUserName(loginReq.username());
            if(employee==null){
                res.put("success",false);
                res.put("mess","Invalid username or password");
                return res;
            }
            if(!passwordHashingUtil.checkPassword(loginReq.password(), employee.getPassword())){
                res.put("success",false);
                res.put("mess","Invalid username or password");
                return res;
            }

            String token = jwtUtil.generateToken(employee.getUserName(), employee.getId(), "EMPLOYEE");
            res.put("success",true);
            res.put("mess", "Login successful");
            res.put("token",token);
            res.put("userInfo", Map.of(
                    "Id", employee.getId(),
                    "username", employee.getUserName()
            ));

        }
        catch (Exception e){

            res.put("success",false);
            res.put("mess", "Login failed: "+e.getMessage());
        }

        return res;

    }
}
