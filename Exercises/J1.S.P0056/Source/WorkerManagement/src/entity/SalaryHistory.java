package entity;

import java.time.LocalDate;

public final class SalaryHistory implements Comparable<SalaryHistory> {

    private final String workerId;
    private final String workerName;
    private final int age;
    private final double salary;
    private final SalaryStatus status;
    private final LocalDate date;

    public SalaryHistory(final Worker worker, final SalaryStatus salaryStatus,
            final LocalDate adjustDate) {
        if (worker == null) {
            throw new IllegalArgumentException("Worker must not be null.");
        }
        if (salaryStatus == null) {
            throw new IllegalArgumentException(
                    "Salary status must not be null.");
        }
        if (adjustDate == null) {
            throw new IllegalArgumentException("Date must not be null.");
        }
        this.workerId = worker.getId();
        this.workerName = worker.getName();
        this.age = worker.getAge();
        this.salary = worker.getSalary();
        this.status = salaryStatus;
        this.date = adjustDate;
    }

    public String getWorkerId() {
        return workerId;
    }

    public String getWorkerName() {
        return workerName;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    public SalaryStatus getStatus() {
        return status;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public int compareTo(final SalaryHistory other) {
        return this.workerId.compareToIgnoreCase(other.workerId);
    }
}
