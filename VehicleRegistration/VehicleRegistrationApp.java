import java.util.Scanner;

public class VehicleRegistrationApp {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=== Vehicle Registration Renewal System ===");

        System.out.print("Enter Owner Name: ");
        String ownerName = scanner.nextLine();

        System.out.print("Enter Plate Number: ");
        String plateNumber = scanner.nextLine();

        System.out.print("Enter Vehicle Type (Car/Motorcycle/Truck): ");
        String vehicleType = scanner.nextLine();

        System.out.print("Enter Last Registration Year: ");
        int registrationYear = scanner.nextInt();

        System.out.print("Enter Current Year: ");
        int currentYear = scanner.nextInt();

        Vehicle vehicle = new Vehicle(
                plateNumber,
                ownerName,
                vehicleType,
                registrationYear
        );

        RegistrationService service = new RegistrationService();

        double fee = service.calculateRenewalFee(vehicle, currentYear);

        System.out.println("\nRenewal Fee: PHP " + fee);
        System.out.print("Proceed with renewal? (yes/no): ");
        scanner.nextLine();
        String choice = scanner.nextLine();

        if (choice.equalsIgnoreCase("yes")) {
            service.renewRegistration(vehicle, currentYear);
            service.printReceipt(vehicle, fee);
            System.out.println("Registration successfully renewed!");
        } else {
            System.out.println("Renewal cancelled.");
        }

        scanner.close();
    }
}

