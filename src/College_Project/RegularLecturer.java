package College_Project;

import java.io.Serializable;

public class RegularLecturer extends Lecturer implements Serializable {

    public RegularLecturer(int lecturerID, String lecturerName, DegreeLvl lvlDegree, String degreeName, int salary, String department) {
        super(lecturerID, lecturerName, lvlDegree, degreeName, salary, department);
    }
}

