<!-- Slide number: 1 -->

![/home/claude/work/hero.png](GoogleShape29p1.jpg)
Introduction to
Design Patterns:
from problems to patterns

By: Adam Mukharil Bachtiar

### Notes:
Pembukaan. Materi Clean Code minggu 9. Pertanyaan utama sesi ini: kenapa kita butuh design pattern, dan kapan memilih yang mana.

<!-- Slide number: 2 -->
Every pattern starts from how code is built.
A class diagram is its map: the classes and how they connect.

Next: one short code example and its class diagram.
‹#›

### Notes:
Jembatan menuju class diagram. Bacakan dua kalimat ini pelan-pelan. Pesannya: design pattern selalu dimulai dari bagaimana kode tersusun, dan peta untuk melihat susunan itu adalah class diagram. Setelah itu langsung lanjut ke contoh kode kecil di slide berikutnya.

<!-- Slide number: 3 -->
# From class diagram to code

START HERE

CheckoutService

Cart
uses

1
class Item {
  private double price;
}
class Cart {
  private List<Item> items;
  public double subtotal() { ... }
}
class CheckoutService {
  public double total(Cart cart) {
    return cart.subtotal();  }
}
+total(cart: Cart): double
-items: List<Item>

4
+subtotal(): double

3

2
has 1..*

2

3

Item
Dashed = used as a parameter (dependency). Solid = kept as a field (association).

1

4
-price: double
class Item   One box becomes one class: name, attributes (fields), then methods.

1
private List<Item> items;   Attribute with – (private) and a solid arrow Cart → Item (association, 1..*).

2
public double subtotal()   Method with + (public), from the bottom part of the box.

3
total(Cart cart)   Dashed arrow: Cart is only a parameter here (dependency).

4
‹#›

### Notes:
Pembuka materi memakai kelas yang sama dengan studi kasus (Online Shop Checkout). Mulai dari diagram di kiri: baca kotak dan panahnya, lalu cocokkan satu per satu dengan kode di kanan. Nomor di diagram sama dengan nomor di kode dan di tabel bawah. Field = association (garis tegas), parameter = dependency (putus-putus).

<!-- Slide number: 4 -->
# How to read a class diagram

NOTATION

The box
The 4 arrows

ClassName
Class name
Association
Attributes
-attribute
Methods
+method()
Dependency
Inheritance

Visibility:  +  public     –  private     #  protected
Special boxes:  «interface»     «abstract»
Realization

Next: zoom in on the box, then on each arrow, with code.
‹#›

### Notes:
Peta notasi class diagram, sengaja tanpa detail. Kiri: kotak punya tiga bagian (nama, atribut, method), ada tanda visibility, dan dua kotak khusus. Kanan: empat jenis panah. Cukup sebutkan nama-namanya. Dua slide berikutnya memperbesar kotak dan panah dengan contoh kode, lalu satu diagram utuh menggabungkan semuanya.

<!-- Slide number: 5 -->
# Zoom in: visibility and special boxes

ZOOM IN

Visibility
Special boxes

Item

«interface»
DiscountStrategy

private
-price: double
interface DiscountStrategy {
  double apply(double sub);
}
+apply(subtotal): double
public
+getPrice(): double
#validate(): void
protected
Only method signatures. No code inside.

class Item {
  private double price;
  public double getPrice() { ... }
  protected void validate() { ... }
}

Notification

abstract class Notification {
  void send(String m) { ... }
  abstract void deliver();
}
+send(m)
+deliver()
Italic name: partly implemented.
–  private: only inside Item
+  public: any other class can call it
#  protected: Item and its subclasses
‹#›

### Notes:
Zoom in pada isi kotak. Kiri: tanda visibility dipetakan ke kode class Item. Tanda minus = private, hanya bisa diakses dari dalam class. Plus = public, bisa dipanggil class lain. Pagar = protected, class itu dan turunannya. Kanan: dua kotak khusus. Interface hanya berisi tanda tangan method. Abstract class sebagian sudah berisi kode, namanya ditulis miring. Tunjuk kode di samping tiap kotak.

<!-- Slide number: 6 -->
# Zoom in: the 4 arrows

ZOOM IN

Association
solid arrow
Dependency
dashed arrow
A keeps B in a field (has-a).
A uses B only briefly, e.g. as a parameter.
has
uses

