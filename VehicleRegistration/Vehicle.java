public class Vehicle {
    private String plateNumber;
    private String ownerName;
    private String vehicleType;
    private int registrationYear;

    public Vehicle(String plateNumber, String ownerName, String vehicleType, int registrationYear) {
        this.plateNumber = plateNumber;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.registrationYear = registrationYear;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int getRegistrationYear() {
        return registrationYear;
    }

    public void updateRegistrationYear(int newYear) {
        this.registrationYear = newYear;
    }
}
