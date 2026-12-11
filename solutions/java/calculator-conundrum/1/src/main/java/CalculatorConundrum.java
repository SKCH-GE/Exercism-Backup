class CalculatorConundrum {

    public String calculate(int operand1, int operand2, String operation)
            throws IllegalOperationException {

        if (operation == null) {
            throw new IllegalArgumentException("Operation cannot be null");
        }

        if (operation.isEmpty()) {
            throw new IllegalArgumentException("Operation cannot be empty");
        }
        
        return switch (operation) {
            case "+" -> "%d + %d = %d".formatted(operand1, operand2, operand1 + operand2);

            case "*" -> "%d * %d = %d".formatted(operand1, operand2, operand1 * operand2);

            case "/" -> {
                            try {
                                yield "%d / %d = %d".formatted(operand1, operand2, operand1 / operand2);
                            } catch (ArithmeticException e) {
                                throw new IllegalOperationException("Division by zero is not allowed", e);
                            }
                        }

            default -> throw new IllegalOperationException(
                "Operation '%s' does not exist".formatted(operation)
            );
        };
    }
}