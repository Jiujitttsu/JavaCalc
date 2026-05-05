import java.util.Locale;

public class NumberFormatter {
    public Long parseNumber(String token, Mode mode) {
        try {
            return Long.parseLong(token, mode.radix());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public String formatByMode(long value, Mode mode) {
        switch (mode) {
            case HEX:
                return Long.toHexString(value).toUpperCase(Locale.ROOT);
            case DEC:
                return Long.toString(value);
            case OCT:
                return Long.toOctalString(value);
            case BIN:
                return Long.toBinaryString(value);
            default:
                return Long.toString(value);
        }
    }

    public String formatAllBases(long value) {
        return "HEX : " + Long.toHexString(value).toUpperCase(Locale.ROOT) + System.lineSeparator()
                + "DEC : " + value + System.lineSeparator()
                + "OCT : " + Long.toOctalString(value) + System.lineSeparator()
                + "BIN : " + Long.toBinaryString(value);
    }
}
