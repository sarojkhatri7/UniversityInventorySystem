package exceptions;

// Base custom exception
public class InventoryException extends Exception {
    // Constructor with message
    public InventoryException(String message) {
        super(message);
    }
}