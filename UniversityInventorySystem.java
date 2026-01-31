import java.util.Scanner;
import models.*;
import managers.*;
import exceptions.*;

// Main application class
public class UniversityInventorySystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();
        InventoryReports reports = new InventoryReports();
        boolean exit = false;

        // Simple menu loop
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add new equipment");
            System.out.println("2. Register new staff member");
            System.out.println("3. Assign equipment to staff");
            System.out.println("4. Return equipment");
            System.out.println("5. Search inventory");
            System.out.println("6. Generate reports");
            System.out.println("7. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear line

            try {
                switch (choice) {
                    case 1:
                        // Add equipment (polymorphism: add as InventoryItem)
                        System.out.print("ID: ");
                        String id = scanner.nextLine();
                        System.out.print("Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Brand: ");
                        String brand = scanner.nextLine();
                        System.out.print("Asset ID: ");
                        String assetId = scanner.nextLine();
                        System.out.print("Warranty Months: ");
                        int warranty = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Category: ");
                        String category = scanner.nextLine();
                        Equipment eq = new Equipment(id, name, true, brand, assetId, warranty, category);
                        manager.addItem(eq);
                        break;
                    case 2:
                        // Add staff
                        System.out.print("Staff ID: ");
                        int staffId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Name: ");
                        String sName = scanner.nextLine();
                        System.out.print("Email: ");
                        String email = scanner.nextLine();
                        System.out.print("Department: ");
                        String dept = scanner.nextLine();
                        StaffMember staff = new StaffMember(staffId, sName, email, dept);
                        manager.addStaff(staff);
                        break;
                    case 3:
                        // Assign
                        System.out.print("Staff ID: ");
                        int sId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Equipment Asset ID: ");
                        String aId = scanner.nextLine();
                        StaffMember selectedStaff = null;
                        for (int i = 0; i < manager.getStaffCount(); i++) {
                            if (manager.getStaff()[i].getStaffId() == sId) {
                                selectedStaff = manager.getStaff()[i];
                            }
                        }
                        Equipment selectedEq = null;
                        for (int i = 0; i < manager.getItemCount(); i++) {
                            if (manager.getInventory()[i] instanceof Equipment && ((Equipment) manager.getInventory()[i]).getAssetId().equals(aId)) {
                                selectedEq = (Equipment) manager.getInventory()[i];
                            }
                        }
                        if (selectedStaff != null && selectedEq != null) {
                            manager.assignEquipment(selectedStaff, selectedEq);
                        } else {
                            System.out.println("Staff or Equipment not found.");
                        }
                        break;
                    case 4:
                        // Return
                        System.out.print("Staff ID: ");
                        int rId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Equipment Asset ID: ");
                        String rAId = scanner.nextLine();
                        StaffMember rStaff = null;
                        for (int i = 0; i < manager.getStaffCount(); i++) {
                            if (manager.getStaff()[i].getStaffId() == rId) {
                                rStaff = manager.getStaff()[i];
                            }
                        }
                        if (rStaff != null) {
                            manager.returnEquipment(rStaff, rAId);
                        } else {
                            System.out.println("Staff not found.");
                        }
                        break;
                    case 5:
                        // Search (simple, use one overload)
                        System.out.print("Search by name: ");
                        String searchName = scanner.nextLine();
                        InventoryItem found = manager.searchEquipment(searchName);
                        if (found != null) {
                            System.out.println(found);
                        } else {
                            System.out.println("Not found.");
                        }
                        break;
                    case 6:
                        // Reports
                        reports.generateInventoryReport(manager);
                        break;
                    case 7:
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (InventoryException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (!exit);

        scanner.close();
    }
}
