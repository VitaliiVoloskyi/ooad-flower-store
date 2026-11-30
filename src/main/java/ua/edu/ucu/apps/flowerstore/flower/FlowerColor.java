package ua.edu.ucu.apps.flowerstore.flower;

/** Flower colours; each colour knows its hex code, returned by {@link #toString()}. */
public enum FlowerColor {
    RED("#FF0000"), BLUE("#0000FF"), WHITE("#FFFFFF"), YELLOW("#FFFF00");

    private final String code;

    FlowerColor(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }
}
