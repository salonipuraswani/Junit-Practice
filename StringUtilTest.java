import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.AfterEach;
public class StringUtilTest {
    StringUtil string;
    @BeforeEach
    public void setup(){
        string=new StringUtil();
        System.out.println("Initial Setup Done");
    }
    @Test
    public void testReverseForNonEmptyString(){
        assertEquals("dcba",string.reverse("abcd"));
    }
    @Test
    public void testReverseForPalindromes(){
        assertEquals("abba",string.reverse("abba"));
    }
    @Test
    public void testReverseForEmptyString(){
        assertEquals("",string.reverse(""));
    }
    @Test
    public void testReverseFOrNullString(){
        assertThrows(NullPointerException.class,()->{string.reverse(null);});
    }
    @Test
    public void testPalindromesForPalindromes(){
        assertTrue(string.isPalindrome("abba"));
        assertTrue(string.isPalindrome("level"));
        assertTrue(string.isPalindrome("121"));
    }
    @Test
    public void testPalindromeForNonPalindromes(){
        assertFalse(string.isPalindrome("abcd"));
        assertFalse(string.isPalindrome("123456"));
    }
    @Test
    public void testPalindromeForEmptyString(){
        assertTrue(string.isPalindrome(""));
    }
    @Test
    public void testPalindromeForNullString(){
        assertThrows(NullPointerException.class,()->{string.isPalindrome(null);});
    }
    @Test
    public void testCountVowels(){
        assertEquals(2,string.countVowels("cummins"));
        assertEquals(0,string.countVowels("bcdfjk"));
        assertEquals(3,string.countVowels("saniya"));
    }
    @Test
    public void countVowelsForEmptyString(){
        assertEquals(0,string.countVowels(""));
    }
    @Test
    public void countVowelsForNullString(){
        assertThrows(NullPointerException.class,()->{string.countVowels(null);});
    }
    @Test
    public void testToUppercase(){
        assertEquals("DEVOPS",string.toUpperCase("devops"));
        assertEquals("DEVOPS",string.toUpperCase("deVoPS"));
        assertEquals("DEVOPS",string.toUpperCase("DEVOPS"));
    }
    @Test
    public void testToUpperCaseForEmptyString(){
        assertEquals("",string.toUpperCase(""));
    }
    @Test
    public void testToUpperCaseForNullString(){
        assertThrows(NullPointerException.class,()->{string.toUpperCase(null);});
    }
    @Test
    public void testGetLength(){
        assertEquals(6,string.getLength("devops"));
    }
    @Test
    public void testGetLengthForEmptyString(){
        assertEquals(0,string.getLength(""));
    }
    @RepeatedTest(3)
    public void testRepeatedIsPalindrome(){
        assertTrue(string.isPalindrome("level"));
    }
    @AfterEach
    public void teardown(){
        System.out.println("test finished");
    }
}
