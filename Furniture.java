package models;

// This class extends InventoryItem
public class Furniture extends InventoryItem {
    // Additional attributes
    private String roomNumber;
    private String material;

    // Constructor
    public Furniture(String id, String name, boolean isAvailable, String roomNumber, String material) {
        super(id, name, isAvailable);
        this.roomNumber = roomNumber;
        this.material = material;
    }

    // Implement abstract method
    @Override
    public String getItemType() {
        return "Furniture";
    }

    // Override toString
    @Override
    public String toString() {
        return "Furniture [id=" + getId() + ", name=" + getName() + ", isAvailable=" + isAvailable() + 
               ", roomNumber=" + roomNumber + ", material=" + material + "]";
    }

    // Getters and setters
    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }
}