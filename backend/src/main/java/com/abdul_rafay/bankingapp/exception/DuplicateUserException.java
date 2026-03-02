package com.abdul_rafay.bankingapp.exception;

public class DuplicateUserException extends BankingException {
    public DuplicateUserException(String cnic) {
        super("User already exists with CNIC: " + cnic);
    }
}
