package com.abdul_rafay.bankingapp.exception;

public class AuthenticationFailedException extends BankingException {
    public AuthenticationFailedException() {
        super("Invalid CNIC or password");
    }
}
