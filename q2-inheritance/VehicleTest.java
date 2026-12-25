// Charles Sackey, 22454158, Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 300.0, "Circle - Madina"),
            new Taxi("GT-2222-20", 360.0, true),
            new IntercityBus("GR-3000-50", 50, 280.0, "STC"),
            new VipBus("GR-9000-45", 45, 280.0, "VIP Transport", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20.0));
        }
    }
}
