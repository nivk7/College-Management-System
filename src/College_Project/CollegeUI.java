package College_Project;

import java.util.Scanner;
import java.util.Set;


public class CollegeUI {
    private College college;
    private Scanner scan;
    private CommandHistoryManager commandHistoryManager;

    public CollegeUI(College college, Scanner scan) {
        this.college = college;
        this.scan = scan;
        this.commandHistoryManager = new CommandHistoryManager(college);
    }

    public void run() {
        int choice = -1;
        while (choice != 0) {
            printMenu();
            choice = scan.nextInt();
            scan.nextLine();
            handleChoice(choice);
        }
    }

    private void printMenu() {
        System.out.println("\n0  - Exit");
        System.out.println("1  - Adding a lecturer to the college");
        System.out.println("2  - Adding a committee to the college");
        System.out.println("3  - Adding a committee member");
        System.out.println("4  - Committee Chairman Update");
        System.out.println("5  - Removing a member from a committee");
        System.out.println("6  - Adding a study department");
        System.out.println("7  - Showing the average salaries of all lecturers at the college");
        System.out.println("8  - Displaying the average salaries of all lecturers belonging to a specific department");
        System.out.println("9  - Displaying the full details of all lecturers");
        System.out.println("10 - Displaying the full details of all committees");
        System.out.println("11 - Add lecturer to the department");
        System.out.println("12 - Compare number of articles between doctor and professor");
        System.out.println("13 - Compare between 2 committees");
        System.out.println("14 - Copy committee");
        System.out.println("15 - Print all lecturers sorted by criteria");
        System.out.println("16 - Add Course or Sub-Department");
        System.out.println("17 - Print Department Data");
        System.out.println("18 - Undo last Course/Sub-Department addition");
    }

    private void handleChoice(int choice) {
        switch (choice) {
            case 0:
                break;
            case 1:
                handleAddLecturer();
                break;
            case 2:
                handleAddCommittee();
                break;
            case 3:
                handleAddCommitteeMember();
                break;
            case 4:
                handleChangeChairman();
                break;
            case 5:
                handleRemoveCommitteeMember();
                break;
            case 6:
                handleAddDepartment();
                break;
            case 7:
                handleShowAverageSalary();
                break;
            case 8:
                handleShowDepartmentAverageSalary();
                break;
            case 9:
                handleShowAllLecturers();
                break;
            case 10:
                handleShowAllCommittees();
                break;
            case 11:
                handleAddLecturerToDepartment();
                break;
            case 12:
                handleDocVsProf();
                break;
            case 13:
                handleCompareCommittees();
                break;
            case 14:
                handleCopyCommittee();
                break;
            case 15:
                handleSortedLecturers();
                break;
            case 16:
                handleAddCourseOrDepartment();
                break;
            case 17:
                handlePrintDepartmentData();
                break;
            case 18:
                handleUndo();
                break;
            default:
                System.out.println("Invalid choice, Please try again");
                break;
        }
    }
    private void handleUndo() {
        commandHistoryManager.undoLastCommand();
    }

    private void handlePrintDepartmentData() {
        Set<Department> departments = college.getDepartments();
        for (Department d : departments) {
            if (!d.isSubDepartment())
                d.printDetails("");
        }
    }

    private void handleAddCourseOrDepartment() {
        Department targetDepartment = null;
        String name = "";
        while (!name.equals("end")) {
            System.out.println("Which department would you like to add this component to?");
            name = scan.nextLine();

            try {
                targetDepartment = college.getDepartmentByName(name);

                if (targetDepartment == null) {
                    throw new IllegalArgumentException("Error: Department '" + name + "' does not exist.");
                }
                break; // Department found, exit loop

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + " Please try again.");
            }
        }

        System.out.println("What would you like to add to " + targetDepartment.getDepartmentName() + "?");
        System.out.println("1. Course");
        System.out.println("2. Sub-Department");
        String choice = scan.nextLine();