Cart

Item

CheckoutService

Cart

class Cart { private List<Item> items; }

double total(Cart cart) { ... }

Inheritance
solid line + hollow triangle
Realization
dashed line + hollow triangle
B extends A (is-a).
B implements interface A (a contract).
implements
is a

«interface»
DiscountStrategy

PremiumCart

Cart

MemberDiscount

class PremiumCart extends Cart { ... }

class MemberDiscount implements DiscountStrategy
‹#›

### Notes:
Empat panah dipakai di semua pattern. Baca satu kartu: nama hubungan, artinya, gambar dua kotak dengan panahnya, lalu potongan kode yang menghasilkan panah itu. Association: field (has-a). Dependency: parameter atau new sesaat. Inheritance: extends (is-a). Realization: implements interface.

<!-- Slide number: 7 -->
# Putting it together: one complete diagram

COMPLETE EXAMPLE

Cart

CheckoutService

«interface»
DiscountStrategy
uses
has
-items: List<Item>
-discount: DiscountStrategy
-notifier: Notification

2

1
+apply(subtotal): double
+subtotal(): double

+total(cart: Cart): double

4
has 1..*

1

1
has

Item

Notification

MemberDiscount

FlashDiscount
-price: double
+send(m: String)
+deliver(text: String)

CheckoutService uses a Cart and holds a discount and a notifier.
A Cart holds many Items.
Discounts implement the interface; Email and SMS extend the abstract Notification.

3
Association: solid arrow (a field)

1
Dependency: dashed arrow (a parameter)

2

EmailNotification

SmsNotification
Inheritance: solid line + triangle

3
Realization: dashed line + triangle

4
+deliver(text)
+deliver(text)
‹#›

### Notes:
Diagram utuh yang menggabungkan semua notasi dari slide sebelumnya, memakai kasus Online Shop. Baca berurutan. Nomor 1 association: CheckoutService menyimpan DiscountStrategy dan Notification sebagai field, Cart menyimpan banyak Item. Nomor 2 dependency: CheckoutService hanya memakai Cart sebagai parameter. Nomor 3 inheritance: EmailNotification dan SmsNotification extends abstract class Notification. Nomor 4 realization: MemberDiscount dan FlashDiscount implements interface DiscountStrategy. Tanda + dan minus menunjukkan visibility.

<!-- Slide number: 8 -->
# 5 steps to draw a class diagram

GUIDE

1

2

3

4

5
Find the nouns
Add data and actions
Find what varies
Connect them
Stress-test it
Underline the nouns in the requirement. Important ones become classes.
What does each class know (attributes) and do (methods)?
Anything that changes often goes behind an interface or abstract class.
Choose the arrow: extends, implements, holds, or uses.
Add one new requirement. If several classes must change, redraw.

Example
Cart, Item, CheckoutService, Discount
Example
Cart: items
subtotal()
Example
«interface» DiscountStrategy
Example
MemberDiscount implements DiscountStrategy
Example
Add NewUserDiscount: 1 new class, 0 edits
‹#›

### Notes:
Lima langkah membuat class diagram dari sebuah masalah. Contoh kolom bawah memakai studi kasus diskon toko online. Langkah 5 penting: uji diagram dengan satu kebutuhan baru.

<!-- Slide number: 9 -->
# So, why do we need design patterns?

A program that runs correctly will still have to change, because requirements change.

A design pattern is a general solution to a recurring problem in software design.
It is a blueprint, not copy-paste code: the implementation must still be adapted to your program.

1
Proven solutions

2
A shared vocabulary

3
One change, one place
Teams reuse designs that already survived real projects, instead of inventing a new one for every problem.
Saying “this part is a Strategy” replaces a long explanation of classes and arrows.
Each pattern isolates what varies. In our case, a new discount touched exactly one new class.
‹#›

### Notes:
Jawaban pertanyaan utama: kenapa orang butuh design pattern. Tiga alasan: solusi sudah teruji, kosakata bersama, dan perubahan tetap lokal. Pattern bukan kode copy-paste, melainkan cetak biru.

<!-- Slide number: 10 -->
# Four elements of a pattern

Name
Problem
A short term teams use to discuss a design.
The conditions that tell you when to apply it.
Example: Strategy
Strategy: One method chooses behavior with a growing if/else chain, so every new rule edits it.

