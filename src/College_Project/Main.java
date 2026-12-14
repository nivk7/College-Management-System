package College_Project;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        DataManager dataManager = new DataManager();

        College college = dataManager.load();
        if (college == null) {
            System.out.println("Enter college name:");
            String collegeName = scan.nextLine();
            college = new College(collegeName);
        } else {
            System.out.println("System loaded from saved data.");
        }

        College finalCollege = college;
        Runtime.getRuntime().addShutdownHook(new Thread(() -> dataManager.save(finalCollege)));

        CollegeUI ui = new CollegeUI(college, scan);
        ui.run();

        scan.close();
    }
}

