package after;

/**
 * Manfaat tambahan wrapper: saat unit test, vendor sungguhan tidak perlu dipanggil.
 * Ini alasan yang sah hari ini, bukan tebakan masa depan.
 */
public class PencetakLabelPalsu implements PencetakLabel {

    private int jumlahCetak;

    @Override
    public void cetak(String kodeItem) {
        jumlahCetak++;
        System.out.println("      [label-palsu] tidak mencetak apa pun, hanya mencatat " + kodeItem);
    }

    public int jumlahCetak() {
        return jumlahCetak;
    }
}
