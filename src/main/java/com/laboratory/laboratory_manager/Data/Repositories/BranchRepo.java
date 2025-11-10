package com.laboratory.laboratory_manager.Data.Repositories;

import com.laboratory.laboratory_manager.Data.Entities.Branches;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchRepo extends JpaRepository<Branches, Integer> {

    public boolean existsByLocationId(Integer locationId);
    public Branches findByLocationId(Integer locationId);
    public int getLocationIdById(int branchId);
}
