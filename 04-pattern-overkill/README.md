# 04 — Kapan sebuah pattern berlebihan

> Slide 20–21 dan 23: *When a pattern is too much*, *The cost of an abstraction*,
> *4 questions before adding a layer*.

Satu aturan denda: **1% per hari**, tidak ada rencana berubah.
Dua desain menghitungnya, dengan hasil yang persis sama.

## Cara menjalankan

**IntelliJ IDEA:** buka folder `04-pattern-overkill`, jalankan `week04.Main`.
Lihat [BUKA_DI_INTELLIJ.md](../BUKA_DI_INTELLIJ.md) untuk langkah detail.

**Terminal:**

```sh
./run.sh
```

## Dua desain

```
DESAIN A                          DESAIN B
LateFeeCalculator                 PenaltyService
+calculate(bill, days): double    -factory
                                  +fee(bill, days)
                                        |
                                  PenaltyRuleFactory
                                  +create(): PenaltyRule
                                        | creates
                                  «interface» PenaltyRule
                                  +apply(bill, days)
                                        ^
                                  DailyPenaltyRule
                                  +apply(bill, days)
```

## Yang dibuktikan program

1. **Hasil identik** untuk beberapa kombinasi tagihan × hari.
2. **Jejak baca.** Tugasnya: *cari di mana denda 1% dihitung.*
   Desain A butuh 1 langkah, Desain B butuh 4 langkah — dicatat otomatis oleh `billing.Trace`
   saat kode dijalankan, bukan diklaim di slide.
3. **Ukuran kode harfiah.** Program menghitung sendiri jumlah file dan baris tiap desain
   dengan membaca folder `src/`.
4. **Empat biaya lapisan**: Read, Maintain, Learn, Guess.
5. **Kapan Desain B justru menang.** `WeekendPenaltyRule` adalah aturan kedua yang baru
   benar-benar diminta setahun kemudian. Begitu ia ada, Desain B unggul.

## Kesimpulan yang ingin ditanamkan

Abstraksi bukan hal jahat. Yang salah adalah **waktunya**.
Dan karena menambahkannya belakangan ternyata murah (extract interface saat aturan kedua
muncul), menunggu adalah keputusan yang rasional.

> **YAGNI** (*You Aren't Gonna Need It*): jangan membangun untuk perubahan yang belum
> datang. Ini bukan alasan untuk kode berantakan — refactor saat perubahannya tiba.

## Latihan

- Soal: [`exercise/EXERCISE.md`](exercise/EXERCISE.md)
- Kunci: [`exercise/KUNCI_JAWABAN.md`](exercise/KUNCI_JAWABAN.md) — buka **setelah** mengerjakan

## Checkpoint sebelum lanjut ke project 06

1. Sebutkan empat biaya sebuah lapisan abstraksi.
2. Jenis perubahan apa yang **tidak** terbantu oleh abstraksi?
3. Kapan Desain B berhenti menjadi berlebihan, dan kenapa menunggu sampai saat itu
   adalah keputusan yang rasional?
