package checklist;

/**
 * Satu usulan penambahan lapisan (interface, abstract class, factory, wrapper, listener).
 *
 * Fieldnya sengaja berupa fakta yang bisa diperiksa, bukan opini:
 * berapa tempat yang ikut berubah, berapa implementasi yang ada,
 * apakah perubahannya sudah terjadi, dan apakah dibutuhkan saat testing.
 */
public class Proposal {

    private final String name;
    private final String condition;

    /** Berapa tempat di kode yang harus ikut diubah ketika kebutuhan ini berubah. */
    private int placesAffected = 1;

    /** Berapa implementasi yang benar-benar ada hari ini. */
    private int implementations = 1;

    /** Perubahan serupa sudah pernah terjadi, atau sudah pasti akan terjadi. */
    private boolean changeAlreadyHappenedOrCertain;

    /** Lapisan ini dibutuhkan agar bagian lain bisa diuji (diganti saat unit test). */
    private boolean neededForTesting;

    /** Alasannya hanya "siapa tahu nanti perlu". */
    private boolean justInCase;

    /** Class yang diusulkan hanya meneruskan panggilan tanpa menambah nilai. */
    private boolean onlyForwardsCalls;

    public Proposal(String name, String condition) {
        this.name = name;
        this.condition = condition;
    }

    public Proposal placesAffected(int value) {
        this.placesAffected = value;
        return this;
    }

    public Proposal implementations(int value) {
        this.implementations = value;
        return this;
    }

    public Proposal changeAlreadyHappenedOrCertain(boolean value) {
        this.changeAlreadyHappenedOrCertain = value;
        return this;
    }

    public Proposal neededForTesting(boolean value) {
        this.neededForTesting = value;
        return this;
    }

    public Proposal justInCase(boolean value) {
        this.justInCase = value;
        return this;
    }

    public Proposal onlyForwardsCalls(boolean value) {
        this.onlyForwardsCalls = value;
        return this;
    }

    public String name() {
        return name;
    }

    public String condition() {
        return condition;
    }

    public int placesAffected() {
        return placesAffected;
    }

    public int implementations() {
        return implementations;
    }

    public boolean changeAlreadyHappenedOrCertain() {
        return changeAlreadyHappenedOrCertain;
    }

    public boolean neededForTesting() {
        return neededForTesting;
    }

    public boolean justInCase() {
        return justInCase;
    }

    public boolean onlyForwardsCalls() {
        return onlyForwardsCalls;
    }
}
