package algodat.demo;

import static algodat.demo.Checks.check;
import static algodat.demo.Checks.section;
import static algodat.demo.Checks.throwsEx;

import algodat.queue.CircularArrayQueue;
import algodat.queue.DoublyLinkedQueue;
import algodat.queue.LinkedQueue;
import algodat.queue.PriorityQueue;
import algodat.queue.Queue;
import algodat.stack.LinkedStack;
import algodat.stack.Stack;
import java.util.NoSuchElementException;

/** Demonstrates all queue implementations plus a stack+queue palindrome checker. */
public class QueueDemo {

    public static void main(String[] args) {
        run();
        Checks.finish();
    }

    /** Ignores case and non-alphanumerics; compares stack pops (reverse) against queue dequeues (forward). */
    public static boolean isPalindrome(String text) {
        Stack<Character> stack = new LinkedStack<>();
        Queue<Character> queue = new LinkedQueue<>();
        for (char c : text.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                char lower = Character.toLowerCase(c);
                stack.push(lower);
                queue.enqueue(lower);
            }
        }
        while (!stack.isEmpty()) {
            if (!stack.pop().equals(queue.dequeue())) return false;
        }
        return true;
    }

    public static void run() {
        Checks.module("Queue");
        System.out.println("################ QUEUE DEMO ################");

        section("CircularArrayQueue, capacity 5 (originally Queue/QueueDemo.java)");
        CircularArrayQueue<Integer> q = new CircularArrayQueue<>(5);
        System.out.println("[A] Enqueue 100, 200, 300, 400, 500");
        for (int v = 100; v <= 500; v += 100) q.enqueue(v);
        q.print();
        System.out.println("[B] Peek = " + q.peek() + ", size = " + q.size() + ", full? " + q.isFull());
        check("peek == 100, size == 5, full", q.peek() == 100 && q.size() == 5 && q.isFull());
        System.out.println("[C] Enqueue 600 when full:");
        check("enqueue on full throws IllegalStateException", throwsEx(IllegalStateException.class, () -> q.enqueue(600)));
        System.out.println("[D] Dequeue 2 times: " + q.dequeue() + ", " + q.dequeue());
        q.print();
        System.out.println("[E] Enqueue 600 and 700 (wraps around into the freed front slots):");
        q.enqueue(600);
        q.enqueue(700);
        q.print();
        check("wrap-around keeps FIFO order 300..700", q.size() == 5 && q.peek() == 300);
        System.out.println("[F] Empty the queue:");
        StringBuilder drained = new StringBuilder();
        while (!q.isEmpty()) drained.append(q.dequeue()).append(' ');
        System.out.println(drained.toString().trim());
        q.print();
        check("drained in order 300 400 500 600 700", drained.toString().equals("300 400 500 600 700 "));
        System.out.println("[G] Dequeue when empty:");
        check("dequeue on empty throws NoSuchElementException", throwsEx(NoSuchElementException.class, q::dequeue));

        section("LinkedQueue and DoublyLinkedQueue (unbounded, O(1))");
        Queue<String> linked = new LinkedQueue<>();
        Queue<String> doubly = new DoublyLinkedQueue<>();
        for (String s : new String[] {"a", "b", "c"}) {
            linked.enqueue(s);
            doubly.enqueue(s);
        }
        check("LinkedQueue is FIFO", linked.peek().equals("a") && linked.dequeue().equals("a")
                && linked.dequeue().equals("b") && linked.size() == 1);
        check("DoublyLinkedQueue is FIFO", doubly.peek().equals("a") && doubly.dequeue().equals("a")
                && doubly.dequeue().equals("b") && doubly.size() == 1);
        for (int i = 0; i < 10_000; i++) linked.enqueue("x" + i);
        check("LinkedQueue holds 10,001 items", linked.size() == 10_001);
        check("dequeue on empty LinkedQueue throws",
                throwsEx(NoSuchElementException.class, () -> new LinkedQueue<Integer>().dequeue()));
        check("dequeue on empty DoublyLinkedQueue throws",
                throwsEx(NoSuchElementException.class, () -> new DoublyLinkedQueue<Integer>().dequeue()));

        section("PriorityQueue (lower number = served first; FIFO among equals)");
        PriorityQueue<String> pq = new PriorityQueue<>();
        pq.enqueue("routine checkup", 3);
        pq.enqueue("broken arm", 2);
        pq.enqueue("cardiac arrest", 1);
        pq.enqueue("sprained ankle", 2);
        pq.enqueue("flu", 3);
        pq.print();
        StringBuilder order = new StringBuilder();
        while (!pq.isEmpty()) order.append(pq.dequeue()).append("; ");
        System.out.println("  served: " + order);
        check("served by priority, ties FIFO",
                order.toString().equals("cardiac arrest; broken arm; sprained ankle; routine checkup; flu; "));
        check("empty priority queue throws", throwsEx(NoSuchElementException.class, pq::dequeue));

        section("Palindrome checker (stack reverses, queue preserves)");
        String[] words = {"Katak", "A man, a plan, a canal: Panama", "Algoritma", "Kasur ini rusak", "", "x"};
        boolean[] expected = {true, true, false, true, true, true};
        for (int i = 0; i < words.length; i++) {
            boolean result = isPalindrome(words[i]);
            System.out.println("  \"" + words[i] + "\" -> " + (result ? "palindrome" : "not a palindrome"));
            check("isPalindrome(\"" + words[i] + "\") == " + expected[i], result == expected[i]);
        }
    }
}
