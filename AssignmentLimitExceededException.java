package exceptions;

// Subclass for assignment limit
public class AssignmentLimitExceededException extends InventoryException {
    // Constructor
    public AssignmentLimitExceededException(String message) {
        super(message);
    }
}