Solution
Consequence
The classes and relationships that fix the problem.
The advantages and costs you accept.
Strategy: Each rule becomes its own class behind one interface. The caller knows only the interface.
Strategy: + A new rule is one new class.   – More classes to read and maintain.
Memorizing only names and solutions skips Problem and Consequence, which decide whether a pattern should be used.
‹#›

### Notes:
Setiap pattern punya empat elemen. Banyak orang hanya hafal nama dan solusi, padahal Problem dan Consequence yang menentukan kapan pattern layak dipakai. Contoh di tiap kartu memakai Strategy, pattern yang muncul di studi kasus berikutnya.

<!-- Slide number: 11 -->
# Case: Online Shop Checkout

VERSION 1: THE CLASS DIAGRAM FIRST

CheckoutService

Cart

Item
uses
has 1..*
+total(cart: Cart): double
-items: List<Item>
-price: double
+subtotal(): double

Reading the diagram, then the code

class CheckoutService {
  double total(Cart cart) {
    return cart.subtotal();
  }
}
CheckoutService asks Cart for the subtotal, and Cart holds many Items. The code is short and correct, and with no discounts there is nothing to fix yet.
‹#›

### Notes:
Studi kasus baru yang sederhana: checkout toko online. Mulai dari class diagram supaya struktur kode terlihat: CheckoutService meminta Cart menghitung subtotal, Cart berisi banyak Item. Versi 1 bagus karena belum ada diskon.

<!-- Slide number: 12 -->
# Requirements change: more discounts

PROBLEM

Every new discount means editing this same method.

1

double total(Cart cart, String type) {
  double sub = cart.subtotal();
  if (type.equals("MEMBER"))
      return sub * 0.90;
  else if (type.equals("FLASH"))
      return sub * 0.80;
  else if (type.equals("NEW_USER"))
      return sub - 5000;
  return sub;
}
One typo can break discounts that already worked.

2
No rule can be tested alone, and teammates edit the same lines.

3

Why it is hard to change
Root cause → family
total() is the one place every discount depends on. Each edit risks all the others.
One class decides how the price is calculated. Choosing behavior is a Behavioral problem.
‹#›

### Notes:
Marketing minta diskon member, flash sale, lalu user baru. Setiap diskon baru berarti mengedit method total() yang sama. Itulah alasan kode ini sulit diubah: semua diskon bergantung pada satu method. Akar masalah: satu kelas memutuskan cara menghitung, yaitu pemilihan perilaku, jadi keluarga Behavioral.

<!-- Slide number: 13 -->
# Solution: Strategy

BEHAVIORAL

Each discount lives in its own class.

1

CheckoutService
-discount: DiscountStrategy
A new discount? Add one class. Nothing old changes.
+total(cart): double

2
uses

«interface»
DiscountStrategy
Each rule can be tested alone.

3
+apply(subtotal): double

Pattern: Strategy

MemberDiscount

FlashSaleDiscount

NewUserDiscount
Interchangeable rules behind one interface.

The name came last: first the problem (one method decides everything), then the family (Behavioral), then the pattern (Strategy).
‹#›

### Notes:
Solusi: Strategy. Setiap aturan diskon jadi kelas sendiri di balik interface DiscountStrategy. CheckoutService hanya memegang satu DiscountStrategy dan memanggil apply(). Diskon baru = kelas baru, tidak ada kode lama yang berubah.

<!-- Slide number: 14 -->
# Why we needed a pattern
|  | Without a pattern (if/else) | With Strategy |
| --- | --- | --- |
| Add a new discount | Edit total(), the shared method | Add one new class |
| Risk to old discounts | Any edit can break them | None, they are untouched |
| Testing | Only through the whole method | Each class on its own |
| Reading | One long if/else chain | Small classes with clear names |
| Team talk | “that big method in checkout” | “it is a Strategy” |

A pattern turns a risky edit into a safe addition. Next: the three pattern families and what each one contains, gives and costs.
‹#›

### Notes:
Rangkuman alasan butuh design pattern. Bandingkan tanpa pattern vs dengan Strategy. Kuncinya: perubahan jadi murah dan aman, dan tim punya nama bersama untuk desainnya.

<!-- Slide number: 15 -->
# When is it Creational, Structural or Behavioral?

Creational

Structural

