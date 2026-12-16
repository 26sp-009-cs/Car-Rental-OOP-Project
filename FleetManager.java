
package car.rental;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

// Aggregation (manages a collection of Vehicle and Rental objects)
public class FleetManager {
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final List<Rental> rentals = new ArrayList<>();
    private final String vehiclesFile = "vehicles_data.txt";
    private final String rentalsFile = "rentals_data.txt";

    public FleetManager() {
        loadData();
        if (vehicles.isEmpty()) {
            seedDefaultFleet();
        }
    }

    private void seedDefaultFleet() {
        vehicles.add(new Sedan("V101", "Toyota", "Corolla", 45.0, true));
        vehicles.add(new Sedan("V102", "Honda", "Civic", 55.0, true));
        vehicles.add(new SUV("V201", "Toyota", "Fortuner", 95.0, true));
        vehicles.add(new SUV("V202", "Hyundai", "Tucson", 75.0, false));
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        saveData();
    }

    // Method Overloading (Compile-time Polymorphism)
    public List<Vehicle> searchVehicles(boolean onlyAvailable) {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (!onlyAvailable || v.isAvailable()) {
                result.add(v);
            }
        }
        return result;
    }

    // Method Overloading (Compile-time Polymorphism)
    public List<Vehicle> searchVehicles(String category) {
        List<Vehicle> result = new ArrayList<>();
        for (Vehicle v : vehicles) {
            if (v.getCategory().equalsIgnoreCase(category)) {
                result.add(v);
            }
        }
        return result;
    }

    public Vehicle findVehicleById(String id) {
        for (Vehicle v : vehicles) {
            if (v.getVehicleId().equalsIgnoreCase(id)) {
                return v;
            }
        }
        return null;
    }

    public Rental rentVehicle(Customer customer, String vehicleId, int days, boolean insured)
            throws InvalidRentalException, VehicleUnavailableException {
        if (days <= 0) {
            throw new InvalidRentalException("Rental days must be at least 1.");
        }
        Vehicle vehicle = findVehicleById(vehicleId);
        if (vehicle == null) {
            throw new InvalidRentalException("No vehicle found with ID: " + vehicleId);
        }
        if (!vehicle.isAvailable()) {
            throw new VehicleUnavailableException("Vehicle " + vehicleId + " is currently unavailable.");
        }

        vehicle.setAvailable(false);
        Rental rental = new Rental(customer, vehicle, days, insured);
        rentals.add(rental);
        saveData();
        return rental;
    }

    public void returnVehicle(String bookingId, int lateDays) throws InvalidRentalException {
        if (lateDays < 0) {
            throw new InvalidRentalException("Late days cannot be negative.");
        }
        for (Rental r : rentals) {
            if (r.getBookingId().equalsIgnoreCase(bookingId) && r.isActive()) {
                r.completeRental(lateDays);
                saveData();
                return;
            }
        }
        throw new InvalidRentalException("Active booking not found for ID: " + bookingId);
    }

    public List<Rental> getRentals() {
        return rentals;
    }

    public void saveData() {
        try (PrintWriter vw = new PrintWriter(new FileWriter(vehiclesFile))) {
            for (Vehicle v : vehicles) {
                vw.println(v.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving vehicles: " + e.getMessage());
        }

        try (PrintWriter rw = new PrintWriter(new FileWriter(rentalsFile))) {
            for (Rental r : rentals) {
                rw.println(r.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving rentals: " + e.getMessage());
        }
    }

    private void loadData() {
        File vf = new File(vehiclesFile);
        if (vf.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(vf))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] p = line.split("\\|");
                    if (p.length >= 7) {
                        String type = p[0];
                        String id = p[1];
                        String brand = p[2];
                        String model = p[3];
                        double rate = Double.parseDouble(p[4]);
                        boolean avail = Boolean.parseBoolean(p[5]);
                        boolean extra = Boolean.parseBoolean(p[6]);

                        Vehicle v = type.equals("SUV")
                                ? new SUV(id, brand, model, rate, extra)
                                : new Sedan(id, brand, model, rate, extra);
                        v.setAvailable(avail);
                        vehicles.add(v);
                    }
                }
            } catch (IOException | NumberFormatException e) {
                System.out.println("Error loading vehicles: " + e.getMessage());
            }
        }
    }
}