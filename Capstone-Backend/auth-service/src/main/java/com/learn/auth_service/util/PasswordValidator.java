package com.learn.auth_service.util;

import java.util.regex.Pattern;

public class PasswordValidator {

    // at least 1 letter, 1 number, 1 special char, min 6 chars
    private static final String PASSWORD_REGEX =
            "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&])[A-Za-z\\d@$!%*#?&]{6,}$";

    private static final Pattern pattern = Pattern.compile(PASSWORD_REGEX);

    public static boolean isValid(String password) {
        return pattern.matcher(password).matches();
    }
}