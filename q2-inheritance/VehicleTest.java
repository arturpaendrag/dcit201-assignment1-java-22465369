// Name: Midodzi Emmanuel Mawuli
// Student ID: 22465369
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GW-5678-24", 10.0, true),
            new IntercityBus("AS-9012-23", 45, 25.0, "STC"),
            new VipBus("GT-3456-25", 32, 30.0, "VIP Jeoun", true)
        };

        double tripKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | %.0f km Fare: GHS %.2f%n",
                    v.getDetails(), tripKm, v.calculateFare(tripKm));
        }
    }
}