package com.laboratory.laboratory_manager.Controllers;

import com.laboratory.laboratory_manager.Services.NewExaminationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/examination")
public class NewExamination {
    private final NewExaminationService newExaminationService;

    public NewExamination(NewExaminationService newExaminationService) {
        this.newExaminationService = newExaminationService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> newExamination(@RequestBody NewExaminationReq req){
        Map<String, Object> res = new HashMap<>();

        if(
                req.clientName().trim().isEmpty() ||
                req.clientPhone().trim().isEmpty() ||
                req.clientCode().trim().isEmpty() ||
                req.clientAddress().trim().isEmpty() ||
                req.herdType().trim().isEmpty() || req.compliant().trim().isEmpty()
        ){
            res.put("success",false);
            res.put("mess","Please fill all the required fields");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        if(
                req.herdAgeInDays() <=0 || req.herdFeedPerDay() <= 0 || req.herdWaterPerDay() <= 0 || req.herdCount() <=0
        )
        {
            res.put("success",false);
            res.put("mess","Herd Age, Feed, Water, and Count must be greater than 0");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        if(
                req.herdDied() < 0
        )
        {
            res.put("success",false);
            res.put("mess","Herd Died Cannot Be negative");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        var serviceRes =  newExaminationService.addNewExamination(req);

        if(serviceRes.get("success").equals(false)){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(serviceRes);
        }

        return ResponseEntity.status(HttpStatus.OK).body(serviceRes);

    }


}
