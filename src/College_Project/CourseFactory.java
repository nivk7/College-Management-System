package College_Project;

public class CourseFactory {
    public static Course createCourse(String type, String courseId, String courseName, int credits) {
        switch (type.toLowerCase()) {
            case "lecture":
                return new LectureCourse(courseId, courseName, credits);
            case "seminar":
                return new SeminarCourse(courseId, courseName, credits);
            default:
                throw new IllegalArgumentException("Unknown course type: " + type);
        }
    }
}