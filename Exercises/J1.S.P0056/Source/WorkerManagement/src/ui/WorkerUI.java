package ui;

import controller.WorkerController;
import entity.SalaryHistory;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import utils.ValidatedInput;

public final class WorkerUI {

    private static final int MENU_ADD = 1;
    private static final int MENU_UP_SALARY = 2;
    private static final int MENU_DOWN_SALARY = 3;
    private static final int MENU_DISPLAY = 4;
    private static final int MENU_EXIT = 5;

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DecimalFormat SALARY_FORMAT =
            new DecimalFormat("0.##");
    private static final String TABLE_FORMAT =
            "%-8s%-16s%-6s%-12s%-8s%s%n";

    private final WorkerController controller;

    public WorkerUI(final WorkerController workerController) {
        this.controller = workerController;
    }

    public void run() {
        while (true) {
            displayMenu();
            int choice = ValidatedInput.getIntInRange(
                    "Enter your choice: ",
                    MENU_ADD,
                    MENU_EXIT,
                    "Please enter a number from "
                            + MENU_ADD + " to " + MENU_EXIT + ".");
            switch (choice) {
                case MENU_ADD:
                    handleAddWorker();
                    break;
                case MENU_UP_SALARY:
                    handleUpSalary();
                    break;
                case MENU_DOWN_SALARY:
                    handleDownSalary();
                    break;
                case MENU_DISPLAY:
                    handleDisplaySalaryHistory();
                    break;
                case MENU_EXIT:
                    return;
                default:
                    break;
            }
        }
    }

    private void displayMenu() {
        System.out.println("======== Worker Management =========");
        System.out.println("1. Add Worker");
        System.out.println("2. Up salary");
        System.out.println("3. Down salary");
        System.out.println("4. Display Information salary");
        System.out.println("5. Exit");
    }

    private void handleAddWorker() {
        System.out.println("--------- Add Worker ----------");
        try {
            if (controller.addWorker()) {
                System.out.println("Add worker successfully.");
            }
        } catch (Exception ex) {
            System.out.println("Failed to add worker: " + ex.getMessage());
        }
    }

    private void handleUpSalary() {
        System.out.println("------- Up/Down Salary --------");
        try {
            if (controller.increaseSalary()) {
                System.out.println("Salary increased successfully.");
            }
        } catch (Exception ex) {
            System.out.println("Failed to increase salary: "
                    + ex.getMessage());
        }
    }

    private void handleDownSalary() {
        System.out.println("------- Up/Down Salary --------");
        try {
            if (controller.decreaseSalary()) {
                System.out.println("Salary decreased successfully.");
            }
        } catch (Exception ex) {
            System.out.println("Failed to decrease salary: "
                    + ex.getMessage());
        }
    }

    private void handleDisplaySalaryHistory() {
        System.out.println(
                "--------------------Display Information Salary"
                        + "-----------------------");
        List<SalaryHistory> histories = controller.getInfomationSalary();
        if (histories.isEmpty()) {
            System.out.println("No salary adjustment history.");
            return;
        }
        System.out.printf(TABLE_FORMAT,
                "Code", "Name", "Age", "Salary", "Status", "Date");
        for (SalaryHistory history : histories) {
            System.out.printf(TABLE_FORMAT,
                    history.getWorkerId(),
                    history.getWorkerName(),
                    history.getAge(),
                    SALARY_FORMAT.format(history.getSalary()),
                    history.getStatus(),
                    history.getDate().format(DATE_FORMATTER));
        }
    }
}
