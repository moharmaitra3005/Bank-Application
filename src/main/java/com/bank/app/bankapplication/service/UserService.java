package com.bank.app.bankapplication.service;

import com.bank.app.bankapplication.dto.BankResponse;
import com.bank.app.bankapplication.dto.CreditDebitRequest;
import com.bank.app.bankapplication.dto.EnquiryRequest;
import com.bank.app.bankapplication.dto.UserRequest;

public interface UserService {
    BankResponse createAccount(UserRequest userRequest);
    BankResponse balanceEnquiry(EnquiryRequest request);
    String nameEnquiry(EnquiryRequest request);
    BankResponse creditAccount(CreditDebitRequest request);
    BankResponse debitAccount(CreditDebitRequest request);
}
