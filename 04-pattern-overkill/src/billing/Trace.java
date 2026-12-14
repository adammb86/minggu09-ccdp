package billing;

import java.util.ArrayList;
import java.util.List;

/**
 * Pencatat "jejak baca": berapa file yang harus dibuka sebelum menemukan rumusnya.
 *
 * Ini bukan bagian dari logika denda. Fungsinya hanya mengukur biaya membaca,
 * yaitu hal yang dibahas slide 21.
 */
public final class Trace {

    private static final List<String> steps = new ArrayList<>();

    private Trace() {
    }

    public static void step(String file, String what) {
        steps.add(file + "  ->  " + what);
    }

    public static void reset() {
        steps.clear();
    }

    public static int count() {
        return steps.size();
    }

    public static void print(String title) {
        System.out.println("    " + title);
        int no = 1;
        for (String step : steps) {
            System.out.printf("      %d. %s%n", no++, step);
        }
        System.out.printf("      total %d file dibuka%n", steps.size());
    }
}
