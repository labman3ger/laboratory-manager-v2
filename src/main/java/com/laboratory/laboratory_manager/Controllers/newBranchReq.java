package com.laboratory.laboratory_manager.Controllers;

import java.math.BigDecimal;

public record newBranchReq(
        String branchName,
        BigDecimal profit
) {
}
