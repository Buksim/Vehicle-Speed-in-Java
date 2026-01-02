import java.util.Scanner;

public class VehicleSpeed {

    public static void main(String[] args) {

        Scanner Scanner = new Scanner(System.in);

        // Input Gear
        System.out.print("Enter current gear (0 to 5): ");
        int Gear = Scanner.nextInt();

        // Input brake status
        System.out.print("Is brake applied? (true/false): ");
        boolean BrakeApplied = Scanner.nextBoolean();
        int Speed;

        // Speed based on gear
        if (Gear == 0) {
            Speed = 0;
        } else if (Gear == 1) {
            Speed = 20;
        } else if (Gear == 2) {
            Speed = 40;
        } else if (Gear == 3) {
            Speed = 60;
        } else if (Gear == 4) {
            Speed = 80;
        } else if (Gear == 5) {
            Speed = 100;
        } else {
            System.out.println("Invalid gear entered!");
            Scanner.close();
            return;
        }

        // Reduce speed if brake is applied
        if (BrakeApplied) {
            Speed = Speed - 20;
            if (Speed < 0) {
                Speed = 0;
            }
        }

        // Display speed
        System.out.println("Vehicle Speed: " + Speed + " km/h");

        Scanner.close();
    }
}
