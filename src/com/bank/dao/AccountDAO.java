package com.bank.dao;

import com.bank.model.Account;
import com.bank.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.math.BigDecimal;

public class AccountDAO {

    public static Account getAccountByUserId(int userId) {
        String sql = "SELECT account_id, account_number, balance, account_type FROM accounts WHERE user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Account a = new Account();
                    a.setAccountId(rs.getInt("account_id"));
                    a.setUserId(userId);
                    a.setAccountNumber(rs.getString("account_number"));
                    a.setBalance(rs.getBigDecimal("balance"));
                    a.setAccountType(rs.getString("account_type"));
                    return a;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static Account getAccountByNumber(String accNumber) {
        String sql = "SELECT account_id, user_id, account_number, balance, account_type FROM accounts WHERE account_number=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, accNumber);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Account a = new Account();
                    a.setAccountId(rs.getInt("account_id"));
                    a.setUserId(rs.getInt("user_id"));
                    a.setAccountNumber(rs.getString("account_number"));
                    a.setBalance(rs.getBigDecimal("balance"));
                    a.setAccountType(rs.getString("account_type"));
                    return a;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean updateBalance(int accountId, BigDecimal newBalance) {
        String sql = "UPDATE accounts SET balance=? WHERE account_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setBigDecimal(1, newBalance);
            ps.setInt(2, accountId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean createAccount(int userId, String accountNumber, BigDecimal openingBalance, String accountType) {
        String sql = "INSERT INTO accounts (user_id, account_number, balance, account_type) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, accountNumber);
            ps.setBigDecimal(3, openingBalance);
            ps.setString(4, accountType);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // transfer funds atomically (simple implementation)
    public static boolean transferBetweenAccounts(int fromAccountId, String toAccountNumber, BigDecimal amount) {
        String selectSql = "SELECT account_id, balance FROM accounts WHERE account_id = ? FOR UPDATE";
        String selectTargetSql = "SELECT account_id, balance FROM accounts WHERE account_number = ? FOR UPDATE";
        String updateSql = "UPDATE accounts SET balance = ? WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection()) {
            try {
                con.setAutoCommit(false);

                // lock source
                java.math.BigDecimal fromBalance = null;
                try (PreparedStatement ps1 = con.prepareStatement(selectSql)) {
                    ps1.setInt(1, fromAccountId);
                    try (ResultSet rs = ps1.executeQuery()) {
                        if (rs.next()) {
                            fromBalance = rs.getBigDecimal("balance");
                        } else {
                            con.rollback();
                            return false;
                        }
                    }
                }

                // lock target
                Integer targetAccountId = null;
                java.math.BigDecimal toBalance = null;
                try (PreparedStatement ps2 = con.prepareStatement(selectTargetSql)) {
                    ps2.setString(1, toAccountNumber);
                    try (ResultSet rs2 = ps2.executeQuery()) {
                        if (rs2.next()) {
                            targetAccountId = rs2.getInt("account_id");
                            toBalance = rs2.getBigDecimal("balance");
                        } else {
                            con.rollback();
                            return false; // target not found
                        }
                    }
                }

                if (fromBalance.compareTo(amount) < 0) {
                    con.rollback();
                    return false; // insufficient funds
                }

                // update from
                try (PreparedStatement ps3 = con.prepareStatement(updateSql)) {
                    ps3.setBigDecimal(1, fromBalance.subtract(amount));
                    ps3.setInt(2, fromAccountId);
                    ps3.executeUpdate();
                }

                // update to
                try (PreparedStatement ps4 = con.prepareStatement(updateSql)) {
                    ps4.setBigDecimal(1, toBalance.add(amount));
                    ps4.setInt(2, targetAccountId);
                    ps4.executeUpdate();
                }

                con.commit();
                return true;
            } catch (Exception ex) {
                ex.printStackTrace();
                con.rollback();
                return false;
            } finally {
                con.setAutoCommit(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
