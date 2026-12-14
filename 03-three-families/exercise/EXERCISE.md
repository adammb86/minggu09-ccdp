# Latihan 03 — Menentukan keluarga pattern

Format jawaban mengikuti studi kasus di slide: **gejala → akar masalah → keluarga**.

## Latihan 1: tiga potongan kode

### Potongan A

```java
class ReportService {
    void kirimLaporanHarian() {
        String isi = susunLaporan();
        if (format.equals("pdf")) {
            new PdfWriter().tulis(isi);
        } else if (format.equals("excel")) {
            new ExcelWriter().tulis(isi);
        }
    }
}
// Blok if yang sama juga ada di kirimLaporanBulanan() dan kirimLaporanTahunan().
```

| | Jawaban |
| --- | --- |
| Gejala | |
| Akar masalah | |
| Keluarga | |
| Yang Anda tambahkan | |

### Potongan B

```java
class PaymentService {
    void bayar(double jumlah) {
        MidtransPayload p = new MidtransPayload();
        p.setGross(jumlah * 100);          // vendor memakai satuan sen
        p.setCurrency("IDR");
        p.setTimestampMillis(System.currentTimeMillis());
        new MidtransGateway().charge(p);
    }
}
// Semester depan gateway diganti ke Xendit, dengan API yang berbeda.
```

| | Jawaban |
| --- | --- |
| Gejala | |
| Akar masalah | |
| Keluarga | |
| Yang Anda tambahkan | |

### Potongan C

```java
class OrderService {
    void selesaikan(Order order) {
        invoice.terbitkan(order);
        email.kirimStruk(order);
        gudang.siapkanPengiriman(order);
        akuntansi.catat(order);
        loyalty.tambahPoin(order);
        // minggu lalu bertambah dua baris, minggu ini bertambah satu lagi
    }
}
```

| | Jawaban |
| --- | --- |
| Gejala | |
| Akar masalah | |
| Keluarga | |
| Yang Anda tambahkan | |

## Latihan 2: kerjakan di kode

Pilih **satu** potongan di atas, lalu buat folder baru di `src/` dan implementasikan
versi before dan after-nya, mengikuti gaya project ini (ada `Main` yang mencetak
perbandingan).

## Latihan 3: pertanyaan jebakan

`SenderFactory` masih punya `switch`. Seorang teman berkata:
*"Berarti kita cuma memindahkan if/else, tidak menyelesaikan apa-apa."*

Jawab dengan tiga alasan konkret, dan sebutkan satu kondisi di mana teman Anda **benar**.
