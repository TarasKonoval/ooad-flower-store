package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours with their hex codes. An enum lets only these four values in, unlike a
 * {@code setColor(String)} that would accept "", "redd" or null.
 */
public enum FlowerColor {
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF"),
    YELLOW("#FFFF00");

    private final String code;

    FlowerColor(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }
}
