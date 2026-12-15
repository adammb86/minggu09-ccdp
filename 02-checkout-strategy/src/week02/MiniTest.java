package week02;

/**
 * Test manual seadanya, tanpa library.
 * Tujuannya hanya membuktikan klaim slide 13: "each rule can be tested alone".
 */
public final class MiniTest {

    private static int pass;
    private static int fail;

    private MiniTest() {
    }

    public static void assertClose(String what, double expected, double actual) {
        boolean ok = Math.abs(expected - actual) < 0.001;
        if (ok) {
            pass++;
        } else {
            fail++;
        }
        System.out.printf("    [%s] %-34s harap %,.0f dapat %,.0f%n",
                ok ? "LULUS" : "GAGAL", what, expected, actual);
    }

    public static void summary() {
        System.out.printf("    Hasil: %d lulus, %d gagal%n", pass, fail);
        pass = 0;
        fail = 0;
    }
}
