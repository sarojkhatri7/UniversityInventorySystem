package models;

// This class represents a staff member
public class StaffMember {
    // Attributes as required
    private int staffId;
    private String name;
    private String email;
    private String department; // added for later tasks to group assignments
    private Equipment[] assignedEquipment = new Equipment[5]; // array for max 5 equipment
    private int assignedCount = 0; // to track how many are assigned

    // Constructor to initialize staff details and empty array
    public StaffMember(int staffId, String name, String email, String department) {
        this.staffId = staffId;
        this.name = name;
        this.email = email;
        this.department = department;
        // array is already empty
    }

    // Getter for staffId
    public int getStaffId() {
        return staffId;
    }

    // Setter for staffId
    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for email
    public String getEmail() {
        return email;
    }

    // Setter for email
    public void setEmail(String email) {
        this.email = email;
    }

    // Getter for department
    public String getDepartment() {
        return department;
    }

    // Setter for department
    public void setDepartment(String department) {
        this.department = department;
    }

    // Method to add equipment to assigned array
    public void addAssignedEquipment(Equipment equipment) {
        if (assignedCount < 5) { // check if limit not reached
            assignedEquipment[assignedCount] = equipment;
            assignedCount++;
        } else {
            System.out.println("Cannot add more equipment, limit reached.");
        }
    }

    // Method to remove equipment by assetId
    public void removeAssignedEquipment(String assetId) {
        for (int i = 0; i < assignedCount; i++) { // loop through assigned
            if (assignedEquipment[i].getAssetId().equals(assetId)) {
                // shift items to remove
                for (int j = i; j < assignedCount - 1; j++) {
                    assignedEquipment[j] = assignedEquipment[j + 1];
                }
                assignedEquipment[assignedCount - 1] = null;
                assignedCount--;
                return;
            }
        }
        System.out.println("Equipment not found.");
    }

    // Method to get count of assigned equipment
    public int getAssignedEquipmentCount() {
        return assignedCount;
    }
}