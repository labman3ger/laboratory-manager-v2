package com.laboratory.laboratory_manager.Services;

import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@Component
public class RequestValidations {
    private static final String EMAIL_PATTERN =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
    private static final Pattern pattern = Pattern.compile(EMAIL_PATTERN);

//    public boolean isValidEmail(String email) {
//        if(email == null || email.trim().isEmpty())
//            return false;
//        String trimEmail =  email.trim().toLowerCase();
//        if(trimEmail.length() > 250)
//            return false;
//        return pattern.matcher(email).matches();
//    }

    public boolean isValidPassword(String password) {
        if(password == null || password.trim().isEmpty() || password.length() < 8)
            return false;

        return true;

    }


    public boolean isValidUserName(String userName) {
        if(userName == null || userName.trim().isEmpty() || userName.length() < 3)
            return false;

        return true;

    }


}
