package College_Project;

import java.io.Serializable;
import java.util.*;


public class College implements Serializable {
    private String name;
    private Set<Committee> committees = new HashSet<>();
    private Set<Department> departments = new HashSet<>();
    private Set<Lecturer> lecturers = new HashSet<>();

    public College(String collegeName) {
        this.name = collegeName;
    }

    public String getName() {
        return name;
    }

    // ======================== Lecturer Management ========================

    public void addLecturer(Lecturer lecturer) throws Exception {
        if (lecturer == null) {
            throw new Exception("Lecturer cannot be null");
        }
        if (getLecturerByName(lecturer.getLecturerName()) != null) {
            throw new Exception("Lecturer already exists");
        }
        lecturers.add(lecturer);
    }

    public Lecturer getLecturerByName(String name) {
        for (Lecturer l : lecturers) {
            if (l != null && l.getLecturerName().equals(name)) {
                return l;
            }
        }
        return null;
    }

    // ======================== Committee Management ========================

    public void addCommittee(String committeeName, String chairmanName, DegreeLvl degree) throws Exception {
        if (getCommitteeByName(committeeName) != null) {
            throw new Exception("This committee already exists");
        }

        Lecturer lecturer = getLecturerByName(chairmanName);
        if (lecturer == null) {
            throw new Exception("There is no such lecturer");
        }
        if (lecturer.getLvlDegree() == DegreeLvl.BACHELOR || lecturer.getLvlDegree() == DegreeLvl.MASTER) {
            throw new Exception("This lecturer does not have the required degree for chairman");
        }

        committees.add(new Committee(committeeName, lecturer, degree));
    }

    public void addLecturerToCommittee(String lecturerName, String committeeName) throws Exception {
        Lecturer l = getLecturerByName(lecturerName);
        Committee c = getCommitteeByName(committeeName);

        if (c != null && l != null) {
            if (c.getChairman().equals(l)) {
                throw new Exception("This lecturer is the chairman");
            }
            if (c.getDegreeLvl() != l.getLvlDegree()) {
                throw new Exception("This lecturer does not have the right degree");
            }
            l.addCommittee(c);
            c.addLecturer(l);
        } else {
            throw new Exception("Lecturer or committee not found");
        }
    }

    public void changeChairman(String chairmanName, String committeeName) throws Exception {
        Lecturer l = getLecturerByName(chairmanName);
        Committee c = getCommitteeByName(committeeName);

        if (c != null && l != null) {
            c.setChairman(l);
        } else {
            throw new Exception("Committee or lecturer not found");
        }
    }

    public void removeLecturerFromCommittee(String lecturerName, String committeeName) throws Exception {
        Lecturer l = getLecturerByName(lecturerName);
        Committee c = getCommitteeByName(committeeName);

        if (c != null && l != null) {
            c.removeLecturer(l);
        } else {
            throw new Exception("There is no such lecturer in this committee");
        }
    }

    public Committee getCommitteeByName(String name) {
        for (Committee c : committees) {
            if (c != null && c.getCommitteeName().equals(name)) {
                return c;
            }
        }
        return null;
    }

    public void copyCommittee(String committeeToCopy) throws Exception {
        Committee c = getCommitteeByName(committeeToCopy);
        if (c == null) {
            throw new Exception("There is no such committee to copy");
        }

        String newName = committeeToCopy + "-new";
        Committee newCommittee = new Committee(newName, c.getChairman(), c.getDegreeLvl());
        committees.add(newCommittee);

        for (Lecturer l : c.getLecturers()) {
            if (l != null) {
                addLecturerToCommittee(l.getLecturerName(), newName);
            }
        }
    }

    // ======================== Department Management ========================

    public void addDepartment(String departmentName, int amountOfStudents) throws Exception {
        if (getDepartmentByName(departmentName) != null) {
            throw new Exception("This department already exists");
        }
        departments.add(new Department(departmentName, amountOfStudents));
    }

    public void removeDepartment(Department department) {
        departments.remove(department);
    }

    public void validateDepartmentExists(String departmentName) throws Exception {
        if (getDepartmentByName(departmentName) == null) {
            throw new Exception("The department does not exist");
        }
    }

