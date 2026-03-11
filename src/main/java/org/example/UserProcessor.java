package org.example;

public class UserProcessor {
    public String processEmail(String email) {
        if (email == null || !email.contains("@") || email.endsWith("@")) {
            throw new IllegalArgumentException("Định dạng email không hợp lệ");
        }
        if (!email.substring(email.indexOf("@")).contains(".")) {
            throw new IllegalArgumentException("Email thiếu tên miền hợp lệ");
        }

        return email.toLowerCase();
    }
}