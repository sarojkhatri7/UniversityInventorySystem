package exceptions;

// Subclass for staff not found
public class StaffMemberNotFoundException extends InventoryException {
    // Constructor
    public StaffMemberNotFoundException(String message) {
        super(message);
    }
}