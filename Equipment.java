package models;

// This class extends InventoryItem
public class Equipment extends InventoryItem {
    // Additional attributes
    private String brand;
    private String assetId; // this is same as id? but assignment says add assetId
    private int warrantyMonths;
    private String category; // kept from Task 1

    // Constructor
    public Equipment(String id, String name, boolean isAvailable, String brand, String assetId, int warrantyMonths, String category) {
        super(id, name, isAvailable);
        this.brand = brand;
        this.assetId = assetId;
        this.warrantyMonths = warrantyMonths;
        this.category = category;
    }

    // Implement abstract method
    @Override
    public String getItemType() {
        return "Equipment";
    }

    // Override toString to include all info
    @Override
    public String toString() {
        return "Equipment [id=" + getId() + ", name=" + getName() + ", isAvailable=" + isAvailable() + 
               ", brand=" + brand + ", assetId=" + assetId + ", warrantyMonths=" + warrantyMonths + 
               ", category=" + category + "]";
    }

    // Getters and setters for new attributes
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    public void setWarrantyMonths(int warrantyMonths) {
        this.warrantyMonths = warrantyMonths;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // equals based on assetId
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Equipment other = (Equipment) obj;
        return assetId.equals(other.assetId);
    }
}