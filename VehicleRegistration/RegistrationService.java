public class RegistrationService {

    private static final double BASE_FEE = 1000.00;

    public double calculateRenewalFee(Vehicle vehicle, int currentYear) {
        int yearsExpired = currentYear - vehicle.getRegistrationYear();

        if (yearsExpired == 0) {
            return BASE_FEE;
        }

        return BASE_FEE + (yearsExpired * 250);
    }

    public void renewRegistration(Vehicle vehicle, int currentYear) {
        vehicle.updateRegistrationYear(currentYear);
    }

    public void printReceipt(Vehicle vehicle, double amountPaid) {
        System.out.println("\n--- VEHICLE REGISTRATION RECEIPT ---");
        System.out.println("Owner Name     : " + vehicle.getOwnerName());
        System.out.println("Plate Number   : " + vehicle.getPlateNumber());
        System.out.println("Vehicle Type  : " + vehicle.getVehicleType());
        System.out.println("Renewed Year  : " + vehicle.getRegistrationYear());
        System.out.println("Amount Paid   : PHP " + amountPaid);
        System.out.println("-----------------------------------");
    }
}
System.out.print("");;https://github.com/nikaironpaguntalan-ux/pres.git

