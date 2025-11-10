
package com.laboratory.laboratory_manager.Controllers;

import com.laboratory.laboratory_manager.Data.Entities.Admin;
import com.laboratory.laboratory_manager.Services.RequestValidations;
import com.laboratory.laboratory_manager.Services.addAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/new-admin")
public class AddNewAdmin {
    @Autowired
    RequestValidations requestValidations;
    @Autowired
    addAdminService addAdminService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> addNewAdmin(@RequestBody Admin admin) {
        Map<String, Object> res = new HashMap<>();
        if(!requestValidations.isValidPassword(admin.getPassword())){
            res.put("success",false);
            res.put("message", "Password Must Be Greater than 8 Characters");
            return ResponseEntity.badRequest().body(res);
        }
        else if(!requestValidations.isValidUserName(admin.getUserName())){
            res.put("success",false);
            res.put("message", "UserName Must Be Greater than 3 Characters");
            return ResponseEntity.badRequest().body(res);
        }

        res = addAdminService.addAdmin(admin.getUserName(), admin.getPassword());

        if(res.get("success").equals(false)){
            return ResponseEntity.badRequest().body(res);
        }

        return ResponseEntity.ok(res);

    }
}
