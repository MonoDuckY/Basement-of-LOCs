package controller;

import bo.WorkerBO;
import bo.WorkerInputer;
import entity.SalaryHistory;
import entity.SalaryStatus;
import entity.Worker;
import java.util.List;

public final class WorkerController {

    private final WorkerBO workerBO;
    private final WorkerInputer workerInputer;

    public WorkerController() {
        this.workerBO = new WorkerBO();
        this.workerInputer = new WorkerInputer();
    }

    public boolean addWorker() throws Exception {
        Worker worker = workerInputer.inputWorker();
        return workerBO.addWorker(worker);
    }

    public boolean increaseSalary() throws Exception {
        return adjustSalary(SalaryStatus.UP);
    }

    public boolean decreaseSalary() throws Exception {
        return adjustSalary(SalaryStatus.DOWN);
    }

    public List<SalaryHistory> getInfomationSalary() {
        return workerBO.getInfomationSalary();
    }

    private boolean adjustSalary(final SalaryStatus status) throws Exception {
        String code = workerInputer.inputWorkerCode();
        double amount = workerInputer.inputSalaryAmount();
        return workerBO.changeSalary(status, code, amount);
    }
}
