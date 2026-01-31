package managers;

import models.*;

// This class generates reports using loops
public class InventoryReports {
    // generateInventoryReport with for loop
    public void generateInventoryReport(InventoryManager manager) {
        System.out.println("Inventory Report:");
        for (int i = 0; i < manager.getItemCount(); i++) {
            System.out.println(manager.getInventory()[i] + " Status: " + (manager.getInventory()[i].isAvailable() ? "Available" : "Assigned"));
        }
    }

    // findExpiredWarranties with while loop
    public void findExpiredWarranties(InventoryManager manager) {
        System.out.println("Expired Warranties:");
        int i = 0;
        while (i < manager.getItemCount()) {
            if (manager.getInventory()[i] instanceof Equipment && ((Equipment) manager.getInventory()[i]).getWarrantyMonths() == 0) {
                System.out.println(manager.getInventory()[i]);
            }
            i++;
        }
    }

    // displayAssignmentsByDepartment with enhanced for loop
    public void displayAssignmentsByDepartment(InventoryManager manager) {
        System.out.println("Assignments by Department:");
        for (StaffMember s : manager.getStaff()) {
            if (s != null) { // skip nulls
                System.out.println("Department: " + s.getDepartment());
                System.out.println("Staff: " + s.getName() + ", Assigned: " + s.getAssignedEquipmentCount());
            }
        }
    }

    // calculateUtilisationRate with nested loops
    public double calculateUtilisationRate(InventoryManager manager) {
        int totalEquipment = 0;
        int assigned = 0;
        // outer loop for items
        for (int i = 0; i < manager.getItemCount(); i++) {
            if (manager.getInventory()[i] instanceof Equipment) {
                totalEquipment++;
                // inner check if assigned
                if (!manager.getInventory()[i].isAvailable()) {
                    assigned++;
                }
            }
        }
        if (totalEquipment == 0) return 0;
        return (assigned * 100.0) / totalEquipment;
    }

    // generateMaintenanceSchedule with do-while
    public void generateMaintenanceSchedule(InventoryManager manager) {
        System.out.println("Maintenance Schedule (items with <6 months warranty):");
        int i = 0;
        do {
            if (i < manager.getItemCount() && manager.getInventory()[i] instanceof Equipment) {
                int months = ((Equipment) manager.getInventory()[i]).getWarrantyMonths();
                if (months < 6) {
                    System.out.println(manager.getInventory()[i]);
                }
            }
            i++;
        } while (i < manager.getItemCount());
    }
}