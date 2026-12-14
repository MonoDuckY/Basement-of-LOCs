package entity;

public final class Student {

    private String id;
    private String studentName;
    private String semester;
    private String courseName;

    public Student() {
    }

    public Student(final String studentId, final String name,
            final String studentSemester, final String course) {
        this.id = studentId;
        this.studentName = name;
        this.semester = studentSemester;
        this.courseName = course;
    }

    public String getId() {
        return id;
    }

    public void setId(final String studentId) {
        this.id = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(final String name) {
        this.studentName = name;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(final String studentSemester) {
        this.semester = studentSemester;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(final String course) {
        this.courseName = course;
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-22s | %-10s | %-6s",
                id, studentName, semester, courseName);
    }
}