Behavioral
Ask: Who creates the object, and how?
Ask: How do classes fit together?
Ask: How do objects talk and share work?
Called creational when: The pattern controls how objects are made (new), so other code does not depend on the real class.
Called structural when: The pattern joins classes into a bigger structure without editing the original code.
Called behavioral when: The pattern decides how objects talk to each other and who does what.
Code signal: Many if/else around new, or objects with too many constructor parameters.
Code signal: Classes that do not fit each other, many classes to call in order, or many subclasses to add features.
Code signal: One class calls many others, or a big switch chooses what to do.

Next: for each family, its components, benefit, cost and consequence.
‹#›

### Notes:
Cara membedakan tiga keluarga: tanyakan 'apa yang sulit diubah?'. Kalau sulit karena cara membuat objek -> Creational. Kalau karena cara menyusun/menyambung kelas -> Structural. Kalau karena cara objek berkomunikasi atau membagi tugas -> Behavioral.

<!-- Slide number: 16 -->
# Creational family

FAMILY
Ask: who creates the object, and how?

Components
Benefit
Client: the code that needs an object
Creator: the one place that decides how to make the object
Product: what the client sees and uses
Concrete product: the real class behind the product
Code that needs an object does not need to know the real class.
The rules for making objects are in one place.
Adding a new type does not change the code that uses it.

Cost
Consequence
More classes to write and read.
Harder to find where an object is made.
Not worth it if you only have one type of object.
Code no longer uses new directly. It asks the creator.
Changing how objects are made is one edit. Each new type means one new class.
The team must agree where objects are made.
‹#›

### Notes:
Keluarga Creational: pola yang mengatur cara objek dibuat. Jelaskan empat kartu berurutan. Komponen: siapa yang butuh objek, siapa yang memutuskan cara membuatnya, dan apa yang dilihat pemanggil. Benefit: pemanggil tidak terikat class konkret. Kekurangan: lebih banyak class dan sulit melacak asal objek. Consequence: kebiasaan menulis new langsung harus berhenti. Nama pattern spesifik dibahas di pertemuan berikutnya.

<!-- Slide number: 17 -->
# Structural family

FAMILY
Ask: how do classes fit together?

Components
Benefit
Client: the code that uses the structure
Wrapper: a new class between the client and the original
Original classes: old or outside code that we do not edit
Interface: the methods both sides agree to use
Use old or outside code without editing it.
Hide a complicated part behind something simple.
If the original code changes, only the wrapper changes.

Cost
Consequence
One more class between the caller and the real work.
Every call goes through the wrapper, so there is one more step to follow.
A wrapper can grow too big and do too much.
The original code stays the same, but we must now take care of the wrapper.
Code depends on our interface, not on the outside or old class.
If we can edit both sides, changing the interface directly can be simpler.
‹#›

### Notes:
Keluarga Structural: pola yang mengatur cara kelas disusun dan disambungkan tanpa mengubah kode aslinya. Jelaskan empat kartu berurutan. Komponen: client, pembungkus, kode asli yang tidak diubah, dan interface yang disepakati. Benefit: kode lama atau pihak ketiga bisa dipakai ulang. Kekurangan: satu class tambahan dan satu lompatan baca. Consequence: pembungkus menjadi tanggung jawab kita. Nama pattern spesifik dibahas di pertemuan berikutnya.

<!-- Slide number: 18 -->
# Behavioral family

FAMILY
Ask: how do objects talk and share work?

Components
Benefit
Context: the class that uses a behavior
Interface: the rule every behavior must follow
Concrete behaviors: classes that can be swapped
Messages: how objects call or tell each other
Each behavior has its own class, so one rule changes in one place.
Behaviors can be added, swapped and tested one by one.
Each object has a clear job: who decides, who does, who is told.

Cost
Consequence
Many small classes and many calls to follow.
The work is spread over many objects, so finding a bug takes longer.
Something must give the caller the right behavior.
The work moves from one big method to several objects that work together.
Adding a behavior is easy, but the team must learn who does what.
Splitting too much makes simple logic hard to read.
‹#›

