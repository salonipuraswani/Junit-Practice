import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
public class FactorialTest {
    @Test
    public void testCalculateFactorial(){
        Factorial factorial=new Factorial();
        assertEquals(1,factorial.calculateFactorial(1));
        assertEquals(1,factorial.calculateFactorial(0));
        assertEquals(120,factorial.calculateFactorial(5));
        assertNotEquals(4,factorial.calculateFactorial(4));
}
}
