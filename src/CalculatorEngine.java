public class CalculatorEngine implements Calculator {
    @Override
    public long calculate(long left, String op, long right) {
        switch (op) {
            case "+":
                return left + right;
            case "-":
                return left - right;
            case "*":
                return left * right;
            case "/":
                ensureNonZero(right);
                return left / right;
            case "%":
                ensureNonZero(right);
                return left % right;
            case "&":
                return left & right;
            case "|":
                return left | right;
            case "^":
                return left ^ right;
            case "<<":
                return left << right;
            case ">>":
                return left >> right;
            default:
                throw new IllegalArgumentException("Unknown operator: " + op);
        }
    }

    private void ensureNonZero(long value) {
        if (value == 0) {
            throw new IllegalArgumentException("Division by zero.");
        }
    }
}
