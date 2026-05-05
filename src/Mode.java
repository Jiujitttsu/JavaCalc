import java.util.Locale;

public enum Mode {
    HEX(16),
    DEC(10),
    OCT(8),
    BIN(2);

    private final int radix;

    Mode(int radix) {
        this.radix = radix;
    }

    public int radix() {
        return radix;
    }

    public static Mode fromString(String raw) {
        switch (raw.toLowerCase(Locale.ROOT)) {
            case "hex":
                return HEX;
            case "dec":
                return DEC;
            case "oct":
                return OCT;
            case "bin":
                return BIN;
            default:
                return null;
        }
    }
}
