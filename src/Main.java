public class Main {
    public static void main(String[] args) {
        CalculatorApp app = new CalculatorApp(new CommandProcessor(new CalculatorEngine(), new NumberFormatter()));
        app.run();
    }
}
