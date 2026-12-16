
package car.rental;

// Abstraction (Interface)
public interface Rentable {
    double calculateRentalCost(int days);
    // Method Overloading (Compile-time Polymorphism)
    double calculateRentalCost(int days, boolean includeInsurance);
    boolean isAvailable();
}