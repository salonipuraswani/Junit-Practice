import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class EmployeeUtilTest {
    EmployeeUtil employee;
    @BeforeEach
    public void setup(){
        System.out.println("Setting up!");
        employee=new EmployeeUtil();
    }
    @Test
    public void testCalculateBonusForHigherSalary(){
        assertEquals(6000,employee.calculateBonus(60000));
    }
    @Test
    public void testCalculateBonusForBoundrySalary(){
        assertEquals(2500,employee.calculateBonus(50000));
    }
    @Test
    public void testCalculateBonusForLowerSalary(){
        assertEquals(1250,employee.calculateBonus(25000));
    }
    @Test
    public void testIsEligibleForPromotion(){
        assertTrue(employee.isEligibleForPromotion(10));
        assertTrue(employee.isEligibleForPromotion(6));
        assertFalse(employee.isEligibleForPromotion(5));
        assertFalse(employee.isEligibleForPromotion(3));
    }
    @Test
    public void testGetDepartment(){
        assertEquals("IT",employee.getDepartment("Developer"));
        assertEquals("Human Resource",employee.getDepartment("HR"));
        assertNull(employee.getDepartment("abcd"));
        assertNull(employee.getDepartment("Human Resource"));
        assertThrows(NullPointerException.class,()->{employee.getDepartment(null);});
    }
    @Test
    public void testDivideWorkValidEmployees(){
        assertEquals(2,employee.divideWork(10,5));
    }
    @Test
    public void testDivideWorkInvalidEmployees(){
        assertThrows(ArithmeticException.class,()->{employee.divideWork(5,0);});
    }
    @Test
    public void testCalculateSalary(){
        assertEquals(66000,employee.calculateSalary(60000,6000 ));
    }
    @AfterEach
    public void teardown(){
        System.out.println("test completed!");
    }
}
