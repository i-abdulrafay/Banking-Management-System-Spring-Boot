package com.abdul_rafay.bankingapp.exception;

public class InactiveAccountException extends BankingException {
    public InactiveAccountException(String accountNumber) {
        super("Account is inactive: " + accountNumber);
    }
}
