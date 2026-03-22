import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class EvenOddTest {
    @Test
    public void testisEven(){
        EvenOdd obj=new EvenOdd();
        assertTrue(obj.isEven(8));
        assertFalse(obj.isEven(9));
        assertTrue(obj.isEven(0));
        assertFalse(obj.isEven(1));
    }
}
