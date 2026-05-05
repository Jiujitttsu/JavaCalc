public class CommandProcessor {
    private final Calculator calculator;
    private final NumberFormatter formatter;
    private Mode mode = Mode.DEC;

    public CommandProcessor(Calculator calculator, NumberFormatter formatter) {
        this.calculator = calculator;
        this.formatter = formatter;
    }

    public Mode getMode() {
        return mode;
    }

    public String process(String line) {
        String[] parts = line.trim().split("\\s+");
        String command = parts[0].toLowerCase();

        switch (command) {
            case "help":
                return helpText();
            case "mode":
                return handleMode(parts);
            case "calc":
                return handleCalc(parts);
            case "show":
                return handleShow(parts);
            case "exit":
            case "quit":
                return "Bye!";
            default:
                return "Unknown command. Type 'help'.";
        }
    }

    public boolean isExitCommand(String line) {
        String normalized = line.trim().toLowerCase();
        return "exit".equals(normalized) || "quit".equals(normalized);
    }

    private String handleMode(String[] parts) {
        if (parts.length != 2) {
            return "Usage: mode <hex|dec|oct|bin>";
        }

        Mode parsedMode = Mode.fromString(parts[1]);
        if (parsedMode == null) {
            return "Unknown mode. Use hex/dec/oct/bin.";
        }

        mode = parsedMode;
        return "Mode switched to " + mode.name();
    }

    private String handleCalc(String[] parts) {
        if (parts.length != 4) {
            return "Usage: calc <a> <op> <b>\nOps: + - * / % & | ^ << >>";
        }

        Long left = formatter.parseNumber(parts[1], mode);
        Long right = formatter.parseNumber(parts[3], mode);
        if (left == null || right == null) {
            return "Invalid number for current mode.";
        }

        try {
            long result = calculator.calculate(left, parts[2], right);
            return "Result in current mode: " + formatter.formatByMode(result, mode)
                    + System.lineSeparator()
                    + formatter.formatAllBases(result);
        } catch (IllegalArgumentException ex) {
            return ex.getMessage();
        }
    }

    private String handleShow(String[] parts) {
        if (parts.length != 2) {
            return "Usage: show <number>";
        }

        Long value = formatter.parseNumber(parts[1], mode);
        if (value == null) {
            return "Invalid number for current mode: " + parts[1];
        }
        return formatter.formatAllBases(value);
    }

    public String helpText() {
        return "Commands:\n"
                + "  help\n"
                + "  mode <hex|dec|oct|bin>\n"
                + "  calc <a> <op> <b>     (ops: + - * / % & | ^ << >>)\n"
                + "  show <number>         (shows value in all bases)\n"
                + "  exit\n"
                + "\nExamples:\n"
                + "  mode hex\n"
                + "  calc A + 5\n"
                + "  calc FF & 0F\n"
                + "  mode dec\n"
                + "  calc 10 << 2";
    }
}
