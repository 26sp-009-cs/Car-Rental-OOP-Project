
package car.rental;

// Inheritance
public class Customer extends User {
    private String licenseNumber;

    public Customer(String userId, String name, String licenseNumber) {
        super(userId, name);
        this.licenseNumber = licenseNumber;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    // Method Overriding
    @Override
    public String getRole() {
        return "Customer";
    }
}