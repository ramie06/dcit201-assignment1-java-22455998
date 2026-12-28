/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 2- Inheritance
 */
public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }
    
    public final String getRegistrationNumber() {
        return registrationNumber;
    }
    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        return baseFare + (km * RATE_PER_KM);
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}
