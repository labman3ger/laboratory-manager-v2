package com.laboratory.laboratory_manager.Data.Repositories;

import com.laboratory.laboratory_manager.Data.Entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepo extends JpaRepository<Admin, Integer> {
    public boolean existsByUserName(String username);
    public Admin findByUserName(String username);
}
