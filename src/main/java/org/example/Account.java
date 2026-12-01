package org.example;

public class Account {
    private String name;
    private String accountNumber;
    private double balance;
    private TransactionType type;
    private String update;

    public Account(String name, String accountNumber, double balance,String update) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.update=update;
    }
    public Account(){}



    public void setName(String name){ this.name=name; }
    public void setAccountNumber(String accountNumber){ this.accountNumber=accountNumber; }
    public void setBalance(double balance) {this.balance = balance;}
    public void setType(TransactionType type) {
        this.type = type;
    }
    public void setUpdate(String update) {
        this.update = update;
    }
    public String getName() {
        return name;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
    public TransactionType getType() {
        return type;
    }
    public String getUpdate() {
        return update;
    }

    public void deposit(double amount){
        if(amount <=0){
            System.out.println("Amount must be greater than zero");
        }
        balance += amount;
        System.out.println("Available  bal is: " + balance);

    }
    public void Withdrawal(double amount){
        if(amount <=0 || amount > balance){
            System.out.println("Amount must be greater than zero and amount must be greater than available balance");
        }
        balance-=amount;
        System.out.println("Available  bal is: " + balance);
    }

}
