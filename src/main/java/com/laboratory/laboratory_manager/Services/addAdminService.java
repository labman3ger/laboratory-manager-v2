package com.laboratory.laboratory_manager.Services;

import com.laboratory.laboratory_manager.Data.Entities.Admin;
import com.laboratory.laboratory_manager.Data.Repositories.AdminRepo;
import com.laboratory.laboratory_manager.Utils.PasswordHashingUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class addAdminService {
    @Autowired
    private AdminRepo adminRepo;
    @Autowired
    PasswordHashingUtil  passwordHashingUtil;

    public Map<String,Object> addAdmin(String username,String password){
        Map<String,Object> res=new HashMap<>();

        try{
            var admin = adminRepo.findByUserName(username);
            if(admin != null){
                res.put("success",false);
                res.put("mess","username already exists");
                return res;
            }

            var hpassword = passwordHashingUtil.hashPassword(password);

            Admin newAdmin = Admin.builder()
                    .userName(username)
                    .password(hpassword)
                    .build();
            adminRepo.save(newAdmin);

            res.put("success",true);
            res.put("mess","Admin added successfully");
            return res;

        }
        catch(Exception e){
            res.put("success",false);
            res.put("mess",e.getMessage());
            return res;
        }

    }
}
