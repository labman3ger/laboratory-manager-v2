package com.laboratory.laboratory_manager.Controllers;

import com.laboratory.laboratory_manager.Data.Entities.Examination;
import com.laboratory.laboratory_manager.Services.ExaminationsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/examination")
public class AllExaminations {

    @Autowired
    private ExaminationsService examinationsService;

    @GetMapping("/all")
    public ResponseEntity<Map<String, Object>> getExaminations() {

        var res = examinationsService.getExaminations();

        if(res.get("success").equals("false")){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(res);
        }

        return ResponseEntity.status(HttpStatus.OK).body(res);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getExaminationById(@PathVariable Long id) {

        var res = examinationsService.getExaminationById(id);

        if(res.get("success").equals("false")){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(res);
        }

        return ResponseEntity.status(HttpStatus.OK).body(res);

    }
}
