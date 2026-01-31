package models;

// This class extends InventoryItem
public class LabEquipment extends InventoryItem {
    // Additional attributes
    private String labName;
    private String calibrationDate;

    // Constructor
    public LabEquipment(String id, String name, boolean isAvailable, String labName, String calibrationDate) {
        super(id, name, isAvailable);
        this.labName = labName;
        this.calibrationDate = calibrationDate;
    }

    // Implement abstract method
    @Override
    public String getItemType() {
        return "LabEquipment";
    }

    // Override toString
    @Override
    public String toString() {
        return "LabEquipment [id=" + getId() + ", name=" + getName() + ", isAvailable=" + isAvailable() + 
               ", labName=" + labName + ", calibrationDate=" + calibrationDate + "]";
    }

    // Getters and setters
    public String getLabName() {
        return labName;
    }

    public void setLabName(String labName) {
        this.labName = labName;
    }

    public String getCalibrationDate() {
        return calibrationDate;
    }

    public void setCalibrationDate(String calibrationDate) {
        this.calibrationDate = calibrationDate;
    }
}
