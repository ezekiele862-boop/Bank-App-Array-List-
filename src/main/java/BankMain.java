import org.example.Account;
import org.example.Bank;
import org.example.TransactionType;

import java.util.ArrayList;
import java.util.Arrays;

public class BankMain {
    public static void main(String[] args){
        Bank bank = new Bank();


        bank.setCreateAccount("sani","142536", 5000, TransactionType.SAVINGS ,"Successfully");
        bank.setCreateAccount("emma","1428936", 5600, TransactionType.CURRENT ,"Unsuccessfully");
        bank.setCreateAccount("john","1467283", 79700, TransactionType.CURRENT ,"Unsuccessfully");



        for (Account account : bank.getAccounts()){
            System.out.println("Name: "+ account.getName());
            System.out.println("Account num: "+ account.getAccountNumber());
            System.out.println("Balance: "+ account.getBalance());
            System.out.println("Transaction Type: "+ account.getType());
            System.out.println("Up date: "+ account.getUpdate());
            System.out.println();
        }

    }
}
