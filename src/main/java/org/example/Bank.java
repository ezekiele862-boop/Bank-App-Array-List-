package org.example;

import java.util.ArrayList;

public class Bank {
    private String createAccount;
    private ArrayList<Account> accounts = new ArrayList<>();

    public Account setCreateAccount(String name, String accountNumber, double balance,TransactionType type, String update) {
        Account account = new Account();
            account.setName(name);
            account.setAccountNumber(accountNumber);
            account.setBalance(balance);
            account.setType(type);
            account.setUpdate(update);


            createAccount = name +"\t" + accountNumber +"\t" + balance +"\t" + type +"\t" + update;
            accounts.add(account);
            return account;
    }

    public ArrayList<Account> getAccounts(){
        return accounts;
    }

    public String getCreateAccount() {
        return createAccount;
    }








}
