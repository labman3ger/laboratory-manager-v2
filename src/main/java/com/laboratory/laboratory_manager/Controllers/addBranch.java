package com.laboratory.laboratory_manager.Controllers;

import com.laboratory.laboratory_manager.Config.AdminDetails;
import com.laboratory.laboratory_manager.Data.Entities.BranchLocations;
import com.laboratory.laboratory_manager.Services.AddBranchService;
import com.laboratory.laboratory_manager.Utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import static java.lang.System.out;

@RestController
@RequestMapping("/admin")
public class addBranch {

    @Autowired
    private AddBranchService addBranchService;

    @PostMapping("add-branch")
    public ResponseEntity<Map<String,Object>> addNewBranch(@RequestBody newBranchReq req){
        Map<String,Object> res=new HashMap<>();

        var authentication = SecurityContextHolder.getContext().getAuthentication();
        AdminDetails adminDetails = (AdminDetails) authentication.getPrincipal();
        out.println(authentication);

        int locationId;
        try {
            BranchLocations branchLocation = BranchLocations.fromName(req.branchName());
            locationId = branchLocation.getId();
        }
        catch(IllegalArgumentException e){
            res.put("success", false);
            res.put("message",e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        if(req.profit().compareTo(BigDecimal.ZERO) < 0){
            res.put("success", false);
            res.put("message","Profit cannot be negative");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }


        var newBranchRes = addBranchService.NewBranch(locationId, req.profit());
        if(newBranchRes.get("success").equals("false")){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(newBranchRes);
        }

        return ResponseEntity.ok(newBranchRes);


    }

}
