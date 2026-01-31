package managers;

import models.*;
import exceptions.*;

// This class manages inventory operations
public class InventoryManager {
    private InventoryItem[] inventory = new InventoryItem[100]; // array for items
    private int itemCount = 0;
    private StaffMember[] staff = new StaffMember[50]; // array for staff
    private int staffCount = 0;

    // Method to add a new item
    public void addItem(InventoryItem item) {
        if (itemCount < 100) {
            inventory[itemCount] = item;
            itemCount++;
        }
    }

    // Method to add a new staff
    public void addStaff(StaffMember member) {
        if (staffCount < 50) {
            staff[staffCount] = member;
            staffCount++;
        }
    }

    // assignEquipment method with if-else
    public void assignEquipment(StaffMember staff, Equipment equipment) throws InventoryException {
        if (!equipment.isAvailable()) {
            throw new EquipmentNotAvailableException("Equipment is not available.");
        }
        if (staff.getAssignedEquipmentCount() >= 5) {
            throw new AssignmentLimitExceededException("Assignment limit exceeded.");
        }
        staff.addAssignedEquipment(equipment);
        equipment.setAvailable(false);
    }

    // returnEquipment method
    public void returnEquipment(StaffMember staff, String assetId) throws InventoryException {
        staff.removeAssignedEquipment(assetId);
        // find equipment and update availability
        for (int i = 0; i < itemCount; i++) {
            if (inventory[i] instanceof Equipment && ((Equipment) inventory[i]).getAssetId().equals(assetId)) {
                inventory[i].setAvailable(true);
                return;
            }
        }
        throw new InventoryException("Equipment not found in inventory.");
    }

    // calculateMaintenanceFee with switch
    public double calculateMaintenanceFee(Equipment equipment, int daysOverdue) {
        double feePerDay = 0;
        switch (equipment.getCategory()) {
            case "Computer":
                feePerDay = 10.0;
                break;
            case "Lab":
                feePerDay = 20.0;
                break;
            default:
                feePerDay = 5.0;
                break;
        }
        return feePerDay * daysOverdue;
    }

    // Overloaded searchEquipment by name
    public InventoryItem searchEquipment(String name) {
        for (int i = 0; i < itemCount; i++) {
            if (inventory[i].getName().equals(name)) {
                return inventory[i];
            }
        }
        return null;
    }

    // Overloaded searchEquipment by category and availableOnly
    public InventoryItem searchEquipment(String category, boolean availableOnly) {
        for (int i = 0; i < itemCount; i++) {
            if (inventory[i] instanceof Equipment && ((Equipment) inventory[i]).getCategory().equals(category)) {
                if (!availableOnly || inventory[i].isAvailable()) {
                    return inventory[i]; // return first match
                }
            }
        }
        return null;
    }

    // Overloaded searchEquipment by warranty range
    public InventoryItem searchEquipment(int minWarranty, int maxWarranty) {
        for (int i = 0; i < itemCount; i++) {
            if (inventory[i] instanceof Equipment) {
                int months = ((Equipment) inventory[i]).getWarrantyMonths();
                if (months >= minWarranty && months <= maxWarranty) {
                    return inventory[i]; // return first match
                }
            }
        }
        return null;
    }

    // validateAssignment with nested if-else
    public void validateAssignment(StaffMember staff, Equipment equipment) throws InventoryException {
        if (staff == null) {
            throw new StaffMemberNotFoundException("Staff not found.");
        } else {
            if (equipment == null) {
                throw new InventoryException("Equipment not found.");
            } else {
                if (!equipment.isAvailable()) {
                    throw new EquipmentNotAvailableException("Equipment not available.");
                } else {
                    if (staff.getAssignedEquipmentCount() >= 5) {
                        throw new AssignmentLimitExceededException("Limit exceeded.");
                    }
                }
            }
        }
    }

    // Getters for arrays (for reports)
    public InventoryItem[] getInventory() {
        return inventory;
    }

    public int getItemCount() {
        return itemCount;
    }

    public StaffMember[] getStaff() {
        return staff;
    }

    public int getStaffCount() {
        return staffCount;
    }
}