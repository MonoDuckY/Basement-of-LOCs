package entity;

public final class StudentReport {

    private final String studentName;
    private final String courseName;
    private int totalCourse;

    public StudentReport(final String name, final String course,
            final int total) {
        this.studentName = name;
        this.courseName = course;
        this.totalCourse = total;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getTotalCourse() {
        return totalCourse;
    }

    public void incrementTotal() {
        this.totalCourse++;
    }

    @Override
    public String toString() {
        return String.format("%-22s | %-6s | %d",
                studentName, courseName, totalCourse);
    }
}
