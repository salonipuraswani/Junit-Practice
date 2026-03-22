public class StudentUtil {

    public int totalMarks(int m1, int m2, int m3) {
        return m1 + m2 + m3;
    }

    public boolean isPassed(int marks) {
        return marks >= 40;
    }

    public String grade(int marks) {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 40) return "D";
        else return "F";
    }

    public String getStudentName() {
        return "DevOps Student";
    }

    public int divide(int a, int b) {
        return a / b;   // may throw ArithmeticException
    }
}