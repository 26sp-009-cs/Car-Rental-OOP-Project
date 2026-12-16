
package car.rental;

// Inheritance
public class SUV extends Vehicle {
    private boolean allWheelDrive;

    public SUV(String vehicleId, String brand, String model, double baseDailyRate, boolean allWheelDrive) {
        super(vehicleId, brand, model, baseDailyRate);
        this.allWheelDrive = allWheelDrive;
    }

    public boolean isAllWheelDrive() {
        return allWheelDrive;
    }

    @Override
    public String getCategory() {
        return "SUV";
    }

    // Method Overriding (Runtime Polymorphism)
    @Override
    public double calculateRentalCost(int days) {
        double awdFee = allWheelDrive ? 15.0 * days : 0.0;
        return (getBaseDailyRate() * days) + awdFee;
    }

    // Method Overloading & Method Overriding
    @Override
    public double calculateRentalCost(int days, boolean includeInsurance) {
        double cost = calculateRentalCost(days);
        if (includeInsurance) {
            cost += days * 20.0;
        }
        return cost;
    }

    @Override
    public String toFileString() {
        return String.join("|", "SUV", getVehicleId(), getBrand(), getModel(),
                String.valueOf(getBaseDailyRate()), String.valueOf(isAvailable()),
                String.valueOf(allWheelDrive));
    }
}