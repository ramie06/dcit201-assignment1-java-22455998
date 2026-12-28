/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 3 - Polymorphism
 */
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10; // 10% bonus
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100); // Custom percentage bonus
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " is an Hourly Employee who worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return e.getName() + " is a Commission Employee with total sales of GH¢ " + c.getSalesTotal() + ".";
        } else if (e instanceof Intern) {
            return e.getName() + " is an Intern on a fixed amount of GH¢ 1200.";
        } else {
            return e.getName() + " is a Salaried Employee.";
        }
    }
}