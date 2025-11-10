package com.laboratory.laboratory_manager.Controllers;

import com.laboratory.laboratory_manager.Services.GetEmployeesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/admin/employees")
public class GetEmployees {

    @Autowired
    GetEmployeesService getEmployeesService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getEmployees(){

        var res = getEmployeesService.allEmployees();

        if(res.get("success").equals(false)){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        return ResponseEntity.status(HttpStatus.OK).body(res);


    }

}
