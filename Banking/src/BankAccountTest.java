import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

class BankAccountTest {

    @Test
    void deposit() {
    BankAccount account = new BankAccount("Supraja","Kotha",1000);
    double balance = account.deposit(200,true);
    assertEquals(1200,balance);
    }
    @Test
    void withdraw() {
        fail("Not implemented yet");
    }
    @Test
    void getBalance_deposit() {
        BankAccount account = new BankAccount("Supraja","Kotha",1000);
       account.deposit(300,true);
        assertEquals(1300,account.getBalance());
    }
    @Test
    void getBalance_withdrawl() {
        BankAccount account = new BankAccount("Supraja","Kotha",1000);
        account.deposit(300,true);
        assertEquals(1300,account.getBalance());
    }
}









