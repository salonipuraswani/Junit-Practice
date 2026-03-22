import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
public class PrimeNumberTest {
    PrimeNumber number;
    @BeforeEach
    public void setup(){
        number=new PrimeNumber();
    }
    @Test
    public void testIsPrimeForPrimeNumbers(){
        assertTrue(number.isPrime(2));
        assertTrue(number.isPrime(3));
        assertTrue(number.isPrime(5));
        assertTrue(number.isPrime(13));
    }
    @Test
    public void testIsPrimeForEvenNonPrimeNumbers(){
        assertFalse(number.isPrime(4));
        assertFalse(number.isPrime(38));
    }
    @Test
    public void testIsPrimeForOddNonPrimeNumbers(){
        assertFalse(number.isPrime(25));
        assertFalse(number.isPrime(51));
    }
    @Test
    public void testIsPrimeFor01(){
        assertFalse(number.isPrime(0));
        assertFalse(number.isPrime(1));
    }
    @Test
    public void testIsPrimeForNegativeNumbers(){
        assertFalse(number.isPrime(-7));
        assertFalse(number.isPrime(-10));
    }
}
