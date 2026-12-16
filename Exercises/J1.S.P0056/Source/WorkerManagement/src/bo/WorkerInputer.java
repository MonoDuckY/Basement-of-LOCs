package bo;

import entity.Worker;
import utils.ValidatedInput;

public final class WorkerInputer {

    public Worker inputWorker() {
        String code = inputWorkerCode();
        String name = ValidatedInput.getNonEmptyString(
                "Enter Name: ",
                "Name must not be empty.");
        int age = ValidatedInput.getIntInRange(
                "Enter Age: ",
                Worker.MIN_AGE,
                Worker.MAX_AGE,
                "Age must be an integer in range "
                        + Worker.MIN_AGE + " to " + Worker.MAX_AGE + ".");
        double salary = ValidatedInput.getPositiveDouble(
                "Enter Salary: ",
                "Salary must be a number greater than 0.");
        String workLocation = ValidatedInput.getNonEmptyString(
                "Enter work location: ",
                "Work location must not be empty.");
        return new Worker(code, name, age, salary, workLocation);
    }

    public String inputWorkerCode() {
        return ValidatedInput.getNonEmptyString(
                "Enter Code: ",
                "Code must not be empty.");
    }

    public double inputSalaryAmount() {
        return ValidatedInput.getPositiveDouble(
                "Enter Salary: ",
                "Amount must be a number greater than 0.");
    }
}
