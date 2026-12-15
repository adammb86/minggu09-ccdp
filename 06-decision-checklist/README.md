# 06 — Apakah pattern ini layak?

> Slide 22–23: *Is the pattern earning its place?*, *4 questions before adding a layer*.
> Sekaligus alat bantu untuk Case 3 dan Case 4 tugas Self Reflection.

## Cara menjalankan

**IntelliJ IDEA:** buka folder `06-decision-checklist`, jalankan `week06.Main`.
Lihat [BUKA_DI_INTELLIJ.md](../BUKA_DI_INTELLIJ.md) untuk langkah detail.

**Terminal:**

```sh
./run.sh
```

## Idenya

Program ini **bukan** oracle yang tahu pattern terbaik. Fungsinya memaksa sebuah usulan
dinyatakan dalam fakta yang bisa diperiksa, bukan opini:

| Fakta | Field di `Proposal` |
| --- | --- |
| Berapa tempat ikut berubah saat kebutuhan berubah | `placesAffected` |
| Berapa implementasi yang benar-benar ada hari ini | `implementations` |
| Perubahannya sudah terjadi / sudah pasti terjadi | `changeAlreadyHappenedOrCertain` |
| Dibutuhkan agar bisa diuji | `neededForTesting` |
| Alasannya hanya "siapa tahu nanti" | `justInCase` |
| Class-nya hanya meneruskan panggilan | `onlyForwardsCalls` |

`PatternChecklist` menjawab empat pertanyaan slide 23 dari fakta-fakta itu,
lalu memberi putusan `KEEP` atau `SKIP` beserta alasannya.

## Hasil untuk lima rencana Case 3

| No | Rencana | Kondisi | Putusan |
| --- | --- | --- | --- |
| 1 | Lapisan Creational untuk kanal notifikasi | sudah terduplikasi di dua method | **KEEP** |
| 2 | Wrapper Structural untuk vendor label | penggantian sudah dijadwalkan | **KEEP** |
| 3 | Interface untuk aturan denda | satu aturan, tanpa rencana | **SKIP** |
| 4 | Lapisan Behavioral untuk laporan harian | satu penerima, tanpa rencana | **SKIP** |
| 5 | Interface untuk layanan email | satu implementasi, tapi perlu diganti saat test | **KEEP** |

Baris 3 dan 5 adalah yang paling menarik untuk didiskusikan di kelas: keduanya
"interface dengan satu implementasi", tetapi putusannya berlawanan. Pembedanya adalah
**apakah ada masalah hari ini** — testability termasuk masalah hari ini, "siapa tahu nanti"
tidak.

## Bonus: Case 4

Program juga menampilkan perbandingan prompt buruk vs prompt baik untuk AI, dan
tujuh langkah review kode hasil AI sebelum merge.

## Latihan

- Soal: [`exercise/EXERCISE.md`](exercise/EXERCISE.md)
- Kunci: [`exercise/KUNCI_JAWABAN.md`](exercise/KUNCI_JAWABAN.md) — buka **setelah** mengerjakan

Catatan: Latihan 1 sengaja dirancang agar **cacat programnya ketahuan**. Itu bagian dari
pelajarannya — checklist adalah alat bantu berpikir, bukan hakim.

## Checkpoint sebelum mengerjakan tugas (project 05)

1. Sebutkan tiga tanda pattern layak dan tiga tanda pattern berlebihan.
2. Kenapa rencana nomor 3 dan nomor 5 berbeda putusannya padahal sama-sama
   "interface dengan satu implementasi"?
3. Apa tiga unsur yang harus ada dalam prompt yang baik untuk AI?
