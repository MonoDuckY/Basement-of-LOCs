package ui;

import controller.StudentController;
import entity.Student;
import entity.StudentReport;
import java.util.List;
import utils.ValidationUtils;

public final class Main {

    private static final int MENU_CREATE = 1;
    private static final int MENU_FIND_SORT = 2;
    private static final int MENU_UPDATE_DELETE = 3;
    private static final int MENU_REPORT = 4;
    private static final int MENU_EXIT = 5;

    private Main() {
    }

    public static void main(final String[] args) {
        StudentController controller = new StudentController();
        while (true) {
            printMenu();
            int choice = ValidationUtils.getIntInRange(
                    "Enter your choice (1-5): ", MENU_CREATE, MENU_EXIT);
            switch (choice) {
                case MENU_CREATE:
                    controller.createStudents();
                    break;
                case MENU_FIND_SORT:
                    handleFindAndSort(controller);
                    break;
                case MENU_UPDATE_DELETE:
                    handleUpdateOrDelete(controller);
                    break;
                case MENU_REPORT:
                    handleReport(controller);
                    break;
                case MENU_EXIT:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("WELCOME TO STUDENT MANAGEMENT");
        System.out.println("1. Create");
        System.out.println("2. Find and Sort");
        System.out.println("3. Update/Delete");
        System.out.println("4. Report");
        System.out.println("5. Exit");
        System.out.println(
                "(Please choose 1 to Create, 2 to Find and Sort, "
                + "3 to Update/Delete, 4 to Report and 5 to Exit program).");
    }

    private static void handleFindAndSort(final StudentController controller) {
        try {
            List<Student> results = controller.findAndSortStudents();
            if (results.isEmpty()) {
                System.out.println("No matching students found.");
                return;
            }
            System.out.printf("%-22s | %-10s | %-6s%n",
                    "Student Name", "Semester", "Course");
            System.out.println("---------------------------------------------");
            for (Student student : results) {
                System.out.printf("%-22s | %-10s | %-6s%n",
                        student.getStudentName(),
                        student.getSemester(),
                        student.getCourseName());
            }
        } catch (IllegalStateException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void handleUpdateOrDelete(
            final StudentController controller) {
        try {
            String message = controller.updateOrDeleteStudent();
            System.out.println(message);
        } catch (IllegalStateException | IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private static void handleReport(final StudentController controller) {
        try {
            List<StudentReport> reports = controller.getReport();
            System.out.printf("%-22s | %-6s | %s%n",
                    "Student Name", "Course", "Total");
            System.out.println("----------------------------------------");
            for (StudentReport report : reports) {
                System.out.println(report);
            }
        } catch (IllegalStateException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
