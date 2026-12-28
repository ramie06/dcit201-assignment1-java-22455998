/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 3 - Polymorphism
 */
public class Intern extends Employee {
    public Intern(String name, String staffId) {
        super(name, staffId, 1200); // Fixed monthly stipend for interns
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}