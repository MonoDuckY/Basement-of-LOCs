package bo;

import entity.SalaryHistory;
import entity.SalaryStatus;
import entity.Worker;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class WorkerBO {

    private final List<Worker> workers;
    private final List<SalaryHistory> salaryHistories;

    public WorkerBO() {
        this.workers = new ArrayList<Worker>();
        this.salaryHistories = new ArrayList<SalaryHistory>();
    }

    public boolean addWorker(final Worker worker) throws Exception {
        if (worker == null) {
            throw new Exception("Worker must not be null.");
        }
        if (isBlank(worker.getId())) {
            throw new Exception("Code must not be empty.");
        }
        if (isBlank(worker.getName())) {
            throw new Exception("Name must not be empty.");
        }
        if (isBlank(worker.getWorkLocation())) {
            throw new Exception("Work location must not be empty.");
        }
        if (worker.getAge() < Worker.MIN_AGE
                || worker.getAge() > Worker.MAX_AGE) {
            throw new Exception("Age must be in range "
                    + Worker.MIN_AGE + " to " + Worker.MAX_AGE + ".");
        }
        if (!Double.isFinite(worker.getSalary()) || worker.getSalary() <= 0) {
            throw new Exception("Salary must be greater than 0.");
        }
        if (findWorkerByCode(worker.getId()) != null) {
            throw new Exception("Code '" + worker.getId()
                    + "' already exists.");
        }
        return workers.add(worker);
    }

    public boolean changeSalary(final SalaryStatus status, final String code,
            final double amount) throws Exception {
        if (status == null) {
            throw new Exception("Salary status must not be null.");
        }
        if (isBlank(code)) {
            throw new Exception("Code must not be empty.");
        }
        if (!Double.isFinite(amount) || amount <= 0) {
            throw new Exception("Amount must be greater than 0.");
        }
        Worker worker = findWorkerByCode(code);
        if (worker == null) {
            throw new Exception("Worker code '" + code.trim()
                    + "' does not exist.");
        }
        double newSalary;
        if (status == SalaryStatus.UP) {
            newSalary = worker.getSalary() + amount;
        } else {
            if (amount >= worker.getSalary()) {
                throw new Exception("Decrease amount must be less than "
                        + "current salary (" + worker.getSalary() + ").");
            }
            newSalary = worker.getSalary() - amount;
        }
        worker.setSalary(newSalary);
        salaryHistories.add(new SalaryHistory(worker, status, LocalDate.now()));
        return true;
    }

    public List<SalaryHistory> getInfomationSalary() {
        List<SalaryHistory> sorted =
                new ArrayList<SalaryHistory>(salaryHistories);
        Collections.sort(sorted);
        return Collections.unmodifiableList(sorted);
    }

    private Worker findWorkerByCode(final String code) {
        String trimmedCode = code.trim();
        for (Worker worker : workers) {
            if (worker.getId().equalsIgnoreCase(trimmedCode)) {
                return worker;
            }
        }
        return null;
    }

    private boolean isBlank(final String value) {
        return value == null || value.trim().isEmpty();
    }
}
