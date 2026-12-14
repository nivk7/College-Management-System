package College_Project;

import java.io.Serializable;
import java.util.*;

public class Department implements Serializable, Component {
    private String departmentName;
    private int studentsCount;
    private Set<Lecturer> lecturers = new HashSet<>();
    private Set<Component> components = new HashSet<>();
    private boolean isSubDepartment = false;

    public Department(String departmentName, int studentsCount) {
        setDepartmentName(departmentName);
        setStudentsCount(studentsCount);
    }

    public void setSubDepartment() {
        this.isSubDepartment = true;
    }
    public boolean isSubDepartment() {
        return isSubDepartment;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public int getStudentsCount() {
        return studentsCount;
    }

    public void setStudentsCount(int studentsCount) {
        this.studentsCount = studentsCount;
    }

    public Set<Lecturer> getLecturers() {
        return lecturers;
    }

    public void addLecturer(Lecturer lecturer) throws Exception {
        if (lecturer == null) {
            throw new Exception("You provided a null value");
        }
        if (!lecturers.add(lecturer)) {
            throw new Exception("Lecturer already exists in the department");
        }
    }

    public boolean addComponent(Component comp) {
        if (comp != null) {
            if (components.add(comp))
                return true;
        }
        return false;
    }

    public void removeComponent(Component comp) {
        if (comp != null) {
            components.remove(comp);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Objects.equals(departmentName, that.departmentName);
    }

    @Override
    public String toString() {
        return "Department{" +
                "departmentName='" + departmentName + '\'' +
                ", studentsCount=" + studentsCount +
                ", lecturers=" + stringOfLecturers() +
                '}';
    }

    private String stringOfLecturers() {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (Lecturer lecturer : lecturers) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(lecturer);
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }
    public boolean doesExist(Component component) {
        return components.contains(component);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(departmentName);
    }

    @Override
    public void printDetails(String indent) {
        System.out.println(indent + "Department: " + departmentName + "is: " + isSubDepartment);

        for (Component comp : components) {
            comp.printDetails(indent + "    ");
        }
    }
}
