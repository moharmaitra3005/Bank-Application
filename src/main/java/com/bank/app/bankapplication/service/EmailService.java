package com.bank.app.bankapplication.service;

import com.bank.app.bankapplication.dto.EmailDetails;

public interface EmailService {
    void sendEmailAlert(EmailDetails emailDetails);
}
