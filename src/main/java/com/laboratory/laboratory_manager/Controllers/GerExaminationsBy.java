package com.laboratory.laboratory_manager.Controllers;

import com.laboratory.laboratory_manager.Services.GerExaminationsByService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.time.format.DateTimeParseException;
;

@RestController
@RequestMapping("/search")
public class GerExaminationsBy {

    private static final Pattern DATE_PATTERN = Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final GerExaminationsByService getExaminationsByService;
    public GerExaminationsBy(GerExaminationsByService getExaminationsByService) {
        this.getExaminationsByService = getExaminationsByService;
    }


    @PostMapping("/by-date")
    public ResponseEntity<Map<String, Object>> searchByDate(@RequestBody GetExaminationsByDateReq req){
       Map<String,Object> res=new HashMap<>();
        if(req ==null){
            res.put("success", false);
            res.put("mess", "Date cannot be empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        if (!DATE_PATTERN.matcher(req.date()).matches()){
            res.put("success", false);
            res.put("mess", "Date Format is not correct it should be: yyyy-MM-dd");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        if(req.date()==null || req.date().trim().isEmpty()){
            res.put("success", false);
            res.put("mess", "Date Body cannot be empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        LocalDate parsedDate;
        try {
            parsedDate = LocalDate.parse(req.date(), DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            res.put("success", false);
            res.put("mess", "Invalid date: " + e.getMessage() + ". Please use format: yyyy-MM-dd");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        res = getExaminationsByService.findByDate(parsedDate);

        if(res.get("success").equals(false)){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        return ResponseEntity.status(HttpStatus.OK).body(res);

    }

    @PostMapping("/by-client_code")
    public ResponseEntity<Map<String, Object>> searchByClientCode(@RequestBody GetExaminationByClientCodeReq req){
        Map<String,Object> res=new HashMap<>();
        if(req ==null){
            res.put("success", false);
            res.put("mess", "Client Code cannot be empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }


        if(req.client_code()==null || req.client_code().trim().isEmpty()){
            res.put("success", false);
            res.put("mess", "Client Code String cannot be empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }


        res=getExaminationsByService.findByClientCode(req.client_code());

        if(res.get("success").equals(false)){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);
        }

        return ResponseEntity.status(HttpStatus.OK).body(res);



    }
}