### Notes:
Keluarga Behavioral: pola yang mengatur komunikasi dan pembagian tugas antar objek. Jelaskan empat kartu berurutan, dan ingatkan bahwa studi kasus diskon tadi adalah contoh keluarga ini. Komponen: context, interface, perilaku konkret, dan pesan antar objek. Benefit: satu aturan berubah di satu tempat. Kekurangan: banyak class kecil dan alur tersebar. Consequence: kontrol berpindah dari satu method besar ke objek yang berkolaborasi. Nama pattern spesifik dibahas di pertemuan berikutnya.

<!-- Slide number: 19 -->
# What is an abstraction?

Abstraction: a layer (interface, abstract class or factory) that hides details, so the caller depends on the idea, not on the concrete class.

WITHOUT: the caller knows every class

WITH: the caller knows only the interface

CheckoutService

CheckoutService

«interface»
DiscountStrategy

MemberDiscount

FlashDiscount

NewUserDiscount

MemberDiscount

FlashDiscount

NewUserDiscount

Patterns are built from abstractions. That is their power, and their price: every layer must be read, tested and maintained. Next: when the price is not worth it.
‹#›

### Notes:
Jembatan ke bagian 'kapan pattern berlebihan'. Definisikan abstraction dulu: lapisan (interface, abstract class, factory) yang menyembunyikan detail. Pakai DiscountStrategy dari studi kasus. Kiri: pemanggil tahu semua kelas konkret. Kanan: pemanggil hanya tahu interface. Lalu sambungkan: kekuatan pattern berasal dari abstraction, tapi tiap lapisan ada harganya.

<!-- Slide number: 20 -->
# When a pattern is too much

DESIGN A: ONE METHOD

DESIGN B: FOUR TYPES

LateFeeCalculator

PenaltyService

PenaltyRuleFactory
+calculate(bill, days): double
-factory
+create(): PenaltyRule
+fee(bill, days)
creates

double calculate(Bill b, int days) {
  return b.amount() * 0.01 * days;
}

DailyPenaltyRule

«interface»
PenaltyRule

+apply(bill, days)
+apply(bill, days)

Both designs return the same fee. There is one rule and no plan to change it, so Design B adds code that solves no problem today.
‹#›

### Notes:
Sekarang sisi sebaliknya. Ada satu aturan denda: 1 persen per hari, tidak ada rencana berubah. Desain A satu method. Desain B empat tipe untuk hitungan yang sama. Hasilnya identik; B hanya menambah kode tanpa menyelesaikan masalah.

<!-- Slide number: 21 -->
# The cost of an abstraction
Task: find where the 1% late fee is calculated.
What each extra layer costs

DESIGN B: OPEN 4 CLASSES
Read: more files to open before you find the work.

PenaltyService
calls factory.create()

1
Maintain: every interface and class must be tested and kept alive.

PenaltyRuleFactory
returns new DailyPenaltyRule()

2

PenaltyRule
an interface, no logic here
Learn: teammates must know the pattern before editing safely.

3

DailyPenaltyRule
finally: amount x 1% x days

4
Guess: a guess about the future can be wrong, then it gets in the way.

Design A: open LateFeeCalculator. One step, done.

