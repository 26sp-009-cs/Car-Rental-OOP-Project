
package car.rental;

// Inheritance
public class Admin extends User {
    private String department;

    public Admin(String userId, String name, String department) {
        super(userId, name);
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    // Method Overriding
    @Override
    public String getRole() {
        return "Admin";
    }
}