package ui;

import bo.EBankBO;
import controller.EbankController;

public class Main {

    public static void main(String[] args) {

        EBankBO ebankBO = new EBankBO();

        EbankController controller =
                new EbankController(ebankBO);

        EbankView view = new EbankView(controller);

        view.run();
    }
}