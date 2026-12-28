/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 3 - Polymorphism
 */
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("David Ankrah", "E001" , 5000);
        staff[1] = new HourlyEmployee("Fatima Ali","E002" , 20.0, 180);
        staff[2] = new CommissionEmployee("Kwame Mensah", "E003", 3000, 10000, 0.05);
        staff[3] = new Intern("Ama Boateng", "E004");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("\nTotal Payroll: GH¢ %.2f\n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%) for Fatima Ali: GH¢ %.2f\n", Payroll.calculateBonus(staff[1]));
        System.out.printf("Bonus (15%%) for Fatima Ali: GH¢ %.2f\n", Payroll.calculateBonus(staff[1], 15));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}