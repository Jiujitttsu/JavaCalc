public class Main {
    public static void main(String[] args) {
        Calculator calculator = new CalculatorEngine();
        CommandProcessor commandProcessor = new CommandProcessor(calculator, new NumberFormatter());
        CalculatorApp app = new CalculatorApp(commandProcessor);
        app.run();
    }
}