        if (choice.equals("1")) {
            System.out.println("Which course would you like to add?");
            System.out.println("1. Lecture Course");
            System.out.println("2. Seminar");
            choice = scan.nextLine();

            System.out.println("Enter the new course ID:");
            String courseId = scan.nextLine();

            System.out.println("Enter course name:");
            String courseName = scan.nextLine();

            System.out.println("Enter course credits:");
            int credits = scan.nextInt();

            Component newCourse = null;

            if (choice.equals("1")) {
                newCourse = CourseFactory.createCourse("lecture", courseId, courseName, credits);
            } else if (choice.equals("2")) {
                newCourse = CourseFactory.createCourse("seminar", courseId, courseName, credits);
            }
            if (!targetDepartment.doesExist(newCourse)) { // prevent trying to add courses that already exist
                commandHistoryManager.executeCommand(targetDepartment, newCourse);
                System.out.println("Course addition executed.");
            }

        } else if (choice.equals("2")) {
            Department newDepartment = handleAddDepartment();
            newDepartment.setSubDepartment();
            commandHistoryManager.executeCommand(targetDepartment, newDepartment);
        }
    }

    private void handleAddLecturer() {
        System.out.print("Enter lecturer ID: ");
        int id = scan.nextInt();
        scan.nextLine();

        System.out.print("Enter lecturer name: ");
        String name = scan.nextLine();

        System.out.print("Enter degree level (BACHELOR, MASTER, PHD, PROFESSOR): ");
        String degreeLevelStr = scan.nextLine().toUpperCase();
        DegreeLvl lvl = DegreeLvl.valueOf(degreeLevelStr);

        System.out.print("Enter degree name: ");
        String degreeName = scan.nextLine();

        System.out.print("Enter salary: ");
        int salary = scan.nextInt();
        scan.nextLine();

        while (true) {
            try {
                Lecturer lecturer;
                switch (lvl) {
                    case BACHELOR:
                    case MASTER:
                        lecturer = new RegularLecturer(id, name, lvl, degreeName, salary, null);
                        break;
                    case PHD:
                        lecturer = new Doctor(id, name, lvl, degreeName, salary, null);
                        break;
                    case PROFESSOR:
                        lecturer = new Professor(id, name, lvl, degreeName, salary, null);
                        break;
                    default:
                        throw new Exception("Unknown degree level: " + lvl);
                }
                
                college.addLecturer(lecturer);

                if (lvl == DegreeLvl.PROFESSOR) {
                    Professor prof = (Professor) lecturer;
                    System.out.print("Enter the ProfessorshipInstitution: ");
                    String institution = scan.nextLine();
                    prof.setProfessorshipInstitution(institution);
                }

                if (lvl == DegreeLvl.PROFESSOR || lvl == DegreeLvl.PHD) {
                    int addMoreArticles = -1;
                    while (addMoreArticles != 0) {
                        System.out.println("do you wish to add articles?");
                        System.out.println("0 - No");
                        System.out.println("1 - Yes");
                        addMoreArticles = scan.nextInt();
                        scan.nextLine();
                        if (addMoreArticles != 0) {
                            System.out.print("Enter the name of the article: ");
                            String article = scan.nextLine();
                            if (lecturer instanceof Publishable) {
                                ((Publishable) lecturer).addArticles(article);
                            }
                        }
                    }
                }
                break;
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Please enter a different name:");
                name = scan.nextLine();
            }
        }
        System.out.println("Lecturer added successfully");
    }

    private void handleAddCommittee() {
        System.out.println("what is the name of the committee?");
        String committeeName = scan.nextLine();
        System.out.println("what is the name of the chairman?");
        String chairman = scan.nextLine();
        System.out.println("what is the type of degree the lecturer should have, number between 1 - 4 include?");
        int number = scan.nextInt();
        scan.nextLine();
        while (number < 1 || number > 4) {
            System.out.println("what is the type of degree the lecturer should have, number between 1 - 4 include?");
            number = scan.nextInt();
            scan.nextLine();
        }
        DegreeLvl degree;
        switch (number) {
            case 1:
                degree = DegreeLvl.BACHELOR;
                break;
            case 2:
                degree = DegreeLvl.MASTER;
                break;
            case 3:
                degree = DegreeLvl.PHD;
                break;
            case 4:
                degree = DegreeLvl.PROFESSOR;
                break;
            default:
                System.out.println("the number of degree you gave is not ok");
                return;
        }
        try {
            college.addCommittee(committeeName, chairman, degree);
            System.out.println("committee added successfully");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleAddCommitteeMember() {
        System.out.println("what is the name of the lecturer?");
        String lecturer = scan.nextLine();
        System.out.println("what is the name of the committee?");
        String committeeName = scan.nextLine();
        try {
            college.addLecturerToCommittee(lecturer, committeeName);
            System.out.println("lecturer added successfully to the committee");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleChangeChairman() {
        System.out.println("what is the name of the new chairman?");
        String chairman = scan.nextLine();
        System.out.println("what is the name of the committee?");
        String committeeName = scan.nextLine();
        try {
            college.changeChairman(chairman, committeeName);
            System.out.println("chairman changed successfully to the committee");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleRemoveCommitteeMember() {
        System.out.println("what is the name of the lecturer?");
        String lecturer = scan.nextLine();
        System.out.println("what is the name of the committee?");
        String committeeName = scan.nextLine();
        try {
            college.removeLecturerFromCommittee(lecturer, committeeName);
            System.out.println("lecturer removed successfully from the committee");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private Department handleAddDepartment() {
        System.out.println("what is the name of the Department?");
        String departmentName = scan.nextLine();
        System.out.println("what is the number of students in the department?");
        int numberOfStudents = scan.nextInt();
        scan.nextLine();
        while (true) {
            try {
                college.addDepartment(departmentName, numberOfStudents);
                System.out.println("department added successfully");
                return college.getDepartmentByName(departmentName);
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("give me a new name for Department:");
                departmentName = scan.nextLine();
            }
        }
    }

    private void handleShowAverageSalary() {
        System.out.println("the avg salary in the college is : " + college.getAverageSalary());
    }

    private void handleShowDepartmentAverageSalary() {
        System.out.println("Enter department that you want the avg salary of:");
        String departmentName = scan.nextLine();
        System.out.println(college.getAverageSalary(departmentName));
    }

    private void handleShowAllLecturers() {
        System.out.println(college.getAllLecturersDetails());
    }

    private void handleShowAllCommittees() {
        System.out.println(college.getAllCommitteeDetails());
    }

    private void handleAddLecturerToDepartment() {
        System.out.println("what is the name of the lecturer?");
        String lecturer = scan.nextLine();
        System.out.println("what is the name of the department?");
        String departmentName = scan.nextLine();
        try {
            college.validateDepartmentExists(departmentName);
            college.addLecturerToDepartment(lecturer, departmentName);
            college.setLecturerDepartment(lecturer, departmentName);
            System.out.println("the lecturer added successfully to the department");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleDocVsProf() {
        System.out.println("give me a doctor: ");
        String doc = scan.nextLine();
        System.out.println("give me a professor: ");
        String prof = scan.nextLine();
        System.out.println(college.docVsProf(doc, prof));
    }

    private void handleCompareCommittees() {
        System.out.println("give me first committee:");
        String c1 = scan.nextLine();
        System.out.println("give me the second committee:");
        String c2 = scan.nextLine();
        System.out.println("1 - compare by number of staff");
        System.out.println("2 - compare by number of articles who written by committee members");
        int compareCommitteeBy = scan.nextInt();
        scan.nextLine();
        System.out.println(college.compareCommittees(c1, c2, compareCommitteeBy));
    }

    private void handleCopyCommittee() {
        System.out.println("give me the committee you want to copy:");
        String committeeToCopy = scan.nextLine();
        try {
            college.copyCommittee(committeeToCopy);
            System.out.println("A new committee was created that is a copy of the committee you entered");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void handleSortedLecturers() {
        System.out.println("Choose sorting criteria for lecturers:");
        System.out.println("1 - By Name");
        System.out.println("2 - By Salary");
        int sortChoice = scan.nextInt();
        scan.nextLine();

        if (sortChoice == 1) {
            System.out.println(college.getSortedLecturers(new LecturerNameComparator()));
        } else if (sortChoice == 2) {
            System.out.println(college.getSortedLecturers(new LecturerSalaryComparator()));
        } else {
            System.out.println("Invalid sorting criteria.");
        }
    }
}

