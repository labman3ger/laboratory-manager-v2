package com.laboratory.laboratory_manager.Data.Repositories;

import com.laboratory.laboratory_manager.Data.Entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee, Integer> {
    public Employee findByUserName(String username);
    public boolean existsByUserName(String username);
    public boolean existsById(int id);
    public int getBranchIdByUserName(String username);
}