YAGNI (You Aren't Gonna Need It): do not build for a change that has not arrived. It is not an excuse for messy code: refactor when the change comes.
‹#›

### Notes:
Contoh biaya abstraksi: tugasnya hanya 'cari di mana denda 1 persen dihitung'. Di Desain B pembaca harus membuka empat kelas, di Desain A cukup satu. Tutup dengan YAGNI: jangan bangun sesuatu sebelum benar-benar dibutuhkan, tetapi bukan berarti boleh kode berantakan.

<!-- Slide number: 22 -->
# Is the pattern earning its place?

The pattern earns its place when…
The pattern is overkill when…
The same change has already happened, or is certain to.
An interface has a single implementation and no clear reason.

1

1
One requirement change forces edits in several places.
It exists only “just in case” for the future.

2

2
The code becomes easier to test after applying it.
A class only forwards calls and adds no value.

3

3

Example: channel selection copied into two methods → one place that creates the sender (Creational).

Example: a PenaltyRule interface for a single 1% rule.
‹#›

### Notes:
Tanda pattern layak dipakai vs tanda pattern berlebihan. Hubungkan dengan contoh: solusi Creational untuk kanal (duplikasi di dua method) layak; interface untuk satu aturan denda berlebihan.

<!-- Slide number: 23 -->
# 4 questions before adding a layer
| Question | Example: a PenaltyRule interface for one 1% rule |
| --- | --- |
| 1 What problem does this layer solve today? | None. There is one rule and it never varies. |
| 2 Which specific changes become easier? | None planned, so nothing gets easier. |
| 3 Would a simpler version be enough? | Yes. A single calculate() method. |
| 4 How hard is it to add the layer later? | Easy. Extract an interface when a second rule appears. |

Verdict: skip the pattern for now. Keep the code simple and refactor when the second rule really arrives.
‹#›

### Notes:
Empat pertanyaan sebelum menambah layer. Contoh jawaban memakai interface PenaltyRule untuk satu aturan: semua jawaban menunjuk 'jangan dulu'. Pertanyaan yang sama dipakai untuk menilai rekomendasi AI di aktivitas berikutnya.

<!-- Slide number: 24 -->
Thank You
‹#›

### Notes:
Penutup. Ingatkan tugas Self Reflection dikumpulkan sebelum pertemuan 10.

<!-- Slide number: 25 -->
# Self Reflection

This self-reflection is a homework assignment, submitted no later than before session 10.

All four cases use the borrowing method (pinjam) of the library system on the right.
void pinjam(Anggota anggota, Buku buku, String kanal) {
  buku.tandaiDipinjam();
  if (kanal.equals("email")) {
    new EmailSender().kirim(anggota.getEmail(), "Buku dipinjam");
  } else if (kanal.equals("whatsapp")) {
    new WhatsappSender().kirim(anggota.getTelepon(), "Buku dipinjam");
  }
  LabelRequest request = new LabelRequest();
  request.setKodeItem(buku.getKode());
  new VendorLabelClient().printLabel(request);
  stok.kurangi(buku);
  statistik.catat(buku);
  rekomendasi.perbarui(anggota);
}
// The same channel if-block also exists in kembalikan()
‹#›

### Notes:
Tugas mandiri. Semua kasus memakai method pinjam() pada sistem perpustakaan berikut. Dikumpulkan paling lambat sebelum pertemuan 10.

<!-- Slide number: 26 -->
# Case 1: Problems before patterns

TASK 1

Examine the pinjam method and find three sections of code that would make future changes difficult. For each one, explain the root cause, then decide which family (Creational, Structural or Behavioral) a suitable solution belongs to.

(1) Section of code
(2) Root cause
(3) Family
Answer for each of the three sections
Answer for each of the three sections
Answer for each of the three sections
‹#›

### Notes:
Gunakan tabel dari studi kasus: gejala -> akar masalah -> keluarga pattern.

<!-- Slide number: 27 -->
# Case 2: Telegram channel

TASK 2

The library decides to add a Telegram channel.

How many places in the code must change? What can go wrong if developers update only one of them? Relate your answer to the principle: one change in requirements should change one place.
‹#›

### Notes:
Hitung berapa tempat harus diubah (pinjam dan kembalikan), lalu hubungkan dengan prinsip satu perubahan satu tempat.

<!-- Slide number: 28 -->
# Case 3: appropriate or excessive?

TASK 3
| No | Plan | Condition | Decision (keep / skip) and why |
| --- | --- | --- | --- |
| 1 | A Creational layer for notification channels | Channel selection is already duplicated in two methods |  |
| 2 | A Structural wrapper for the label vendor | The vendor change is scheduled for next semester |  |
| 3 | Interface for penalty rules | Only one rule, no plan to change it |  |
| 4 | A Behavioral layer to notify many recipients of daily reports | Only one recipient, no plan to add more |  |
| 5 | Interface for email services | Single implementation, but it must be swapped in unit tests |  |
‹#›

### Notes:
Tugas 3: nilai tiap keputusan apakah pattern layak atau berlebihan. Gunakan empat pertanyaan sebelum menambah layer.

<!-- Slide number: 29 -->
# Case 4: working is not the same as needed

TASK 4

A teammate plans to improve pinjam with this prompt:
“Apply the best design pattern to this code.”

Explain why this prompt risks adding unnecessary layers. Write a better prompt that states the real problem, the expected changes and the constraints. Finally, outline how you would review AI-generated code before merging, using your answers from Case 3.
‹#›

### Notes:
Prompt yang baik menyebut masalah nyata, perubahan yang diantisipasi, dan batasan. Review hasil AI dengan empat pertanyaan.