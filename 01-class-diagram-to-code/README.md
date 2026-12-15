# 01 — Dari class diagram ke code

> Slide 3–8: *From class diagram to code*, *How to read a class diagram*, *Zoom in*,
> *Putting it together*, *5 steps to draw a class diagram*.

## Pesan utama

Satu kotak di diagram = satu class. Empat panah = empat cara class terhubung, dan
**setiap panah punya satu baris kode penyebabnya**.

## Cara menjalankan

**IntelliJ IDEA:** buka folder `01-class-diagram-to-code`, jalankan `week01.Main`.
Lihat [BUKA_DI_INTELLIJ.md](../BUKA_DI_INTELLIJ.md) untuk langkah detail.

**Terminal:**

```sh
./run.sh
```

## Peta file → notasi diagram

| File | Perannya di diagram |
| --- | --- |
| `src/shop/Item.java` | Kotak dengan tiga visibility: `-price`, `+getPrice()`, `#validate()` |
| `src/shop/Cart.java` | **Association** `Cart --has 1..*--> Item` (field `List<Item>`) |
| `src/shop/CheckoutService.java` | **Association** ke discount & notifier (field) + **dependency** ke `Cart` (parameter) |
| `src/shop/PremiumCart.java` | **Inheritance** `extends Cart` |
| `src/shop/DiscountStrategy.java` | Kotak khusus `«interface»` |
| `src/shop/MemberDiscount.java`, `FlashDiscount.java` | **Realization** `implements DiscountStrategy` |
| `src/shop/Notification.java` | Kotak khusus `«abstract»` (`send()` berisi kode, `deliver()` tidak) |
| `src/shop/EmailNotification.java`, `SmsNotification.java` | **Inheritance** `extends Notification` |

## Diagram

```
                      (2) dependency, putus-putus
   CheckoutService  - - - - - - - - - ->  Cart  ---has 1..*--->  Item
   -discount: DiscountStrategy             -items: List<Item>    -price: double
   -notifier: Notification                 +subtotal(): double   +getPrice(): double
   +total(cart: Cart): double                      ^             #validate(): void
        |        |                                 |
   (1)  |        | (1) association, tegas       (3)| inheritance
        v        v                                 |
«interface»    «abstract»                     PremiumCart
DiscountStrategy  Notification
+apply(sub)       +send(m)
      ^           +deliver(text)
   (4)|                ^
      |            (3) |
MemberDiscount     EmailNotification
FlashDiscount      SmsNotification
```

| No | Panah | Bentuk | Kode penyebab |
| --- | --- | --- | --- |
| 1 | Association (has-a) | garis tegas | field: `private DiscountStrategy discount;` |
| 2 | Dependency (uses) | garis putus-putus | parameter: `total(Cart cart)` |
| 3 | Inheritance (is-a) | tegas + segitiga kosong | `class PremiumCart extends Cart` |
| 4 | Realization | putus-putus + segitiga kosong | `class MemberDiscount implements DiscountStrategy` |

## Kesalahan yang paling sering terjadi

`Cart` muncul dua kali di diagram, tetapi dengan panah berbeda:

```java
class Cart { private List<Item> items; }          // field     -> association (tegas)
double total(Cart cart) { return cart.subtotal(); } // parameter -> dependency (putus-putus)
```

Kalau `Cart` disimpan sebagai field di `CheckoutService`, panahnya berubah jadi tegas.

## Latihan

- Soal: [`exercise/EXERCISE.md`](exercise/EXERCISE.md)
- Kunci: [`exercise/KUNCI_JAWABAN.md`](exercise/KUNCI_JAWABAN.md) — buka **setelah** mengerjakan

## Checkpoint sebelum lanjut ke project 02

Anda siap melanjutkan jika bisa menjawab tanpa membuka catatan:

1. Apa bedanya association dan dependency, dan satu baris kode apa yang membedakannya?
2. Kenapa `Cart` muncul dua kali di diagram dengan panah berbeda?
3. Apa beda isi kotak `«interface»` dan `«abstract»`?
