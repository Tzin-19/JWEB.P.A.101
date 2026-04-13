package com.cms.util;

/**
 * Server-side validation (Java) theo yêu cầu bài tập.
 * Client-side validation được thực hiện bằng JavaScript trong JSP.
 */
public class ValidationUtil {

    public static boolean isNullOrEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }

    public static boolean isValidUsername(String username) {
        // 4-50 ký tự, chỉ chữ cái, số, dấu gạch dưới
        return username != null && username.matches("^[a-zA-Z0-9_]{4,50}$");
    }

    public static boolean isValidPassword(String password) {
        // Tối thiểu 6 ký tự
        return password != null && password.length() >= 6;
    }

    public static boolean isValidPhone(String phone) {
        return phone == null || phone.isEmpty() || phone.matches("^[0-9+\\-\\s]{7,20}$");
    }
}
