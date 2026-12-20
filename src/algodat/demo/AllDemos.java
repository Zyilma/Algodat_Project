package algodat.demo;

/** Runs every module demo in sequence and prints a combined check summary (exit status 1 on any failure). */
public class AllDemos {
    public static void main(String[] args) {
        LinkedListDemo.run();
        System.out.println();
        SortingDemo.run();
        System.out.println();
        StackDemo.run();
        System.out.println();
        QueueDemo.run();
        System.out.println();
        TreeDemo.run();
        System.out.println();
        GraphDemo.run();
        Checks.finish();
    }
}
