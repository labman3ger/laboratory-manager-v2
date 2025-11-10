package com.laboratory.laboratory_manager.Controllers;

import com.laboratory.laboratory_manager.Services.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class Login {

    @Autowired
    LoginService loginService;

    @PostMapping("admin/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginReq loginReq){
        Map<String, Object> res = new HashMap<>();
        if(loginReq.username().trim().isEmpty() && loginReq.password().trim().isEmpty()){
            res.put("success",false);
            res.put("mess","username and password is required");
        }

        res=loginService.adminLoginService(loginReq);
        if(res.get("success").equals(false)){
            return ResponseEntity.badRequest().body(res);
        }
        else{
            return ResponseEntity.ok(res);
        }

    }

    @PostMapping("employee/login")
    public ResponseEntity<Map<String, Object>> employeeLogin(@RequestBody LoginReq loginReq){
        Map<String, Object> res = new HashMap<>();

        if(loginReq.username().trim().isEmpty() && loginReq.password().trim().isEmpty()){
            res.put("success",false);
            res.put("mess","username and password is required");
        }

        res=loginService.employeeLoginService(loginReq);
        if(res.get("success").equals(false)){
            return ResponseEntity.badRequest().body(res);
        }
        else{
            return ResponseEntity.ok(res);
        }

    }
}
