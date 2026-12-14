======================================================================
                 ReadMe - College Management System
======================================================================

----------------------------------------------------------------------
1. Submitter Details:
----------------------------------------------------------------------
* Name: Niv Kalbo

----------------------------------------------------------------------
2. Software Overview:
----------------------------------------------------------------------
* System Name: College Management System.
* Description: This system manages the organizational and academic
  structure of a college. It allows the management of lecturers,
  academic departments, and academic committees while enforcing
  prerequisites and degree hierarchies (e.g., minimum degree
  requirements for a committee chair).
  The system fully supports automatic data saving and loading
  between sessions (Serialization).

----------------------------------------------------------------------
3. Design Patterns Implemented (HW3):
----------------------------------------------------------------------
* Factory Method:
  Used to centralize and encapsulate the creation logic of different academic components (e.g., Lecture and Seminar courses). This decouples the UI from the concrete classes, making the system highly extensible for future course types without modifying existing code.

* Composite Pattern:
  Applied to create a hierarchical tree structure of academic units. By providing a common interface, the system treats individual components (Courses) and compound components (Departments) uniformly. This enables seamless nesting of sub-departments within departments, as well as recursive operations like hierarchical printing with proper indentation.

* Command Pattern:
  Utilized to encapsulate system actions (such as adding a course or a sub-department) into standalone objects. This decouples the invoker (the UI/Manager) from the receiver (the specific Department). It also inherently supports the global "Undo" feature by storing executed actions in a history stack, allowing the system to reverse the last performed action.

----------------------------------------------------------------------

----------------------------------------------------------------------
4. SOLID Principles Applied:
----------------------------------------------------------------------
* Single Responsibility Principle (SRP):
  - Separated UI and input logic (CollegeUI) from business logic (College) to ensure one responsibility per class.
  - DataManager is solely responsible for saving and loading data. Main is used only for initialization.
* Open/Closed Principle (OCP) + Liskov Substitution Principle (LSP):
  - Converted Lecturer into an abstract class and created an inheritance hierarchy: RegularLecturer, Doctor, Professor.
  - Used separate Comparators for sorting lecturers without modifying existing code.
* Interface Segregation Principle (ISP):
  - Created a 'Publishable' interface to separate article management methods from the base Lecturer class.
* Dependency Inversion Principle (DIP):
  - Relied on interfaces and abstractions where necessary (e.g., Comparator, Publishable, Component).

----------------------------------------------------------------------
5. Main Features:
----------------------------------------------------------------------
The system provides an interactive CLI menu with the following capabilities:
* Add lecturers to the system (including academic degrees, salary, and article management for relevant degrees).
* Create and manage academic departments and register students.
* Add Courses (Lecture/Seminar) and Sub-Departments to existing departments hierarchically.
* Create academic committees and appoint qualified chairs (must hold a PhD or Professor degree).
* Assign/remove lecturers to/from committees or academic departments.
* Update and replace an existing committee chair.
* Generate salary reports: Calculate overall average salary and average salary per specific department.
* Compare the number of articles between a Doctor and a Professor.
* Compare committees based on the number of staff members or total articles published by their members.
* Print a sorted list of lecturers based on specific criteria (Name or Salary).
* Clone (duplicate) an existing committee into a new one.
* Add Courses and Sub-Departments under another Department.
* Print with indentation to see the hierarchy of Departments and Courses.
* Undo the last system action (Command History).

----------------------------------------------------------------------
6. Running and Testing Instructions:
----------------------------------------------------------------------
* How to Run: Execute the main function from the 'Main.java' class.
* Save/Load Testing: The system automatically searches for a saved data file named "data.ser".
  If the file exists, data will load automatically. If not, the system will prompt for a new college name.
  Upon termination (Exit - option 0), data is automatically saved back to the file via a Shutdown Hook.
* Testing Focus: You can enter lecturers with different degrees (BACHELOR, MASTER, PHD, PROFESSOR)
  and test the system's validations (e.g., trying to appoint a lecturer with only a Bachelor's degree as a committee chair will correctly throw an error and block the action).

----------------------------------------------------------------------
7. Known Issues & Limitations:
----------------------------------------------------------------------
[ Undo / Command Pattern ]
* The Undo history (command stack) is not saved between program runs. When the system restarts, previous actions cannot be undone. This is by design to prevent reference errors with newly loaded objects in memory.
* The Undo operation is global for the whole system. It reverses the last action made anywhere, rather than letting the user choose a specific department to undo. This was chosen to keep the architecture simple and avoid circular dependencies.

======================================================================