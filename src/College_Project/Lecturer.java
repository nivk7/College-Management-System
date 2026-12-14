package College_Project;

import java.io.Serializable;
import java.util.*;

public abstract class Lecturer implements Serializable {

    private int lecturerID;
    private String lecturerName;
    private DegreeLvl lvlDegree;
    private String degreeName;
    private int salary;
    private String department;
    private Set<Committee> committees = new HashSet<>();

    public Lecturer(int lecturerID, String lecturerName, DegreeLvl lvlDegree, String degreeName, int salary, String department) {
        setLecturerID(lecturerID);
        setLecturerName(lecturerName);
        setLvlDegree(lvlDegree);
        setDegreeName(degreeName);
        setSalary(salary);
        setDepartment(department);
    }

    public int getLecturerID() {
        return lecturerID;
    }

    public void setLecturerID(int lecturerID) {
        this.lecturerID = lecturerID;
    }

    public String getLecturerName() {
        return lecturerName;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }

    public DegreeLvl getLvlDegree() {
        return lvlDegree;
    }

    public void setLvlDegree(DegreeLvl lvlDegree) {
        this.lvlDegree = lvlDegree;
    }

    public String getDegreeName() {
        return degreeName;
    }

    public void setDegreeName(String degreeName) {
        this.degreeName = degreeName;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Set<Committee> getCommittees() {
        return committees;
    }

    public void addCommittee(Committee c) {
        if (c != null) {
            committees.add(c);
        }
    }


    @Override
    public String toString() {
        return lecturerName + " = " +
                "lecturerID=" + lecturerID +
                ", lvl_degree=" + lvlDegree +
                ", degree_name='" + degreeName + '\'' +
                ", salary=" + salary +
                ", department=" + department +
                ", committees=" + _stringOfCommittees();
    }

    private String _stringOfCommittees() {
        StringBuilder sb = new StringBuilder();
        int counter = 1;
        for (Committee c : committees) {
            sb.append(" committee ").append(counter++).append(" : ").append(c.getCommitteeName());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Lecturer lecturer = (Lecturer) o;
        return Objects.equals(lecturerName, lecturer.lecturerName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lecturerName);
    }
}
