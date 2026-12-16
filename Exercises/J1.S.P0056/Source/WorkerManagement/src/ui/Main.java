package ui;

import controller.WorkerController;

public final class Main {

    private Main() {
    }

    public static void main(final String[] args) {
        WorkerController controller = new WorkerController();
        WorkerUI workerUI = new WorkerUI(controller);
        workerUI.run();
    }
}
