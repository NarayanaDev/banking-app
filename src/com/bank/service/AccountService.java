package com.bank.service;

import com.bank.dao.AccountDAO;
import com.bank.model.Account;

public class AccountService {

    public Account getAccountByUserId(int userId) {
        return AccountDAO.getAccountByUserId(userId);
    }

    public Account getAccountByNumber(String accountNumber) {
        return AccountDAO.getAccountByNumber(accountNumber);
    }

    public boolean updateBalance(int accountId, java.math.BigDecimal newBalance) {
        return AccountDAO.updateBalance(accountId, newBalance);
    }
}
