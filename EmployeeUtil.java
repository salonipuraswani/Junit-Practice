public class EmployeeUtil {

    public int calculateBonus(int salary) {
        if (salary > 50000) {
            return salary * 10 / 100;
        } else {
            return salary * 5 / 100;
        }
    }

    public boolean isEligibleForPromotion(int experience) {
        return experience > 5;
    }

    public String getDepartment(String role) {
        if (role.equals("Developer")) {
            return "IT";
        } else if (role.equals("HR")) {
            return "Human Resource";
        }
        return null;
    }

    public int divideWork(int tasks, int employees) {
        return tasks / employees;
    }

    public int calculateSalary(int base, int bonus) {
        return base - bonus;   
    }
}