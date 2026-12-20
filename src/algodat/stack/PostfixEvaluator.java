package algodat.stack;

import java.util.EmptyStackException;

/** Evaluates integer postfix expressions produced by {@link InfixToPostfix}. */
public final class PostfixEvaluator {
    private PostfixEvaluator() {
    }

    /**
     * @throws IllegalArgumentException for malformed expressions
     * @throws ArithmeticException      for division/modulo by zero
     */
    public static int evaluate(String postfix) {
        Stack<Integer> s = new LinkedStack<>();
        try {
            for (int i = 0; i < postfix.length(); i++) {
                char c = postfix.charAt(i);
                if (c == ' ') {
                    continue;
                } else if (Character.isDigit(c)) {
                    int num = 0;
                    while (i < postfix.length() && Character.isDigit(postfix.charAt(i))) {
                        num = num * 10 + (postfix.charAt(i) - '0');
                        i++;
                    }
                    i--;
                    s.push(num);
                } else {
                    int b = s.pop();
                    int a = s.pop();
                    switch (c) {
                        case '+': s.push(a + b); break;
                        case '-': s.push(a - b); break;
                        case '*': s.push(a * b); break;
                        case '/': s.push(a / b); break;
                        case '%': s.push(a % b); break;
                        default: throw new IllegalArgumentException("Unknown operator '" + c + "'");
                    }
                }
            }
            int result = s.pop();
            if (!s.isEmpty()) throw new IllegalArgumentException("Malformed postfix: " + postfix);
            return result;
        } catch (EmptyStackException e) {
            throw new IllegalArgumentException("Malformed postfix: " + postfix, e);
        }
    }
}
