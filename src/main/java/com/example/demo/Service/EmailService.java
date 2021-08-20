package com.example.demo.Service;

import javax.servlet.http.HttpSession;

public interface EmailService {
    public boolean sendMimeMail( String email, HttpSession session);

    public boolean compareVerificationCode(String voCode, String voEmail, HttpSession session);
}
