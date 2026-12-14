package College_Project;

import java.io.Serializable;
import java.util.Objects;

public abstract class Course implements Serializable, Component{
    String courseId;
    String courseName;
    int academicCredits;
    boolean isMandatory;
    int maxCapacity;

    public Course(String courseId, String courseName, int academicCredits, boolean isMandatory, int maxCapacity) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.academicCredits = academicCredits;
        this.isMandatory = isMandatory;
        this.maxCapacity = maxCapacity;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getAcademicCredits() {
        return academicCredits;
    }

    public void setAcademicCredits(int academicCredits) {
        this.academicCredits = academicCredits;
    }

    public boolean isMandatory() {
        return isMandatory;
    }

    public void setMandatory(boolean mandatory) {
        isMandatory = mandatory;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course course = (Course) o;
        return Objects.equals(courseId, course.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(courseId);
    }
}

class LectureCourse extends Course {
    public LectureCourse(String courseId, String courseName, int academicCredits) {
        super(courseId, courseName, academicCredits, true, 150);
    }

    @Override
    public void printDetails(String indent) {
        System.out.println(indent + "Lecture Course: " + courseName + " | Max Students: " + maxCapacity);
    }
}

class SeminarCourse extends Course {
    public SeminarCourse(String courseId, String courseName, int academicCredits) {
        super(courseId, courseName, academicCredits, false, 15);
    }

    @Override
    public void printDetails(String indent) {
        System.out.println(indent + "Seminar: " + courseName + " | Max Students: " + maxCapacity);
    }
}
