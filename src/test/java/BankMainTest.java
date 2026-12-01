import org.example.Account;
import org.example.TransactionType;
import org.junit.jupiter.api.Test;

import static org.example.TransactionType.SAVINGS;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BankMainTest {
    @Test
    void shouldCreateAccount() {
        Account account = new Account("emma", "Acc001", 2345.56,"Success");
        account.setType(SAVINGS);
        assertEquals("emma",account.getName());
        assertEquals("Acc001", account.getAccountNumber());
        assertEquals(2345.56, account.getBalance());
        assertEquals("Success", account.getUpdate());
    }
    @Test
    void shouldDepositmoney(){
        Account account = new Account("emma", "Acc001", 2345.56, "Success");
        account.setType(SAVINGS);
        account.deposit(10000);
        assertEquals(12345.56,account.getBalance());

   }
   @Test
    void shouldWithdrawMoney(){
        Account account = new Account("emma", "Acc001", 2345.56, "Success");
        account.setType(SAVINGS);
        account.Withdrawal(1000);
        assertEquals(1345.56, account.getBalance());
   }

}