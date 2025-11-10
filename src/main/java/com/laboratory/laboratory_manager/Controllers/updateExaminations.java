package com.laboratory.laboratory_manager.Controllers;

import com.laboratory.laboratory_manager.Services.updateExaminationService;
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
public class updateExaminations {

    private final updateExaminationService updateExaminationService;
    public updateExaminations(updateExaminationService updateExaminationService){
        this.updateExaminationService = updateExaminationService;
    }

    @PostMapping("/update")
    public ResponseEntity<Map<String, Object>> updateExamination(@RequestBody UpdateExaminationReq req){


        var res = updateExaminationService.updateExaminationById(req);

        if(res.get("success").equals(false)){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(res);
        }

        return ResponseEntity.status(HttpStatus.OK).body(res);


    }

}
