package algodat.demo;

import java.util.LinkedHashMap;
import java.util.Map;

/** Tiny self-check helper used by the demos: prints PASS/FAIL lines and keeps per-module totals. */
final class Checks {
    private static final Map<String, int[]> MODULES = new LinkedHashMap<>();
    private static int[] current = new int[2];

    private Checks() {
    }

    static void module(String name) {
        current = MODULES.computeIfAbsent(name, k -> new int[2]);
    }

    static void section(String title) {
        System.out.println();
        System.out.println("--- " + title + " ---");
    }

    static void check(String description, boolean ok) {
        current[1]++;
        if (ok) current[0]++;
        System.out.println("  [" + (ok ? "PASS" : "FAIL") + "] " + description);
    }

    /** @return {@code true} if running {@code action} throws exactly an instance of {@code type} */
    static boolean throwsEx(Class<? extends Throwable> type, Runnable action) {
        try {
            action.run();
            return false;
        } catch (Throwable t) {
            return type.isInstance(t);
        }
    }

    /** Prints the per-module summary table and exits with status 1 if any check failed. */
    static void finish() {
        int passed = 0;
        int total = 0;
        System.out.println();
        System.out.println("==================== CHECK SUMMARY ====================");
        for (Map.Entry<String, int[]> e : MODULES.entrySet()) {
            System.out.printf("  %-12s %3d / %-3d %s%n", e.getKey(), e.getValue()[0], e.getValue()[1],
                    e.getValue()[0] == e.getValue()[1] ? "OK" : "FAILED");
            passed += e.getValue()[0];
            total += e.getValue()[1];
        }
        System.out.println("  TOTAL        " + passed + " / " + total
                + (passed == total ? "  -> ALL CHECKS PASSED" : "  -> FAILURES PRESENT"));
        System.out.println("=======================================================");
        if (passed != total) System.exit(1);
    }
}
