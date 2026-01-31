package exceptions;

// Subclass for unavailable equipment
public class EquipmentNotAvailableException extends InventoryException {
    // Constructor
    public EquipmentNotAvailableException(String message) {
        super(message);
    }
}