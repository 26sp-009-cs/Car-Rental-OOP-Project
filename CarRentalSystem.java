
package car.rental;

import java.util.List;
import java.util.Scanner;

// Classes & Objects (Entry point / Console UI)
public class CarRentalSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FleetManager manager = new FleetManager();
        Admin admin = new Admin("A01", "System Admin", "Fleet Operations");

        boolean running = true;
        while (running) {
            System.out.println("\n=== CAR RENTAL SYSTEM (" + admin.getRole() + ": " + admin.getName() + ") ===");
            System.out.println("1. View All Vehicles");
            System.out.println("2. View Available Vehicles");
            System.out.println("3. Filter Vehicles by Category (Sedan/SUV)");
            System.out.println("4. Rent a Vehicle");
            System.out.println("5. Return a Vehicle");
            System.out.println("6. View All Rentals");
            System.out.println("7. Add New Vehicle (Admin)");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        List<Vehicle> all = manager.searchVehicles(false);
                        for (Vehicle v : all) {
                            System.out.println(v.getSummary());
                        }
                        break;
                    case "2":
                        List<Vehicle> avail = manager.searchVehicles(true);
                        for (Vehicle v : avail) {
                            System.out.println(v.getSummary());
                        }
                        break;
                    case "3":
                        System.out.print("Enter category (Sedan / SUV): ");
                        String cat = scanner.nextLine().trim();
                        List<Vehicle> filtered = manager.searchVehicles(cat);
                        if (filtered.isEmpty()) {
                            System.out.println("No vehicles found in category: " + cat);
                        } else {
                            for (Vehicle v : filtered) {
                                System.out.println(v.getSummary());
                            }
                        }
                        break;
                    case "4":
                        System.out.print("Customer ID: ");
                        String cid = scanner.nextLine().trim();
                        System.out.print("Customer Name: ");
                        String cname = scanner.nextLine().trim();
                        System.out.print("Driver License #: ");
                        String lic = scanner.nextLine().trim();
                        Customer customer = new Customer(cid, cname, lic);

                        System.out.print("Vehicle ID to rent: ");
                        String vid = scanner.nextLine().trim();
                        System.out.print("Number of rental days: ");
                        int days = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Include insurance? (true/false): ");
                        boolean insured = Boolean.parseBoolean(scanner.nextLine().trim());

                        Rental rental = manager.rentVehicle(customer, vid, days, insured);
                        System.out.println("Booking confirmed! " + rental);
                        break;
                    case "5":
                        System.out.print("Enter Booking ID (e.g., BK-1001): ");
                        String bid = scanner.nextLine().trim();
                        System.out.print("Enter late days (0 if on time): ");
                        int lateDays = Integer.parseInt(scanner.nextLine().trim());
                        manager.returnVehicle(bid, lateDays);
                        System.out.println("Vehicle returned successfully.");
                        break;
                    case "6":
                        if (manager.getRentals().isEmpty()) {
                            System.out.println("No rentals recorded yet.");
                        } else {
                            for (Rental r : manager.getRentals()) {
                                System.out.println(r);
                            }
                        }
                        break;
                    case "7":
                        System.out.print("Type (1 = Sedan, 2 = SUV): ");
                        String type = scanner.nextLine().trim();
                        System.out.print("Vehicle ID: ");
                        String id = scanner.nextLine().trim();
                        System.out.print("Brand: ");
                        String brand = scanner.nextLine().trim();
                        System.out.print("Model: ");
                        String modelName = scanner.nextLine().trim();
                        System.out.print("Base Daily Rate: ");
                        double rate = Double.parseDouble(scanner.nextLine().trim());

                        if (type.equals("2")) {
                            System.out.print("All-Wheel Drive? (true/false): ");
                            boolean awd = Boolean.parseBoolean(scanner.nextLine().trim());
                            manager.addVehicle(new SUV(id, brand, modelName, rate, awd));
                        } else {
                            System.out.print("Fuel-efficient multi-day bonus? (true/false): ");
                            boolean eco = Boolean.parseBoolean(scanner.nextLine().trim());
                            manager.addVehicle(new Sedan(id, brand, modelName, rate, eco));
                        }
                        System.out.println("Vehicle added to fleet!");
                        break;
                    case "0":
                        running = false;
                        System.out.println("Exiting Car Rental System. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Try again.");
                        break;
                }
            } catch (InvalidRentalException | VehicleUnavailableException e) {
                System.out.println("Rental Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Input Error: Please enter valid numbers where required.");
            }
        }
        scanner.close();
    }
}