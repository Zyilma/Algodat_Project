package algodat.stack;

/** Shunting-yard conversion of integer infix expressions ({@code + - * / %}, parentheses) to postfix. */
public final class InfixToPostfix {
    private InfixToPostfix() {
    }

    private static int priority(char op) {
        if (op == '*' || op == '/' || op == '%') return 2;
        if (op == '+' || op == '-') return 1;
        return 0;
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '%';
    }

    /**
     * @return postfix tokens separated by single spaces, e.g. {@code "3 4 + 2 *"}
     * @throws IllegalArgumentException on unbalanced parentheses or unsupported characters
     */
    public static String convert(String infix) {
        Stack<Character> ops = new LinkedStack<>();
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            if (c == ' ') {
                continue;
            } else if (Character.isDigit(c)) {
                while (i < infix.length() && Character.isDigit(infix.charAt(i))) {
                    out.append(infix.charAt(i));
                    i++;
                }
                i--;
                out.append(' ');
            } else if (c == '(') {
                ops.push(c);
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    out.append(ops.pop()).append(' ');
                }
                if (ops.isEmpty()) throw new IllegalArgumentException("Unbalanced ')' in: " + infix);
                ops.pop();
            } else if (isOperator(c)) {
                while (!ops.isEmpty() && priority(ops.peek()) >= priority(c)) {
                    out.append(ops.pop()).append(' ');
                }
                ops.push(c);
            } else {
                throw new IllegalArgumentException("Unsupported character '" + c + "' in: " + infix);
            }
        }
        while (!ops.isEmpty()) {
            char op = ops.pop();
            if (op == '(') throw new IllegalArgumentException("Unbalanced '(' in: " + infix);
            out.append(op).append(' ');
        }
        return out.toString().trim();
    }
}
