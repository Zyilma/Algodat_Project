package algodat.stack;

/** Checks that {@code () [] {}} are balanced and properly nested. */
public final class ParenthesisChecker {
    private ParenthesisChecker() {
    }

    public static boolean check(String expr) {
        Stack<Character> s = new LinkedStack<>();
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                s.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (s.isEmpty()) return false;
                if (!cocok(s.pop(), c)) return false;
            }
        }
        return s.isEmpty();
    }

    private static boolean cocok(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}');
    }
}
