# University Inventory Management System

## Project Description
This is a console-based University Inventory Management System developed as part of the ITS105 Programming Fundamentals course at NAPS. The system helps university staff manage equipment, track assignments to staff members, handle check-out/check-in operations, and generate inventory reports.

This project simulates real-world university asset management operations, including equipment categorization, assignment tracking, and maintenance scheduling.

## Student Information
**Name:** [Saroj Khatri]  
**Student ID:** [Your Student ID]  
**Course:** ITS105 Programming Fundamentals  
**Trimester:** 3 2025  
**Instructor:** Brighter Agyemang

## Features
-  Add and manage equipment inventory (computers, projectors, furniture, lab equipment)
-  Register staff members into the system
-  Assign equipment to staff members (maximum 5 items per staff)
-  Return equipment functionality with availability tracking
-  Search inventory by multiple criteria:
  - By equipment name
  - By category and availability status
  - By warranty range
- Generate comprehensive reports:
  - Full inventory report
  - Expired warranties report
  - Equipment assignments by department
  - Utilization statistics
  - Maintenance schedule
-  Exception handling for robust error management
-  Input validation for all user operations

## Technologies Used
- **Language:** Java (JDK 8 or higher)
- **Programming Paradigms:** 
  - Object-Oriented Programming (OOP)
  - Inheritance and Polymorphism
  - Exception Handling
- **Data Structures:** Arrays and ArrayLists
- **Version Control:** Git & GitHub

## Project Structure
```
UniversityInventorySystem/
│
├── src/
│   ├── models/                          # Data models
│   │   ├── InventoryItem.java          # Abstract base class for all items
│   │   ├── Equipment.java              # Equipment items (laptops, projectors)
│   │   ├── Furniture.java              # Furniture items (desks, chairs)
│   │   ├── LabEquipment.java          # Laboratory equipment
│   │   └── StaffMember.java           # Staff member information
│   │
│   ├── exceptions/                     # Custom exception classes
│   │   └── InventoryException.java    # Base exception and specific exceptions
│   │
│   ├── managers/                       # Business logic
│   │   ├── InventoryManager.java      # Inventory operations & assignments
│   │   └── InventoryReports.java      # Report generation
│   │
│   └── UniversityInventorySystem.java # Main application with menu interface
│
└── README.md                           # This file
```

## How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Command line access (Terminal/Command Prompt)

### Steps to Run:

1. **Clone or download this repository**
```bash
   git clone https://github.com/YOUR-USERNAME/UniversityInventorySystem.git
   cd UniversityInventorySystem
```

2. **Compile all Java files**
```bash
   javac src/**/*.java
```
   
   Or compile individually:
```bash
   javac src/models/*.java
   javac src/exceptions/*.java
   javac src/managers/*.java
   javac src/UniversityInventorySystem.java
```

3. **Run the application**
```bash
   java -cp src UniversityInventorySystem
```

4. **Follow the on-screen menu** to interact with the system

### Alternative (using an IDE):
1. Open the project in your Java IDE (VS Code, IntelliJ, Eclipse)
2. Navigate to `UniversityInventorySystem.java`
3. Click "Run" or press F5

## System Menu Options

When you run the program, you'll see:
```
========== MAIN MENU ==========
1. Add New Equipment
2. Register New Staff Member
3. Assign Equipment to Staff
4. Return Equipment
5. Search Inventory
6. Generate Reports
7. Exit System
===============================
```

## Sample Usage

The system comes pre-loaded with sample data for testing:
- **Equipment:** 3 laptops, 1 projector, 1 microscope
- **Furniture:** 1 office desk
- **Staff:** 2 staff members (Dr. John Smith, Prof. Sarah Johnson)

### Example Operations:

**1. Assigning Equipment:**
```
Enter Staff ID: 101
Enter Equipment Asset ID: EQ001
✓ Assignment successful!
```

**2. Searching Equipment:**
```
Search by Name: laptop
Results: 2 items found
- Dell Laptop (EQ001)
- HP Laptop (EQ003)
```

**3. Generating Reports:**
```
Utilization Rate: 33.33%
Total Equipment: 3
Assigned: 1
Available: 2
```

## Key Programming Concepts Demonstrated

### 1. Object-Oriented Programming
- **Encapsulation:** Private attributes with public getters/setters
- **Inheritance:** InventoryItem as base class for Equipment, Furniture, LabEquipment
- **Polymorphism:** Different item types stored in same ArrayList
- **Abstraction:** Abstract InventoryItem class with abstract getItemType() method

### 2. Exception Handling
- Custom exception classes:
  - `InventoryException` (base)
  - `EquipmentNotAvailableException`
  - `StaffMemberNotFoundException`
  - `AssignmentLimitExceededException`
- Try-catch blocks for robust error handling
- User-friendly error messages

### 3. Decision Structures
- **If-else statements:** Validation logic, availability checks
- **Nested if-else:** Complex validation in `validateAssignment()`
- **Switch statements:** Menu handling, maintenance fee calculation

