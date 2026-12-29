public class Employee {
    private static final int CURRENT_YEAR = 2015;

    private final String name;
    private final double salary;
    private final int workHours;
    private final int hireYear;

    public Employee(String name, double salary, int workHours, int hireYear) {
        this.name = name;
        this.salary = salary;
        this.workHours = workHours;
        this.hireYear = hireYear;
    }

    public double getSalary() {
        return salary;
    }

    /** 3% tax on salaries above 1000 TL. */
    public double tax() {
        return salary > 1000 ? salary * 0.03 : 0.0;
    }

    /** 30 TL for every work hour above 40. */
    public double bonus() {
        int extraHours = workHours - 40;
        return extraHours > 0 ? 30 * extraHours : 0.0;
    }

    /** Raise based on years of service. */
    public double raiseSalary() {
        int years = CURRENT_YEAR - hireYear;
        if (years < 10) {
            return salary * 0.05;
        } else if (years < 20) {
            return salary * 0.10;
        }
        return salary * 0.15;
    }

    @Override
    public String toString() {
        return "Name: " + name
                + "\nSalary: " + salary
                + "\nWork Hours: " + workHours
                + "\nHire Date: " + hireYear
                + "\nTax: " + tax()
                + "\nBonus: " + bonus()
                + "\nRaise of Salary: " + raiseSalary();
    }
}