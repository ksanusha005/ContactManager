package com.contactmanager.util;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class ValidationUtil {
    public static Map<String, String> validateContact(String name, String email, String phone) {
        Map<String, String> errors = new HashMap<>();

        if (name == null || name.trim().isEmpty()) {
            errors.put("name", "Name is required");
        } else if (name.trim().length() < 2 || name.trim().length() > 50) {
            errors.put("name", "Name must be between 2 and 50 characters");
        }

        if (email == null || email.trim().isEmpty()) {
            errors.put("email", "Email is required");
        } else if (!isValidEmail(email)) {
            errors.put("email", "Please enter a valid email address");
        }

        if (phone != null && !phone.trim().isEmpty()) {
            if (!Pattern.matches("\\d{10}", phone.trim())) {
                errors.put("phone", "Phone must be exactly 10 digits");
            }
        }
        return errors;
    }

    private static boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return Pattern.matches(emailRegex, email);
    }
}