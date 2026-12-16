
package car.rental;

// Abstraction (Abstract Class)
public abstract class Vehicle implements Rentable {
    // Encapsulation (private fields)
    private final String vehicleId;
    private String brand;
    private String model;
    private double baseDailyRate;
    private boolean available;
    private static int totalVehiclesCreated = 0;

    public Vehicle(String vehicleId, String brand, String model, double baseDailyRate) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.baseDailyRate = baseDailyRate;
        this.available = true;
        totalVehiclesCreated++;
    }

    public Vehicle(String vehicleId, String brand, String model) {
        this(vehicleId, brand, model, 50.0);
    }

    // Encapsulation (public getters & setters)
    public String getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public double getBaseDailyRate() {
        return baseDailyRate;
    }

    public void setBaseDailyRate(double baseDailyRate) {
        if (baseDailyRate > 0) {
            this.baseDailyRate = baseDailyRate;
        }
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public static int getTotalVehiclesCreated() {
        return totalVehiclesCreated;
    }

    public abstract String getCategory();

    public abstract String toFileString();

    public String getSummary() {
        return String.format("[%s] %s - %s %s ($%.2f/day) | %s",
                vehicleId, getCategory(), brand, model, baseDailyRate,
                available ? "Available" : "Rented");
    }
}