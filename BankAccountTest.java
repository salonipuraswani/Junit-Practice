import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;

public class BankAccountTest {
    BankAccount account;
    @BeforeEach
    public void setup() {
        System.out.println("Setting up before each test...");
        account=new BankAccount();
    }
    @Test
    public void testDeposit(){
        assertEquals(Math.addExact(1000,300),account.deposit(1000,300));
        assertNotEquals(1000,account.deposit(2000,1000));
    }
    @Test
    public void testWithdrawForValidBalance(){
        //balance>amount to be withdrawn
        assertEquals(200,account.withdraw(1000,800));
    }
    @Test
    public void testWithdrawForInsufficientBalance(){
        //balance<amount to be withdrawn
        assertThrows(IllegalArgumentException.class, () -> {account.withdraw(1000,1200);});
    }
    @Test
    public void testIsMinimumBalanceForValidBalance(){
        assertTrue(account.isMinimumBalance(1500));
    }
    @Test
    public void testIsMinimumBalanceForBoundryCondition(){
        assertTrue(account.isMinimumBalance(1000));
    }
    @Test
    public void testIsMinimumBalanceForInvalidBalance(){
        assertFalse(account.isMinimumBalance(900));
    }
    @Test
    public void testGetAccountHolder(){
        assertEquals("John",account.getAccountHolder());
        assertNotNull(account.getAccountHolder());
    }
    @Test
    public void testDivideBalanceForValidValues(){
        assertEquals(3,account.divideBalance(6000,2000));
    }
    @Test
    public void testDivideForInvalidValues(){
        assertThrows(ArithmeticException.class, () -> {account.divideBalance(2000,0 );});
    }
    @AfterEach
    public void teardown(){
        System.out.println("test completed");
    }
} 
