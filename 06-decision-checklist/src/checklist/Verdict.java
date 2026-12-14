package checklist;

import java.util.ArrayList;
import java.util.List;

/** Hasil penilaian satu usulan. */
public class Verdict {

    private final boolean keep;
    private final List<String> reasonsKeep = new ArrayList<>();
    private final List<String> reasonsSkip = new ArrayList<>();
    private final List<String> answers = new ArrayList<>();

    Verdict(boolean keep) {
        this.keep = keep;
    }

    void keepBecause(String reason) {
        reasonsKeep.add(reason);
    }

    void skipBecause(String reason) {
        reasonsSkip.add(reason);
    }

    void answer(String answer) {
        answers.add(answer);
    }

    public boolean keep() {
        return keep;
    }

    public String decision() {
        return keep ? "KEEP" : "SKIP";
    }

    public List<String> reasonsKeep() {
        return reasonsKeep;
    }

    public List<String> reasonsSkip() {
        return reasonsSkip;
    }

    public List<String> answers() {
        return answers;
    }
}
