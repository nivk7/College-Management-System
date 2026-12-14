package College_Project;

import java.io.Serializable;

public class Professor extends Doctor implements Serializable {

    private String professorshipInstitution;

    public Professor(int lecturerID, String lecturerName, DegreeLvl lvlDegree, String degreeName, int salary, String department) {
        super(lecturerID, lecturerName, lvlDegree, degreeName, salary, department);
    }

    public String getProfessorshipInstitution() {
        return professorshipInstitution;
    }

    public void setProfessorshipInstitution(String professorshipInstitution) {
        this.professorshipInstitution = professorshipInstitution;
    }

    @Override
    public String toString() {
        return super.toString() + ", ProfessorshipInstitution=" + professorshipInstitution;
    }
}

