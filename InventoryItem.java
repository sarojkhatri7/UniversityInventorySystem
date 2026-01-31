package models;

// Abstract base class for inventory items
public abstract class InventoryItem {
    // Attributes
    private String id;
    private String name;
    private boolean isAvailable;

    // Constructor
    public InventoryItem(String id, String name, boolean isAvailable) {
        this.id = id;
        this.name = name;
        this.isAvailable = isAvailable;
    }

    // Abstract method
    public abstract String getItemType();

    // Getter for id
    public String getId() {
        return id;
    }

    // Setter for id
    public void setId(String id) {
        this.id = id;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for isAvailable
    public boolean isAvailable() {
        return isAvailable;
    }

    // Setter for isAvailable
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // toString method
    @Override
    public String toString() {
        return "InventoryItem [id=" + id + ", name=" + name + ", isAvailable=" + isAvailable + "]";
    }
}