package controller;

import bo.StudentInputer;
import bo.StudentManager;
import entity.Student;
import entity.StudentReport;
import java.util.List;

public final class StudentController {

    private static final int MIN_STUDENTS = 10;

    private final StudentManager manager;
    private final StudentInputer inputer;

    public StudentController() {
        this.manager = new StudentManager();
        this.inputer = new StudentInputer();
    }

    public boolean isEmpty() {
        return manager.isEmpty();
    }

    public int getTotalStudents() {
        return manager.size();
    }

    public void createStudents() {
        while (true) {
            String studentId = inputer.inputStudentId();
            String existingName = manager.findNameById(studentId);
            Student student = inputer.inputStudent(studentId, existingName);
            try {
                manager.addStudent(student);
                System.out.printf("Added student successfully (total: %d).%n",
                        manager.size());
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }

            if (manager.size() >= MIN_STUDENTS) {
                if (!inputer.askContinue()) {
                    return;
                }
            } else {
                System.out.printf(
                        "Please create at least %d records (%d/%d).%n",
                        MIN_STUDENTS, manager.size(), MIN_STUDENTS);
            }
        }
    }

    public List<Student> findAndSortStudents() {
        if (manager.isEmpty()) {
            throw new IllegalStateException("Student list is empty.");
        }
        String keyword = inputer.inputSearchName();
        return manager.findAndSortByName(keyword);
    }

    public String updateOrDeleteStudent() {
        if (manager.isEmpty()) {
            throw new IllegalStateException("Student list is empty.");
        }
        String studentId = inputer.inputStudentId();
        List<Student> matches = manager.findById(studentId);
        if (matches.isEmpty()) {
            throw new IllegalArgumentException(
                    "No student found with ID: " + studentId);
        }

        Student selected = selectRecord(matches);
        String action = inputer.inputUpdateOrDelete();
        if ("U".equalsIgnoreCase(action)) {
            Student updated = inputer.inputUpdatedStudent(selected);
            manager.updateStudent(selected, updated);
            return "Updated student successfully.";
        }
        manager.deleteStudent(selected);
        return "Deleted student successfully.";
    }

    public List<StudentReport> getReport() {
        if (manager.isEmpty()) {
            throw new IllegalStateException("Student list is empty.");
        }
        return manager.generateReport();
    }

    private Student selectRecord(final List<Student> matches) {
        System.out.println("Found student record(s):");
        for (int i = 0; i < matches.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, matches.get(i));
        }
        if (matches.size() == 1) {
            return matches.get(0);
        }
        int choice = inputer.inputRecordSelection(matches.size());
        return matches.get(choice - 1);
    }
}
