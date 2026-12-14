package bo;

import entity.Course;
import entity.Student;
import utils.ValidationUtils;

public final class StudentInputer {

    private static final String COURSE_PROMPT =
            "Enter course (1. Java | 2. .Net | 3. C/C++): ";

    public String inputStudentId() {
        return ValidationUtils.getValidId("Enter student ID: ");
    }

    public Student inputStudent(final String studentId,
            final String existingName) {
        Student student = new Student();
        student.setId(studentId);
        if (existingName != null) {
            System.out.printf(
                    "ID '%s' already exists for student '%s'.%n",
                    studentId, existingName);
            student.setStudentName(existingName);
        } else {
            student.setStudentName(
                    ValidationUtils.getValidName("Enter student name: "));
        }
        student.setSemester(
                ValidationUtils.getNonEmptyString("Enter semester: "));
        Course course = ValidationUtils.getCourse(COURSE_PROMPT);
        student.setCourseName(course.getDisplayName());
        return student;
    }

    public Student inputUpdatedStudent(final Student current) {
        System.out.println("Updating record: " + current);
        String newName = ValidationUtils.getValidName(
                "Enter new student name: ");
        String newSemester = ValidationUtils.getNonEmptyString(
                "Enter new semester: ");
        Course newCourse = ValidationUtils.getCourse(COURSE_PROMPT);
        return new Student(current.getId(), newName, newSemester,
                newCourse.getDisplayName());
    }

    public String inputSearchName() {
        return ValidationUtils.getOptionalString(
                "Enter student name (or part of name): ");
    }

    public int inputRecordSelection(final int totalRecords) {
        return ValidationUtils.getIntInRange(
                "Select record number to update/delete: ", 1, totalRecords);
    }

    public String inputUpdateOrDelete() {
        return ValidationUtils.getUpdateOrDelete(
                "Do you want to update (U) or delete (D) student? ");
    }

    public boolean askContinue() {
        return ValidationUtils.getYesNo(
                "Do you want to continue (Y/N)? ");
    }
}
