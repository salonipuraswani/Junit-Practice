import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class StudentUtilTest {
    StudentUtil student = new StudentUtil();
    @Test
    public void testTotalMarks(){
        assertEquals(60,student.totalMarks(10,20,30));
        assertNotEquals(60,student.totalMarks(10,-20,30));
    }
    @Test
    public void testIsPassed(){
        assertTrue(student.isPassed(50));
        assertTrue(student.isPassed(40));
        assertFalse(student.isPassed(20));
        assertFalse(student.isPassed(0));
    }
    @Test
    public void testGrade(){
        assertEquals("A",student.grade(95));
        assertEquals("A",student.grade(90));
        assertEquals("B",student.grade(80));
        assertEquals("B",student.grade(75));
        assertEquals("C",student.grade(70));
        assertEquals("C",student.grade(60));
        assertEquals("D",student.grade(40));
        assertEquals("D",student.grade(45));
        assertEquals("F",student.grade(39));
        assertEquals("F",student.grade(20));
    }
    @Test
    public void testGetStudentName(){
        assertEquals("DevOps Student",student.getStudentName());
        assertNotEquals("Devops student",student.getStudentName());
    }
    @Test
    public void testDivide(){
        assertEquals(2,student.divide(20,10));
        assertEquals(0,student.divide(10,20));
        assertThrows(ArithmeticException.class,()->{student.divide(10,0);});
    }
}
