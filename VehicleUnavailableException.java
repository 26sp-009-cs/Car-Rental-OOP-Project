
package car.rental;

// Custom Exception (Inheritance from Exception)
public class VehicleUnavailableException extends Exception {
    public VehicleUnavailableException(String message) {
        super(message);
    }
}