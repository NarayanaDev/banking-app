package com.bank.service;

import java.math.BigDecimal;
import java.util.List;

import com.bank.dao.TransactionDAO;
import com.bank.dao.AccountDAO;
import com.bank.model.Account;
import com.bank.model.Transaction;

public class TransactionService {

    public boolean deposit(Account acc, BigDecimal amount, String desc) {
        BigDecimal newBal = acc.getBalance().add(amount);
        boolean updated = AccountDAO.updateBalance(acc.getAccountId(), newBal);

        if (updated) {
            TransactionDAO.addTransaction(acc.getAccountId(), "DEPOSIT", amount, desc);
        }
        return updated;
    }

    public boolean withdraw(Account acc, BigDecimal amount, String desc) {
        if (acc.getBalance().compareTo(amount) < 0) return false;

        BigDecimal newBal = acc.getBalance().subtract(amount);
        boolean updated = AccountDAO.updateBalance(acc.getAccountId(), newBal);

        if (updated) {
            TransactionDAO.addTransaction(acc.getAccountId(), "WITHDRAW", amount, desc);
        }
        return updated;
    }

    public boolean transfer(Account sender, String targetAccNo, BigDecimal amount) {
        Account receiver = AccountDAO.getAccountByNumber(targetAccNo);
        if (receiver == null) return false;

        if (sender.getBalance().compareTo(amount) < 0) return false;

        // deduct from sender
        BigDecimal senderNew = sender.getBalance().subtract(amount);
        boolean senderUpdated = AccountDAO.updateBalance(sender.getAccountId(), senderNew);

        // add to receiver
        BigDecimal receiverNew = receiver.getBalance().add(amount);
        boolean receiverUpdated = AccountDAO.updateBalance(receiver.getAccountId(), receiverNew);

        if (senderUpdated && receiverUpdated) {
            // log transactions
            TransactionDAO.addTransaction(sender.getAccountId(), "TRANSFER_OUT", amount, "To " + targetAccNo);
            TransactionDAO.addTransaction(receiver.getAccountId(), "TRANSFER_IN", amount, "From " + sender.getAccountNumber());
            return true;
        }
        return false;
    }

    public List<Transaction> getTransactions(int accountId) {
        return TransactionDAO.getTransactionsByAccount(accountId);
    }
}
