import java.util.Scanner;

public class CalculatorApp {
    private final CommandProcessor commandProcessor;

    public CalculatorApp(CommandProcessor commandProcessor) {
        this.commandProcessor = commandProcessor;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Java Programmer Calculator ===");
        System.out.println(commandProcessor.helpText());

        while (true) {
            System.out.print("\n[" + commandProcessor.getMode().name() + "] > ");
            if (!scanner.hasNextLine()) {
                break;
            }

            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String response = commandProcessor.process(line);
            System.out.println(response);

            if (commandProcessor.isExitCommand(line)) {
                return;
            }
        }
    }
}
