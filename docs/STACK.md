<table>
<tr>
<td><a href="../README.md">Overview</a></td>
<td><a href="LINKED_LIST.md">Linked Lists</a></td>
<td><a href="SORTING.md">Sorting</a></td>
<td>[ Stack ]</td>
<td><a href="QUEUE.md">Queue</a></td>
<td><a href="TREE.md">Tree</a></td>
<td><a href="GRAPH.md">Graph</a></td>
<td><a href="TECHNICAL_REPORT.md">Report</a></td>
</tr>
</table>

---

# Stack (`algodat.stack`)

Package `algodat.stack`: the `Stack` ADT, two implementations and three expression utilities built on it.

## Overview

| Class | Role | Key Algorithm / Data Structure |
|---|---|---|
| `Stack<T>` | LIFO ADT (interface) | `push`, `pop`, `peek`, `isEmpty`, `size` |
| `ArrayStack<T>` | Fixed-capacity stack | Backed by an array (the original design, now generic) |
| `LinkedStack<T>` | Unbounded stack | **Composes** a `SinglyLinkedList` whose head is the top |
| `InfixToPostfix` | Expression converter | Shunting-yard on integer infix expressions (`+ - * / %`, parentheses) |
| `ParenthesisChecker` | Balance checker | Stack matching of `()`, `[]`, `{}` |
| `PostfixEvaluator` | Expression evaluator | Evaluates the postfix string produced by `InfixToPostfix` |

## API Reference

- `void push(T value)` — Add on top. `ArrayStack` throws `IllegalStateException` when full
- `T pop()` — Remove and return the top; `EmptyStackException` if empty
- `T peek()` — Return the top without removing it; `EmptyStackException` if empty
- `boolean isEmpty()` — `true` when there are no elements
- `int size()` — Number of elements
- `new ArrayStack<>(int capacity)` — Capacity must be greater than 0
- `ArrayStack.isFull()` — `true` when `size() == capacity`
- `new LinkedStack<>()` — Empty, unbounded stack
- `static String InfixToPostfix.convert(String infix)` — Returns tokens separated by single spaces, e.g. `"3 4 + 2 *"`. Multi-digit numbers are supported. Throws `IllegalArgumentException` for unbalanced parentheses or unsupported characters
- `static boolean ParenthesisChecker.check(String expr)` — `true` if every bracket is closed by the matching type in the right order
- `static int PostfixEvaluator.evaluate(String postfix)` — Throws `IllegalArgumentException` for malformed input and `ArithmeticException` for division or modulo by zero

## Time & Space Complexity

| Operation | `ArrayStack` | `LinkedStack` |
|---|---|---|
| `push` / `pop` / `peek` | O(1) | O(1) |
| `isEmpty` / `size` | O(1) | O(1) |
| Space | O(capacity) | O(n) |

| Utility | Time | Space |
|---|---|---|
| `InfixToPostfix.convert` | O(n) | O(n) |
| `ParenthesisChecker.check` | O(n) | O(n) |
| `PostfixEvaluator.evaluate` | O(n) | O(n) |

## Java Usage Example

```java
import algodat.stack.InfixToPostfix;
import algodat.stack.LinkedStack;
import algodat.stack.ParenthesisChecker;
import algodat.stack.PostfixEvaluator;
import algodat.stack.Stack;

public class Example {
    public static void main(String[] args) {
        Stack<String> stack = new LinkedStack<>();
        stack.push("first");
        stack.push("second");
        System.out.println(stack.pop());           // second

        String infix = "10 + 2 * (6 - 4) / 2";
        if (ParenthesisChecker.check(infix)) {
            String postfix = InfixToPostfix.convert(infix);
            System.out.println(postfix);                              // 10 2 6 4 - * 2 / +
            System.out.println(PostfixEvaluator.evaluate(postfix));   // 12
        }
    }
}
```

## Run the Demo

```bash
java -cp out test.StackDemo
```

---

[← Prev: Sorting](SORTING.md) | [Home](../README.md) | [Next: Queue →](QUEUE.md)
