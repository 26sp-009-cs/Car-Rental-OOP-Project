
package car.rental;

// Encapsulation & Association (links Customer and Vehicle)
public class Rental {
    private static int bookingCounter = 1000;
    private final String bookingId;
    private final Customer customer;
    private final Vehicle vehicle;
    private final int rentalDays;
    private final boolean insured;
    private final double totalCost;
    private boolean active;

    public Rental(Customer customer, Vehicle vehicle, int rentalDays, boolean insured) {
        this.bookingId = "BK-" + (++bookingCounter);
        this.customer = customer;
        this.vehicle = vehicle;
        this.rentalDays = rentalDays;
        this.insured = insured;
        this.totalCost = vehicle.calculateRentalCost(rentalDays, insured);
        this.active = true;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public boolean isActive() {
        return active;
    }

    public void completeRental(int lateDays) {
        this.active = false;
        this.vehicle.setAvailable(true);
        if (lateDays > 0) {
            double lateFee = lateDays * 25.0;
            System.out.printf("Late return detected (%d day(s)). Late fee: $%.2f%n", lateDays, lateFee);
        }
    }

    public String toFileString() {
        return String.join("|", bookingId, customer.getUserId(), customer.getName(),
                customer.getLicenseNumber(), vehicle.getVehicleId(),
                String.valueOf(rentalDays), String.valueOf(insured),
                String.valueOf(totalCost), String.valueOf(active));
    }

    // Method Overriding
    @Override
    public String toString() {
        return String.format("[%s] Customer: %s | Vehicle: %s (%s) | Days: %d | Insured: %s | Total: $%.2f | Status: %s",
                bookingId, customer.getName(), vehicle.getVehicleId(), vehicle.getModel(),
                rentalDays, insured ? "Yes" : "No", totalCost, active ? "Active" : "Returned");
    }
}