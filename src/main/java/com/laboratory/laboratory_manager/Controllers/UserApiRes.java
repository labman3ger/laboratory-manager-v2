package com.laboratory.laboratory_manager.Controllers;

import java.time.LocalDateTime;

public record UserApiRes(
        String userName,
        LocalDateTime addedAt,
        boolean success,
        String message
) {
    public static UserApiRes success(String userName, LocalDateTime addedAt) {
        return new UserApiRes(userName, addedAt, true, "Operation completed successfully");
    }

    // Error constructor - for error responses
    public static UserApiRes error(String errorMessage) {
        return new UserApiRes(null, null, false, errorMessage);
    }
}
