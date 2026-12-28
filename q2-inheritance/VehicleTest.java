/*
Name: Rama Delali Afia Ati-Tay
Student ID: 22455998
Question: 2- Inheritance
 */
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[5];
        vehicles[0] = new Vehicle("GR-4764-24", 15, 10.0);
        vehicles[1] = new Trotro("GA-2916-23", 20, 5.0, "Legon - Circle");
        vehicles[2] = new Taxi("AR-9837-22", 8.0, true);
        vehicles[3] = new IntercityBus("AC-2974-21", 50, 20.0, "STC");
        vehicles[4] = new VipBus("VP-3574-20", 40, 30.0, "VIP", true);

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20km: GHS %.2f\n", v.calculateFare(20));
            System.out.println("-------------------------");
        }
    }
}