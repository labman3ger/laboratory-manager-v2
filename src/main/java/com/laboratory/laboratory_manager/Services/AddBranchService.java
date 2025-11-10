package com.laboratory.laboratory_manager.Services;

import com.laboratory.laboratory_manager.Data.Entities.Branches;
import com.laboratory.laboratory_manager.Data.Repositories.BranchRepo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class AddBranchService {
    private final BranchRepo _branchRepo;
    public AddBranchService(BranchRepo branchRepo){
        this._branchRepo = branchRepo;
    }

    public Map<String,Object> NewBranch(int locationId, BigDecimal profit){
        Map<String,Object> res = new HashMap<>();
        try {
            Branches branch = Branches.builder()
                    .locationId(locationId)
                    .profit(profit)
                    .addedAt(LocalDateTime.now())
                    .build();
            _branchRepo.save(branch);
            res.put("success",true);
            res.put("message","Branch has been added successfully");
            return res;
        }
        catch(Exception e){
            res.put("success",false);
            res.put("message",e.getMessage());
            return res;
        }
    }

}
