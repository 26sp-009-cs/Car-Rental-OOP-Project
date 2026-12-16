
package car.rental;

// Custom Exception (Inheritance from Exception)
public class InvalidRentalException extends Exception {
    public InvalidRentalException(String message) {
        super(message);
    }
}