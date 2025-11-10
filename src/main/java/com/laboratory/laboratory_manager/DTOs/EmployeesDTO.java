package com.laboratory.laboratory_manager.DTOs;

import com.laboratory.laboratory_manager.Data.Entities.BranchLocations;
import com.laboratory.laboratory_manager.Data.Entities.Employee;

public record EmployeesDTO(
        String username,
        String addedBy,
        String branch
) {
    public static EmployeesDTO fromEntity(Employee employee){
        var branchLocation = BranchLocations.fromId(employee.getBranch().getLocationId()).getArabicName();
        var addedBy = employee.getAddedBy().getUserName();

        return new EmployeesDTO(employee.getUserName(), addedBy, branchLocation);

    }
}