    public void setLecturerDepartment(String lecturerName, String departmentName) {
        Lecturer lecturer = getLecturerByName(lecturerName);
        if (lecturer != null) {
            lecturer.setDepartment(departmentName);
        }
    }

    public void addLecturerToDepartment(String lecturerName, String departmentName) throws Exception {
        Lecturer l = getLecturerByName(lecturerName);
        Department d = getDepartmentByName(departmentName);

        if (l == null) throw new Exception("No such lecturer");
        if (d == null) throw new Exception("No such department");
        if (d.getLecturers().contains(l)) throw new Exception("Lecturer already in department");

        d.addLecturer(l);
    }

    public Department getDepartmentByName(String name) {
        for (Department d : departments) {
            if (d != null && d.getDepartmentName().equals(name)) {
                return d;
            }
        }
        return null;
    }

    public Set<Department> getDepartments() {
        return departments;
    }
    // ======================== Salary Calculations ========================

    public double getAverageSalary() {
        return getAverageSalary(lecturers);
    }

    public double getAverageSalary(String departmentName) {
        Department d = getDepartmentByName(departmentName);
        if (d == null) return 0;
        return getAverageSalary(d.getLecturers());
    }

    public double getAverageSalary(Set<Lecturer> lecturerSet) {
        if (lecturerSet == null || lecturerSet.isEmpty()) {
            return 0;
        }

        double sum = 0;
        int count = 0;
        for (Lecturer l : lecturerSet) {
            if (l != null) {
                sum += l.getSalary();
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }

    // ======================== Display / Reports ========================

    public String getAllLecturersDetails() {
        StringBuilder sb = new StringBuilder();
        for (Lecturer l : lecturers) {
            sb.append(l).append("\n");
        }
        return sb.toString();
    }

    public String getAllCommitteeDetails() {
        StringBuilder sb = new StringBuilder();
        for (Committee c : committees) {
            sb.append(c).append("\n");
        }
        return sb.toString();
    }

    public String getSortedLecturers(Comparator<Lecturer> comparator) {
        StringBuilder sb = new StringBuilder();
        Set<Lecturer> sortedLecturers = new TreeSet<>(comparator);
        sortedLecturers.addAll(lecturers);

        for (Lecturer l : sortedLecturers) {
            sb.append(l).append("\n");
        }

        if (sb.length() == 0) {
            return "No lecturers to display.";
        }
        return sb.toString();
    }

    // ======================== Comparisons ========================

    public String docVsProf(String docName, String profName) {
        Lecturer doctor = getLecturerByName(docName);
        Lecturer professor = getLecturerByName(profName);

        if (doctor == null || professor == null) {
            return "One or more lecturers not found";
        }
        if (doctor.getLvlDegree() != DegreeLvl.PHD) {
            return "doc doesn't have PhD level";
        }
        if (professor.getLvlDegree() != DegreeLvl.PROFESSOR) {
            return "prof doesn't have Professor level";
        }

        int docArticles = ((Publishable) doctor).getAmountOfArticles();
        int profArticles = ((Publishable) professor).getAmountOfArticles();

        if (docArticles > profArticles) {
            return "doc has more articles";
        }
        if (docArticles == profArticles) {
            return "they both have the same number of articles";
        }
        return "prof has more articles";
    }

    public String compareCommittees(String first, String second, int howToCompare) {
        Committee c1 = getCommitteeByName(first);
        Committee c2 = getCommitteeByName(second);

        if (c1 == null || c2 == null) {
            return "One or more of the committees are missing";
        }

        if (howToCompare == 1) {
            int diff = Integer.compare(c1.getAmountOfLecturers(), c2.getAmountOfLecturers());
            return diff == 0 ? "they have the same amount of members" :
                    diff > 0 ? first + " has more members" : second + " has more members";
        }

        int articleDiff = Integer.compare(c1.getAmountOfArticlesInTheCommittee(), c2.getAmountOfArticlesInTheCommittee());
        return articleDiff == 0 ? "they have the same amount of articles" :
                articleDiff > 0 ? first + " has more articles" : second + " has more articles";
    }

    // ======================== Equals & HashCode ========================

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        College that = (College) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

