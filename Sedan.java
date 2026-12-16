
package car.rental;

// Inheritance
public class Sedan extends Vehicle {
    private boolean fuelEfficientBonus;

    public Sedan(String vehicleId, String brand, String model, double baseDailyRate, boolean fuelEfficientBonus) {
        super(vehicleId, brand, model, baseDailyRate);
        this.fuelEfficientBonus = fuelEfficientBonus;
    }

    public boolean isFuelEfficientBonus() {
        return fuelEfficientBonus;
    }

    @Override
    public String getCategory() {
        return "Sedan";
    }

    // Method Overriding (Runtime Polymorphism)
    @Override
    public double calculateRentalCost(int days) {
        double cost = getBaseDailyRate() * days;
        if (fuelEfficientBonus && days >= 3) {
            cost *= 0.90;
        }
        return cost;
    }

    // Method Overloading & Method Overriding
    @Override
    public double calculateRentalCost(int days, boolean includeInsurance) {
        double cost = calculateRentalCost(days);
        if (includeInsurance) {
            cost += days * 12.0;
        }
        return cost;
    }

    @Override
    public String toFileString() {
        return String.join("|", "SEDAN", getVehicleId(), getBrand(), getModel(),
                String.valueOf(getBaseDailyRate()), String.valueOf(isAvailable()),
                String.valueOf(fuelEfficientBonus));
    }
}