/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 3 - Polymorphism
 */
public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0); // Monthly salary is not applicable for hourly employees
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        } else {
            return (hourlyRate * 160) + (hoursWorked - 160) * hourlyRate * 1.5; 
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
    public double getHoursWorked() {
        return hoursWorked;
    }
}