package algodat.demo;

import static algodat.demo.Checks.check;
import static algodat.demo.Checks.section;
import static algodat.demo.Checks.throwsEx;

import algodat.stack.ArrayStack;
import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;
import algodat.stack.ParenthesisChecker;
import algodat.stack.PostfixEvaluator;
import algodat.stack.Stack;
import java.util.EmptyStackException;

/** Demonstrates ArrayStack, LinkedStack, parenthesis checking and infix-to-postfix evaluation. */
public class StackDemo {

    public static void main(String[] args) {
        run();
        Checks.finish();
    }

    public static void run() {
        Checks.module("Stack");
        System.out.println("################ STACK DEMO ################");

        section("ArrayStack (fixed capacity 3) and LinkedStack (unbounded)");
        ArrayStack<Integer> array = new ArrayStack<>(3);
        array.push(1);
        array.push(2);
        array.push(3);
        check("full after 3 pushes", array.isFull() && array.size() == 3);
        check("push on full throws IllegalStateException", throwsEx(IllegalStateException.class, () -> array.push(4)));
        check("pop order 3, 2, 1 (LIFO)", array.pop() == 3 && array.pop() == 2 && array.peek() == 1 && array.pop() == 1);
        check("pop on empty throws EmptyStackException", throwsEx(EmptyStackException.class, array::pop));

        Stack<String> linked = new LinkedStack<>();
        for (int i = 1; i <= 1000; i++) linked.push("item" + i);
        check("LinkedStack grows past any fixed capacity (1000 items), peek == item1000",
                linked.size() == 1000 && linked.peek().equals("item1000"));
        check("LinkedStack pops in reverse order", linked.pop().equals("item1000") && linked.pop().equals("item999"));
        check("peek on empty LinkedStack throws EmptyStackException",
                throwsEx(EmptyStackException.class, () -> new LinkedStack<Integer>().peek()));

        section("INFIX PROCESSOR (originally stack/Main.java)");
        String[] soal = {
            "(3 + 4) * 2", "3 + 4 * 2", "10 + 2 * (6 - 4) / 2", "100 / (5 + 5) - 3", "((2 + 3) * 4", "(5 + 3]"
        };
        String[] expectedPostfix = {"3 4 + 2 *", "3 4 2 * +", "10 2 6 4 - * 2 / +", "100 5 5 + / 3 -", null, null};
        int[] expectedValue = {14, 11, 12, 7, 0, 0};
        for (int i = 0; i < soal.length; i++) {
            System.out.println("Infix   : " + soal[i]);
            if (!ParenthesisChecker.check(soal[i])) {
                System.out.println("Kurung  : TIDAK seimbang\n");
                check("'" + soal[i] + "' rejected as unbalanced", expectedPostfix[i] == null);
                continue;
            }
            System.out.println("Kurung  : seimbang");
            String postfix = InfixToPostfix.convert(soal[i]);
            int result = PostfixEvaluator.evaluate(postfix);
            System.out.println("Postfix : " + postfix);
            System.out.println("Hasil   : " + result + "\n");
            check("'" + soal[i] + "' -> '" + postfix + "' = " + result,
                    postfix.equals(expectedPostfix[i]) && result == expectedValue[i]);
        }

        section("Edge cases");
        check("{[()]} is balanced, ([)] is not", ParenthesisChecker.check("{[()]}") && !ParenthesisChecker.check("([)]"));
        check("closing bracket first is unbalanced", !ParenthesisChecker.check(")("));
        check("multi-digit numbers and modulo: 123 % 10 + 7 = 10",
                PostfixEvaluator.evaluate(InfixToPostfix.convert("123 % 10 + 7")) == 10);
        check("unbalanced infix throws IllegalArgumentException in convert",
                throwsEx(IllegalArgumentException.class, () -> InfixToPostfix.convert("(1 + 2")));
        check("malformed postfix throws IllegalArgumentException",
                throwsEx(IllegalArgumentException.class, () -> PostfixEvaluator.evaluate("1 +")));
        check("division by zero throws ArithmeticException",
                throwsEx(ArithmeticException.class, () -> PostfixEvaluator.evaluate("4 0 /")));
    }
}
