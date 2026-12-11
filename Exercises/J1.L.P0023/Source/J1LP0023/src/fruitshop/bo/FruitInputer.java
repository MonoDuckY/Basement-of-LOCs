package fruitshop.bo;

import fruitshop.entity.Fruit;
import fruitshop.utils.ValidatedInput;

public final class FruitInputer {

    private static final String NAME_PROMPT = "Input Fruit name: ";
    private static final String PRICE_PROMPT = "Input Fruit price: ";
    private static final String QUANTITY_PROMPT = "Input Fruit quantity: ";
    private static final String ORIGIN_PROMPT = "Input Fruit origin: ";
    private static final String CONTINUE_PROMPT =
            "Do you want to continue (Y/N)? ";
    private static final String ITEM_PROMPT = "Please choose item: ";
    private static final String ORDER_QUANTITY_PROMPT =
            "Please input quantity: ";
    private static final String ORDER_NOW_PROMPT =
            "Do you want to order now (Y/N) ";
    private static final String CUSTOMER_NAME_PROMPT = "Input your name: ";
    private static final int MAX_STOCK = 1000;

    private final ValidatedInput input;

    public FruitInputer(final ValidatedInput validatedInput) {
        this.input = validatedInput;
    }

    public Fruit inputFruit() {
        Fruit fruit = new Fruit();
        fruit.setFruitName(input.readNonEmpty(NAME_PROMPT));
        fruit.setPrice(input.readPositiveDouble(PRICE_PROMPT));
        fruit.setQuantity(input.readInt(QUANTITY_PROMPT, 1, MAX_STOCK));
        fruit.setOrigin(input.readNonEmpty(ORIGIN_PROMPT));
        return fruit;
    }

    public boolean askContinueCreating() {
        return input.readYesNo(CONTINUE_PROMPT);
    }

    public int inputItemChoice(final int maxItem) {
        return input.readInt(ITEM_PROMPT, 1, maxItem);
    }

    public int inputOrderQuantity(final int available) {
        return input.readInt(ORDER_QUANTITY_PROMPT, 1, available);
    }

    public boolean askOrderNow() {
        return input.readYesNo(ORDER_NOW_PROMPT);
    }

    public String inputCustomerName() {
        return input.readNonEmpty(CUSTOMER_NAME_PROMPT);
    }
}
