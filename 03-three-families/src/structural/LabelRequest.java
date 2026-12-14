package structural;

/**
 * Bagian dari API pihak ketiga. Bentuknya tidak kita sukai, tetapi tidak boleh diubah.
 */
public class LabelRequest {

    private String kodeItem;
    private String alamat;

    public void setKodeItem(String kodeItem) {
        this.kodeItem = kodeItem;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getKodeItem() {
        return kodeItem;
    }

    public String getAlamat() {
        return alamat;
    }
}