### 4. Loop Constructs
- **For loops:** Iterating through inventory (`generateInventoryReport()`)
- **While loops:** Processing expired warranties (`findExpiredWarranties()`)
- **Do-while loops:** Maintenance schedule generation
- **Enhanced for loops:** Staff assignments display
- **Nested loops:** Utilization rate calculations

### 5. Method Overloading
- `searchEquipment(String name)`
- `searchEquipment(String category, boolean availableOnly)`
- `searchEquipment(int minWarranty, int maxWarranty)`

### 6. Arrays vs ArrayLists
- **Fixed arrays:** StaffMember's assignedEquipment (max 5 items)
- **Dynamic ArrayLists:** Inventory and staff lists (unlimited)

## Key Learnings

### What I Learned:

1. **Class Design & Encapsulation**
   - How to properly structure classes with private attributes
   - The importance of getters and setters for data protection
   - Creating meaningful constructors

2. **Inheritance & Polymorphism**
   - Creating an abstract base class (InventoryItem)
   - Extending base classes to create specialized types
   - Using polymorphism to store different objects in one collection
   - Understanding when to use abstract methods vs concrete methods

3. **Exception Handling**
   - Creating custom exception classes for specific error cases
   - When to throw exceptions vs return false
   - How to handle exceptions gracefully with try-catch blocks
   - Providing user-friendly error messages

4. **Control Flow**
   - Appropriate use of if-else for decision making
   - Switch statements for menu-driven programs
   - Choosing the right loop for different situations

5. **Arrays vs ArrayLists**
   - When to use fixed-size arrays (equipment assignment limit)
   - When to use dynamic ArrayLists (unknown inventory size)
   - Managing array indices and counts

6. **Method Design**
   - Breaking down complex operations into smaller methods
   - Method overloading for flexible functionality
   - Helper methods for code reusability

7. **Version Control with Git**
   - Basic Git commands (init, add, commit, push)
   - Repository structure and organization
   - Writing meaningful commit messages

## Challenges Faced & Solutions

### Challenge 1: Managing Fixed-Size Arrays
**Problem:** Initially struggled with the staff member's equipment array (max 5 items)  
**Solution:** Added a separate counter (`equipmentCount`) to track how many slots are filled, making it easier to add/remove items

### Challenge 2: Exception Handling Logic
**Problem:** Confused about when to throw exceptions vs return boolean values  
**Solution:** Used exceptions for unexpected/error conditions (equipment not available) and boolean returns for simple success/failure (item found/not found)

### Challenge 3: Polymorphism Implementation
**Problem:** Didn't understand how Equipment, Furniture, and LabEquipment could all be stored together  
**Solution:** Learned that they all extend InventoryItem, so they can be stored in an `ArrayList<InventoryItem>` and we can check the type using `instanceof`

### Challenge 4: Method Overloading
**Problem:** Wasn't sure how to create multiple search methods with the same name  
**Solution:** Understood that methods can have the same name if they have different parameters (different number or types)

### Challenge 5: Loop Selection
**Problem:** Choosing which type of loop to use for different operations  
**Solution:** 
- Use **for loop** when you know the number of iterations
- Use **while loop** when condition-based
- Use **do-while** when you need to execute at least once
- Use **enhanced for** when iterating through collections

## Future Improvements

If I had more time, I would add:
-  Database integration (MySQL/PostgreSQL) for persistent data storage
-  User authentication and role-based access control
-  Graphical User Interface (GUI) using JavaFX or Swing
-  Email notifications for maintenance schedules
-  More detailed analytics and charts
-  Advanced search filters (by date, multiple criteria)
-  Export reports to PDF or Excel
-  Mobile app version
-  Web-based interface

## Testing

The system was tested with various scenarios:

 Adding multiple equipment types  
 Registering staff members  
 Assigning equipment up to the limit (5 items)  
 Attempting to exceed assignment limit (exception handling)  
 Returning equipment and verifying availability updates  
 Searching by different criteria  
 Generating all report types  
 Invalid input handling  

## Screenshots/Demo

[You can add screenshots of your running program here if you want]

## Known Issues

- None currently identified

## Contributing

This is a student project for academic purposes. However, suggestions for improvements are welcome!

## License

This project is submitted as coursework for ITS105 Programming Fundamentals at NAPS.

## Acknowledgments

- **Instructor:** Brighter Agyemang (brighter.agyemang@naps.edu.au) for guidance and assignment specifications
- **Institution:** National Academy of Professional Studies (NAPS)
- **Course Materials:** ITS105 Programming Fundamentals lecture slides and examples
- **Resources Used:** 
  - Java Documentation (docs.oracle.com)
  - Course textbook and lecture notes
  - Stack Overflow for debugging help (specific issues cited in code comments)

## Contact

For questions about this project:
- **Email:** [your.email@student.naps.edu.au]
- **GitHub:** [https://github.com/sarojkhatri7]

---

**Declaration:** I declare that this is my original work. All sources have been properly cited and attributed.

**Date:** [Submission Date - 02/02/2026]

---

*This project demonstrates proficiency in Java programming, object-oriented design, exception handling, and software development best practices as required by the ITS105 Programming Fundamentals course.*# UniversityInventorySystem
